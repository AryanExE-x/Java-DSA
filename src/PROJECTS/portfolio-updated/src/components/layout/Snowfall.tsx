import { useEffect, useRef } from 'react';
import type { ThemeMode } from '../../types/portfolio';

interface Flake {
  x: number;
  y: number;
  r: number;
  vy: number;
  drift: number;
  phase: number;
  alpha: number;
}

/**
 * Full-window snowfall. Black flakes in light theme, white flakes in dark theme.
 * The flake colour eases between the two so a theme switch never pops.
 */
export function Snowfall({ theme }: { theme: ThemeMode }) {
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const targetRef = useRef(theme === 'dark' ? 255 : 0);

  useEffect(() => {
    targetRef.current = theme === 'dark' ? 255 : 0;
  }, [theme]);

  useEffect(() => {
    const canvas = canvasRef.current;
    if (!canvas) return;
    const ctx = canvas.getContext('2d');
    if (!ctx) return;
    if (window.matchMedia('(prefers-reduced-motion: reduce)').matches) return;

    let w = 0;
    let h = 0;
    let flakes: Flake[] = [];
    let tone = targetRef.current;
    let fade = 0;
    let raf = 0;
    let last = performance.now();

    const makeFlake = (spawnAbove: boolean): Flake => {
      const depth = Math.random();
      return {
        x: Math.random() * w,
        y: spawnAbove ? -10 - Math.random() * 40 : Math.random() * h,
        r: 0.6 + depth * 1.5,
        vy: 16 + depth * 38,
        drift: 6 + Math.random() * 14,
        phase: Math.random() * Math.PI * 2,
        alpha: 0.25 + depth * 0.45,
      };
    };

    const resize = () => {
      const dpr = Math.min(window.devicePixelRatio || 1, 2);
      w = window.innerWidth;
      h = window.innerHeight;
      canvas.width = Math.floor(w * dpr);
      canvas.height = Math.floor(h * dpr);
      canvas.style.width = `${w}px`;
      canvas.style.height = `${h}px`;
      ctx.setTransform(dpr, 0, 0, dpr, 0, 0);
      const count = Math.round(Math.min(170, Math.max(55, (w * h) / 11000)));
      flakes = Array.from({ length: count }, () => makeFlake(false));
    };

    const frame = (now: number) => {
      const dt = Math.min(0.05, (now - last) / 1000);
      last = now;

      // Smooth colour transition between black and white snow
      tone += (targetRef.current - tone) * Math.min(1, dt * 2.6);
      fade = Math.min(1, fade + dt * 0.8);
      const c = Math.round(tone);

      ctx.clearRect(0, 0, w, h);
      for (const f of flakes) {
        f.y += f.vy * dt;
        f.phase += dt * 0.9;
        const x = f.x + Math.sin(f.phase) * f.drift;
        if (f.y - f.r > h) {
          Object.assign(f, makeFlake(true));
        }
        ctx.beginPath();
        ctx.arc(x, f.y, f.r, 0, Math.PI * 2);
        ctx.fillStyle = `rgba(${c}, ${c}, ${c}, ${f.alpha * fade})`;
        ctx.fill();
      }
      raf = requestAnimationFrame(frame);
    };

    const onVisibility = () => {
      cancelAnimationFrame(raf);
      if (!document.hidden) {
        last = performance.now();
        raf = requestAnimationFrame(frame);
      }
    };

    resize();
    window.addEventListener('resize', resize);
    document.addEventListener('visibilitychange', onVisibility);
    raf = requestAnimationFrame(frame);
    return () => {
      cancelAnimationFrame(raf);
      window.removeEventListener('resize', resize);
      document.removeEventListener('visibilitychange', onVisibility);
    };
  }, []);

  return (
    <canvas
      ref={canvasRef}
      aria-hidden="true"
      className="snowfall-canvas fixed inset-0 z-[100] pointer-events-none"
    />
  );
}
