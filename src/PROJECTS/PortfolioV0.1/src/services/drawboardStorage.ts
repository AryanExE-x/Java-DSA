import { DEFAULT_DRAWBOARD_ENTRIES } from '../data/portfolioConfig';
import type { DrawboardEntry } from '../types/portfolio';

export const STORAGE_DRAW_KEY = 'flagship_portfolio_drawboard_v1';

/**
 * Drawboard persistence layer.
 *
 * Right now this uses browser localStorage so the portfolio works out of the box
 * with zero backend setup. When you're ready to connect Supabase (see
 * SUPABASE_VERCEL_GUIDE.md), swap these three functions to upload the PNG blob
 * to the `drawboard` Storage bucket and insert/query rows in `drawboard_entries`.
 */
export function loadDrawboardEntries(): DrawboardEntry[] {
  try {
    const raw = window.localStorage.getItem(STORAGE_DRAW_KEY);
    if (!raw) return DEFAULT_DRAWBOARD_ENTRIES;
    const parsed = JSON.parse(raw);
    if (Array.isArray(parsed) && parsed.length > 0) return parsed;
    return DEFAULT_DRAWBOARD_ENTRIES;
  } catch {
    return DEFAULT_DRAWBOARD_ENTRIES;
  }
}

export function saveDrawboardEntries(entries: DrawboardEntry[]): void {
  try {
    window.localStorage.setItem(STORAGE_DRAW_KEY, JSON.stringify(entries));
  } catch {
    // Ignore storage quota errors in restricted/incognito browsers
  }
}

/**
 * Helper to convert a canvas PNG data URL into a Blob for Supabase Storage upload.
 */
export function dataUrlToBlob(dataUrl: string): Blob {
  const [header, base64] = dataUrl.split(',');
  const mimeMatch = header.match(/:(.*?);/);
  const mime = mimeMatch ? mimeMatch[1] : 'image/png';
  const binary = atob(base64);
  const bytes = new Uint8Array(binary.length);
  for (let i = 0; i < binary.length; i++) {
    bytes[i] = binary.charCodeAt(i);
  }
  return new Blob([bytes], { type: mime });
}
