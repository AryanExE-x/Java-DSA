# Portfolio — Organized Project Structure

A luxury matte-black creative developer & design engineer portfolio with dark/light organic ink-sweep theme switching, `Ctrl+K` command search, interactive UI Lab widgets, case study modals, live portfolio editor, and a guestbook Drawboard.

## Folder Map

```text
├── index.html                        # Fonts, title, OpenGraph SEO metadata
├── package.json                      # Dependencies and scripts (dev, build, lint)
├── vite.config.ts                    # Vite + Tailwind v4 configuration
├── .env.example                      # Template for optional Supabase env variables
├── SUPABASE_VERCEL_GUIDE.md          # Step-by-step Supabase + Vercel setup guide
├── supabase/
│   └── schema.sql                    # Ready-to-run SQL for Drawboard + Storage + Inquiries
└── src/
    ├── main.tsx                      # App entry point
    ├── App.tsx                       # Root state, modals, theme sweep, keyboard shortcuts
    ├── index.css                     # Tailwind v4 theme tokens, dark/light vars, marquees
    ├── assets/
    │   └── images/                   # Portrait and project showcase images
    ├── data/
    │   └── portfolioConfig.ts        # ★ Main file to edit your name, bio, projects & links
    ├── types/
    │   └── portfolio.ts              # Shared TypeScript interfaces
    ├── services/
    │   └── drawboardStorage.ts       # ★ Drawboard persistence (localStorage now; Supabase-ready)
    ├── utils/
    │   ├── portfolioLogic.ts         # Pure helpers (age counter, search, validation, clipboard)
    │   └── portfolioLogic.test.ts    # Unit tests (run with: npx --yes tsx --test ...)
    └── components/
        ├── layout/                   # Structural chrome & visual atmosphere
        │   ├── BrandMark.tsx         # Minimal butterfly monogram SVG
        │   ├── DitherBanner.tsx      # Interactive stipple-dither top/bottom canvas wave
        │   ├── Header.tsx            # Sticky nav bar, Search trigger, theme switch
        │   └── ThemeInkSweep.tsx     # Organic ink-tendril sweep transition overlay
        ├── sections/                 # Main page sections in visual order
        │   ├── ProfileHero.tsx       # Avatar, ticking age, About, Hire me, Resume, Edit
        │   ├── ProjectsSection.tsx   # 2×2 project showcase grid
        │   ├── DesignSection.tsx     # Dual-row infinite design poster marquee
        │   ├── UiLabSection.tsx      # 2×2 interactive UI lab (Tidal Loop, Slide, Select)
        │   ├── ExperienceEducation.tsx # Experience, Education, closing email CTA
        │   └── DrawboardSection.tsx  # Scrolling guestbook sketch wall
        └── modals/                   # Overlays, lightboxes, and slide-overs
            ├── SearchPalette.tsx     # Ctrl+K / Cmd+K keyboard search palette
            ├── PortfolioModals.tsx   # Case Study, Projects Archive, Design Lightbox, UI Fold, Resume
            ├── DrawboardModals.tsx   # Interactive HTML5 drawing canvas & Gallery modal
            └── EditorDrawer.tsx      # Live in-browser editor (Export/Import JSON)
```

## Quick Editing

1. **No-code editing**: Click **Edit portfolio** in the contact bar to change your name, role, bio, projects, experience, and education live in the browser. Click **Export JSON** to save a backup.
2. **Code editing**: Edit `src/data/portfolioConfig.ts` to permanently update your defaults, resume summary, project case studies, social links, and birth date.
3. **Images**: Drop your own portrait and project screenshots into `src/assets/images/` and update the URLs in `src/data/portfolioConfig.ts`.
4. **Colors & Typography**: Adjust CSS variables in `src/index.css` (`:root` for light mode, `.dark` for matte-black mode).

## Commands

```bash
npm install                                          # Install dependencies
npm run dev                                          # Start dev server
npm run build                                        # Production build
npm run lint                                         # TypeScript check
npx --yes tsx --test src/utils/portfolioLogic.test.ts # Run unit tests
```

## Connecting Supabase & Deploying to Vercel

Follow the complete step-by-step walkthrough in **[SUPABASE_VERCEL_GUIDE.md](./SUPABASE_VERCEL_GUIDE.md)**.
