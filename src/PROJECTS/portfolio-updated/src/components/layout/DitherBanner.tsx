import { useEffect, useRef } from 'react';
import type { ThemeMode } from '../../types/portfolio';

interface DitherBannerProps {
  theme: ThemeMode;
  position: 'top' | 'bottom';
}

// Low-res internal buffer, scaled up with pixelated rendering for a chunky dither look.
const WIDTH = 460;
const HEIGHT = 80;
const FRAME_MS = 1000 / 30;

function hslToRgb(h: number, s: number, l: number): [number, number, number] {
  const a = s * Math.min(l, 1 - l);
  const f = (n: number) => {
    const k = (n + h / 30) % 12;
    return l - a * Math.max(-1, Math.min(k - 3, 9 - k, 1));
  };
  return [Math.round(f(0) * 255), Math.round(f(8) * 255), Math.round(f(4) * 255)];
}

export function DitherBanner({ theme, position }: DitherBannerProps) {
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const pointerRef = useRef({ x: 0.5, y: 0.5, tx: 0.5, ty: 0.5 });

  useEffect(() => {
    const canvas = canvasRef.current;
    if (!canvas) return;
    const ctx = canvas.getContext('2d');
    if (!ctx) return;
    canvas.width = WIDTH;
    canvas.height = HEIGHT;

    const isDark = theme === 'dark';
    const bg = isDark ? [8, 9, 12] : [250, 251, 252];
    const phaseOffset = position === 'top' ? 0 : 2.4;

    // Palette LUTs: hue 192°–282° sweeps cyan -> cobalt -> indigo
    const HUE_MIN = 192;
    const HUE_RANGE = 90;
    const lutFg: [number, number, number][] = [];
    const lutSec: [number, number, number][] = [];
    for (let i = 0; i <= HUE_RANGE; i++) {
      const hue = HUE_MIN + i;
      lutFg.push(hslToRgb(hue, isDark ? 0.62 : 0.6, isDark ? 0.55 : 0.42));
      lutSec.push(hslToRgb(hue + 8, isDark ? 0.75 : 0.55, isDark ? 0.82 : 0.24));
    }

    // Static per-pixel data computed once: noise threshold + vertical fade
    const thresholds = new Float32Array(WIDTH * HEIGHT);
    const fades = new Float32Array(HEIGHT);
    for (let y = 0; y < HEIGHT; y++) {
      const ny = position === 'top' ? y / HEIGHT : 1 - y / HEIGHT;
      fades[y] = Math.max(0, Math.min(1, 1 - Math.pow(ny, 1.35) * 1.15));
      for (let x = 0; x < WIDTH; x++) {
        let hash = (x * 374761393 + y * 668265263) ^ 0x5bf03635;
        hash = (hash ^ (hash >>> 13)) * 1274126177;
        thresholds[y * WIDTH + x] = ((hash ^ (hash >>> 16)) >>> 0) / 4294967295;
      }
    }

    const image = ctx.createImageData(WIDTH, HEIGHT);
    const data = image.data;

    const render = (time: number) => {
      const t = time / 1000 + phaseOffset;
      const p = pointerRef.current;
      p.x += (p.tx - p.x) * 0.05;
      p.y += (p.ty - p.y) * 0.05;
      const px = p.x - 0.5;
      const py = p.y - 0.5;

      // Orbital centres drift on slow Lissajous paths
      const c1x = 0.72 + Math.sin(t * 0.35) * 0.16 + px * 0.06;
      const c1y = 0.15 + Math.cos(t * 0.27) * 0.12;
      const c2x = 0.18 + Math.cos(t * 0.31) * 0.14 - px * 0.05;
      const c2y = 0.05 + Math.sin(t * 0.23) * 0.1;
      const breathe1 = 0.42 + Math.sin(t * 0.55) * 0.05;
      const breathe2 = 0.36 + Math.cos(t * 0.47) * 0.05;
      const hueDrift = t * 0.22;

      for (let y = 0; y < HEIGHT; y++) {
        const ny = position === 'top' ? y / HEIGHT : 1 - y / HEIGHT;
        const fade = fades[y];
        for (let x = 0; x < WIDTH; x++) {
          const idx = (y * WIDTH + x) * 4;
          if (fade <= 0) {
            data[idx + 3] = 0;
            continue;
          }
          const nx = x / WIDTH;
          const wave1 = Math.sin((nx + t * 0.05) * Math.PI * 2.15 + ny * 1.9 + t * 0.6);
          const wave2 = Math.cos((nx * 1.65 - t * 0.04) * Math.PI + (ny + py * 0.05) * 2.6 - t * 0.5);
          const ring = Math.hypot((nx - c1x) * 1.45, (ny - c1y) * 0.95);
          const ring2 = Math.hypot((nx - c2x) * 1.3, (ny - c2y) * 1.05);

          const ridgeA = Math.exp(-Math.pow((ring - breathe1) * 3.8, 2));
          const ridgeB = Math.exp(-Math.pow((ring2 - breathe2) * 3.2, 2));
          const sweep = 0.5 + 0.5 * (wave1 * 0.58 + wave2 * 0.42);
          const density = Math.min(1, Math.max(0, (sweep * 0.62 + ridgeA * 0.78 + ridgeB * 0.56) * fade));

          if (density * 0.94 > thresholds[y * WIDTH + x]) {
            // Hue shifts across the width and over time: a living gradient
            const hueT = 0.5 + 0.5 * Math.sin(nx * 3.1 + hueDrift + ny * 1.2);
            const li = Math.round(hueT * HUE_RANGE);
            const accent = ridgeA > 0.45 || ridgeB > 0.5;
            const c = accent ? lutSec[li] : lutFg[li];
            data[idx] = c[0];
            data[idx + 1] = c[1];
            data[idx + 2] = c[2];
            data[idx + 3] = Math.round(255 * Math.min(1, fade * 1.08));
          } else {
            data[idx] = bg[0];
            data[idx + 1] = bg[1];
            data[idx + 2] = bg[2];
            data[idx + 3] = Math.round(255 * fade * 0.14);
          }
        }
      }
      ctx.putImageData(image, 0, 0);
    };

    const reduced = window.matchMedia('(prefers-reduced-motion: reduce)').matches;
    render(performance.now());
    if (reduced) return;

    let raf = 0;
    let last = 0;
    let visible = true;

    const loop = (now: number) => {
      raf = requestAnimationFrame(loop);
      if (!visible || now - last < FRAME_MS) return;
      last = now;
      render(now);
    };
    raf = requestAnimationFrame(loop);

    const observer = new IntersectionObserver(
      ([entry]) => {
        visible = entry.isIntersecting;
      },
      { rootMargin: '80px' }
    );
    observer.observe(canvas);

    const onMove = (e: PointerEvent) => {
      const rect = canvas.getBoundingClientRect();
      if (rect.width === 0 || rect.height === 0) return;
      pointerRef.current.tx = Math.max(0, Math.min(1, (e.clientX - rect.left) / rect.width));
      pointerRef.current.ty = Math.max(0, Math.min(1, (e.clientY - rect.top) / rect.height));
    };
    window.addEventListener('pointermove', onMove, { passive: true });

    return () => {
      cancelAnimationFrame(raf);
      observer.disconnect();
      window.removeEventListener('pointermove', onMove);
    };
  }, [theme, position]);

  return (
    <div
      className={`relative w-full overflow-hidden select-none pointer-events-none ${
        position === 'top' ? 'h-[128px] sm:h-[152px]' : 'h-[116px] sm:h-[144px]'
      }`}
      aria-hidden="true"
    >
      <canvas
        ref={canvasRef}
        className="w-full h-full object-cover"
        style={{ imageRendering: 'pixelated' }}
      />
      <div
        className="absolute inset-0"
        style={{
          background:
            position === 'top'
              ? 'linear-gradient(to bottom, transparent 35%, var(--bg-canvas) 100%)'
              : 'linear-gradient(to top, transparent 35%, var(--bg-canvas) 100%)',
        }}
      />
    </div>
  );
}
