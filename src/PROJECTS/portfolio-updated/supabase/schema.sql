-- =====================================================================
-- Portfolio Supabase Setup Schema
-- Paste this into Supabase Dashboard -> SQL Editor -> New Query -> Run
-- =====================================================================

-- 1. Drawboard entries table (stores metadata + public image URL)
create table if not exists public.drawboard_entries (
  id uuid primary key default gen_random_uuid(),
  author text not null default 'Anonymous' check (char_length(author) <= 28),
  image_url text not null,
  storage_path text,
  created_at timestamptz not null default now()
);

-- Enable Row Level Security (RLS)
alter table public.drawboard_entries enable row level security;

-- Allow everyone to view approved/public drawings
create policy "Public read drawboard entries"
  on public.drawboard_entries
  for select
  using (true);

-- Allow visitors to submit a new drawing
create policy "Public insert drawboard entries"
  on public.drawboard_entries
  for insert
  with check (
    char_length(author) between 1 and 28
    and image_url ~ '^https://'
  );

-- 2. Storage bucket for actual PNG drawing images
insert into storage.buckets (id, name, public, file_size_limit, allowed_mime_types)
values (
  'drawboard',
  'drawboard',
  true,
  524288, -- 512 KB max per sketch
  array['image/png', 'image/webp']
)
on conflict (id) do nothing;

-- Allow anyone to view files in the drawboard bucket
create policy "Public read drawboard images"
  on storage.objects
  for select
  using (bucket_id = 'drawboard');

-- Allow visitors to upload PNG sketches into the drawboard bucket
create policy "Public upload drawboard images"
  on storage.objects
  for insert
  with check (
    bucket_id = 'drawboard'
    and (storage.extension(name) = 'png' or storage.extension(name) = 'webp')
  );

-- 3. Optional: Hire Me call-request inquiries table
create table if not exists public.hire_inquiries (
  id uuid primary key default gen_random_uuid(),
  name text not null check (char_length(name) between 2 and 80),
  email text not null,
  project_type text not null,
  message text not null check (char_length(message) between 10 and 2000),
  created_at timestamptz not null default now()
);

alter table public.hire_inquiries enable row level security;

-- Anyone can submit an inquiry, only authenticated dashboard/admin reads it
create policy "Public insert hire inquiries"
  on public.hire_inquiries
  for insert
  with check (true);
