import { useEffect, useRef } from 'react';
import type { ThemeMode } from '../../types/portfolio';

interface ThemeInkSweepProps {
  active: boolean;
  targetTheme: ThemeMode;
  /** Fired once the ink fully covers the screen: swap the theme here. */
  onComplete: () => void;
  /** Fired when the whole animation has finished. */
  onDone: () => void;
}

const DURATION = 2200; // ms: slow and smooth
const FILL_END = 0.56; // fraction of the timeline where the screen is fully covered
const FADE_START = 0.62;

const easeInOutCubic = (t: number) =>
  t < 0.5 ? 4 * t * t * t : 1 - Math.pow(-2 * t + 2, 3) / 2;
const easeOutCubic = (t: number) => 1 - Math.pow(1 - t, 3);

export function ThemeInkSweep({ active, targetTheme, onComplete, onDone }: ThemeInkSweepProps) {
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const completeRef = useRef(onComplete);
  const doneRef = useRef(onDone);
  completeRef.current = onComplete;
  doneRef.current = onDone;

  useEffect(() => {
    if (!active) return;

    const canvas = canvasRef.current;
    const ctx = canvas?.getContext('2d');
    const reduced = window.matchMedia('(prefers-reduced-motion: reduce)').matches;
    if (!canvas || !ctx || reduced) {
      completeRef.current();
      doneRef.current();
      return;
    }

    const dpr = Math.min(window.devicePixelRatio || 1, 2);
    const w = window.innerWidth;
    const h = window.innerHeight;
    canvas.width = Math.floor(w * dpr);
    canvas.height = Math.floor(h * dpr);
    ctx.setTransform(dpr, 0, 0, dpr, 0, 0);

    const inkColor = targetTheme === 'dark' ? '#050608' : '#f8fafc';
    const rimColor =
      targetTheme === 'dark' ? 'rgba(96, 165, 250, 0.32)' : 'rgba(15, 23, 42, 0.18)';

    // The sweep travels along the diagonal from the top-right corner to the bottom-left.
    const L = Math.hypot(w, h);
    const angle = Math.atan2(h, -w);
    const margin = 170; // wave amplitude headroom so the edge fully clears both corners
    const travelStart = -L / 2 - margin;
    const travelEnd = L / 2 + margin;

    const start = performance.now();
    let swapped = false;
    let rafId = 0;

    const draw = (now: number) => {
      const t = Math.min(1, (now - start) / DURATION);
      ctx.clearRect(0, 0, w, h);

      ctx.save();
      ctx.translate(w / 2, h / 2);
      ctx.rotate(angle); // +x now points from top-right toward bottom-left
      ctx.fillStyle = inkColor;

      if (t < FADE_START) {
        const p = easeInOutCubic(Math.min(1, t / FILL_END));
        const edge = travelStart + (travelEnd - travelStart) * p;
        // Waves calm down as the sweep completes, so it settles smoothly
        const calm = 1 - Math.pow(p, 3) * 0.7;
        const phase = p * 4.2;

        ctx.beginPath();
        ctx.moveTo(-L * 1.2, -L);
        const steps = 64;
        for (let s = 0; s <= steps; s++) {
          const b = -L + (s / steps) * 2 * L;
          const wave =
            (Math.sin(b * 0.0085 + phase) * 52 + Math.cos(b * 0.021 - phase * 0.8) * 26) * calm;
          ctx.lineTo(edge + wave, b);
        }
        ctx.lineTo(-L * 1.2, L);
        ctx.closePath();
        ctx.fill();
        ctx.strokeStyle = rimColor;
        ctx.lineWidth = 2;
        ctx.stroke();
      } else {
        ctx.globalAlpha = 1 - easeOutCubic((t - FADE_START) / (1 - FADE_START));
        ctx.fillRect(-L, -L, L * 2, L * 2);
        ctx.globalAlpha = 1;
      }
      ctx.restore();

      if (t >= FILL_END && !swapped) {
        swapped = true;
        completeRef.current();
      }

      if (t < 1) {
        rafId = requestAnimationFrame(draw);
      } else {
        ctx.clearRect(0, 0, w, h);
        doneRef.current();
      }
    };

    rafId = requestAnimationFrame(draw);
    return () => cancelAnimationFrame(rafId);
  }, [active, targetTheme]);

  if (!active) return null;

  return (
    <canvas
      ref={canvasRef}
      aria-hidden="true"
      className="theme-sweep-canvas fixed inset-0 z-[120] pointer-events-none"
      style={{ width: '100vw', height: '100vh' }}
    />
  );
}
