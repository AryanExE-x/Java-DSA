# Drawboard Storage Explained + Supabase & Vercel Setup Guide

## How Drawboard Works Right Now (Before Supabase)

Currently, when someone draws on the **Drawboard** and clicks **Post to gallery**:

1. The HTML5 `<canvas>` exports their sketch as a **base64 PNG image string** (`dataUrl`) along with the raw stroke points (`strokes`) and their name (`author`).
2. `src/services/drawboardStorage.ts` saves that array inside **`localStorage`** under the key `flagship_portfolio_drawboard_v1`.
3. **Important limitation**: `localStorage` lives **only inside that visitor's own browser**. If Visitor A posts a drawing on their laptop, Visitor B on their phone will *not* see it yet.

Once you connect **Supabase**, drawings become shared globally:
- The actual **PNG image file** is uploaded to **Supabase Storage** (a bucket named `drawboard`).
- The **author name**, **public image URL**, and **timestamp** are saved as a row in the **PostgreSQL table** `drawboard_entries`.
- Whenever anyone opens your portfolio, the app fetches all rows from `drawboard_entries` and renders every visitor's sketch in the scrolling marquee.

---

## Step 1 — Create Your Supabase Project

1. Go to [supabase.com](https://supabase.com), sign in, and click **New Project**.
2. Pick a project name (e.g., `my-portfolio`), set a strong database password, and choose a region close to your visitors.
3. Wait ~1–2 minutes for provisioning to finish.

## Step 2 — Run the Database & Storage Schema

1. Inside your Supabase dashboard, click **SQL Editor** in the left sidebar → **New query**.
2. Open the file **`supabase/schema.sql`** from this project, copy everything, paste it into the SQL Editor, and click **Run**.
3. Verify it created:
   - Table **`public.drawboard_entries`** (stores `id`, `author`, `image_url`, `storage_path`, `created_at`).
   - Table **`public.hire_inquiries`** (optional — stores "Hire me" call requests).
   - Public Storage bucket **`drawboard`** (max 512 KB per PNG/WebP upload).

## Step 3 — Grab Your API Keys

1. In Supabase, go to **Project Settings** → **API** (or **Connect**).
2. Copy two values:
   - **Project URL** (`https://xxxxx.supabase.co`)
   - **Publishable / Anon public key** (safe to use in browser apps with RLS enabled)

> **Security note**: Never put the `service_role` secret key in frontend code or `VITE_*` variables.

## Step 4 — Install Supabase Client & Add `.env.local`

In your project terminal:

```bash
npm install @supabase/supabase-js
```

Create a file named **`.env.local`** in your project root (already ignored by `.gitignore`):

```env
VITE_SUPABASE_URL="https://YOUR_PROJECT_REF.supabase.co"
VITE_SUPABASE_ANON_KEY="YOUR_SUPABASE_PUBLISHABLE_ANON_KEY"
```

## Step 5 — Create `src/lib/supabase.ts`

```ts
import { createClient } from '@supabase/supabase-js';

const supabaseUrl = import.meta.env.VITE_SUPABASE_URL as string | undefined;
const supabaseAnonKey = import.meta.env.VITE_SUPABASE_ANON_KEY as string | undefined;

export const supabase =
  supabaseUrl && supabaseAnonKey
    ? createClient(supabaseUrl, supabaseAnonKey)
    : null;
```

## Step 6 — Wire `src/services/drawboardStorage.ts` to Supabase

Replace the functions in `src/services/drawboardStorage.ts` with async Supabase calls (with automatic fallback to `localStorage` if env vars aren't set):

```ts
import { supabase } from '../lib/supabase';
import { DEFAULT_DRAWBOARD_ENTRIES } from '../data/portfolioConfig';
import type { DrawboardEntry } from '../types/portfolio';

export async function fetchDrawboardEntries(): Promise<DrawboardEntry[]> {
  if (!supabase) return DEFAULT_DRAWBOARD_ENTRIES;

  const { data, error } = await supabase
    .from('drawboard_entries')
    .select('id, author, image_url, created_at')
    .order('created_at', { ascending: false })
    .limit(50);

  if (error || !data) {
    console.error('Failed to load drawboard entries:', error);
    return DEFAULT_DRAWBOARD_ENTRIES;
  }

  return [
    ...data.map((row) => ({
      id: row.id,
      author: row.author,
      dataUrl: row.image_url,
      createdAt: row.created_at.slice(0, 10),
    })),
    ...DEFAULT_DRAWBOARD_ENTRIES,
  ];
}

export async function uploadDrawboardEntry(
  author: string,
  pngBlob: Blob
): Promise<DrawboardEntry | null> {
  if (!supabase) return null;

  const filePath = `${crypto.randomUUID()}.png`;

  // 1. Upload PNG image to Supabase Storage bucket "drawboard"
  const { error: uploadError } = await supabase.storage
    .from('drawboard')
    .upload(filePath, pngBlob, { contentType: 'image/png', upsert: false });

  if (uploadError) {
    console.error('Image upload failed:', uploadError);
    return null;
  }

  // 2. Get the public URL for the uploaded image
  const { data: urlData } = supabase.storage.from('drawboard').getPublicUrl(filePath);

  // 3. Save metadata row in PostgreSQL table "drawboard_entries"
  const { data: row, error: dbError } = await supabase
    .from('drawboard_entries')
    .insert({
      author,
      image_url: urlData.publicUrl,
      storage_path: filePath,
    })
    .select('id, author, image_url, created_at')
    .single();

  if (dbError || !row) {
    console.error('Database insert failed:', dbError);
    return null;
  }

  return {
    id: row.id,
    author: row.author,
    dataUrl: row.image_url,
    createdAt: row.created_at.slice(0, 10),
  };
}
```

Then inside `src/App.tsx`:
- Call `fetchDrawboardEntries()` inside a `useEffect` on mount.
- In `handleAddDrawing`, convert `entry.dataUrl` using the included `dataUrlToBlob(entry.dataUrl)` helper and pass it to `uploadDrawboardEntry(entry.author, blob)`.

> **Optional moderation tip**: Add an `approved boolean default false` column to `drawboard_entries` and change the `SELECT` policy to `using (approved = true)` if you want to review drawings in Supabase Table Editor before they appear publicly.

## Step 7 — Push to GitHub

```bash
git init
git add .
git commit -m "Initial portfolio"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git push -u origin main
```

Make sure `.env.local` is **never** committed (`.gitignore` already excludes it).

## Step 8 — Deploy on Vercel

1. Go to [vercel.com](https://vercel.com) → **Add New…** → **Project**.
2. Import your GitHub repository.
3. Vercel automatically detects **Vite**:
   - Framework Preset: `Vite`
   - Build Command: `npm run build`
   - Output Directory: `dist`
4. Open **Environment Variables** and add:
   - `VITE_SUPABASE_URL` → your Supabase Project URL
   - `VITE_SUPABASE_ANON_KEY` → your Supabase Publishable / Anon key
5. Click **Deploy**. Your portfolio goes live with HTTPS and auto-redeploys on every `git push`!

## Step 9 — Test Live After Deployment

1. Open your live Vercel URL in two different browsers (or normal + incognito).
2. Post a sketch in **Drawboard → Draw one**.
3. Refresh the second browser — the new drawing and name should appear immediately in the marquee and inside your Supabase Dashboard (**Table Editor → drawboard_entries** and **Storage → drawboard**).
