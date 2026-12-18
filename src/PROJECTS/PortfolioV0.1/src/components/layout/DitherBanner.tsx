import { useEffect, useRef } from 'react';
import type { ThemeMode } from '../../types/portfolio';

interface DitherBannerProps {
  theme: ThemeMode;
  position: 'top' | 'bottom';
}

export function DitherBanner({ theme, position }: DitherBannerProps) {
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const pointerRef = useRef({ x: 0.5, y: 0.5, active: false });

  useEffect(() => {
    const canvas = canvasRef.current;
    if (!canvas) return;
    const ctx = canvas.getContext('2d');
    if (!ctx) return;

    const width = 920;
    const height = 160;
    canvas.width = width;
    canvas.height = height;

    // Precompute deterministic Bayer-like noise field once for silky performance
    const imageData = ctx.createImageData(width, height);
    const data = imageData.data;

    const renderField = (shiftX: number, shiftY: number) => {
      const isDark = theme === 'dark';

      // Background base
      const bgR = isDark ? 8 : 250;
      const bgG = isDark ? 9 : 251;
      const bgB = isDark ? 12 : 252;

      // Cobalt-slate stipple accent
      const fgR = isDark ? 72 : 52;
      const fgG = isDark ? 112 : 84;
      const fgB = isDark ? 196 : 158;

      const secR = isDark ? 185 : 32;
      const secG = isDark ? 202 : 48;
      const secB = isDark ? 238 : 96;

      for (let y = 0; y < height; y++) {
        const ny = position === 'top' ? y / height : 1 - y / height;
        const fade = Math.max(0, Math.min(1, 1 - Math.pow(ny, 1.35) * 1.15));

        for (let x = 0; x < width; x++) {
          const nx = x / width;
          // Three sculpted orbital wave arcs matching the architectural dither aesthetic
          const wave1 = Math.sin((nx + shiftX * 0.04) * Math.PI * 2.15 + ny * 1.9);
          const wave2 = Math.cos((nx * 1.65 - shiftX * 0.03) * Math.PI + (ny + shiftY * 0.05) * 2.6);
          const ring = Math.hypot((nx - 0.72) * 1.45, (ny - 0.15) * 0.95);
          const ring2 = Math.hypot((nx - 0.18) * 1.3, (ny - 0.05) * 1.05);

          const ridgeA = Math.exp(-Math.pow((ring - 0.42) * 3.8, 2));
          const ridgeB = Math.exp(-Math.pow((ring2 - 0.36) * 3.2, 2));
          const sweep = 0.5 + 0.5 * (wave1 * 0.58 + wave2 * 0.42);

          const density = Math.min(1, Math.max(0, (sweep * 0.62 + ridgeA * 0.78 + ridgeB * 0.56) * fade));

          // Fast deterministic blue-noise hash for organic grain stipple
          let hash = (x * 374761393 + y * 668265263) ^ 0x5bf03635;
          hash = (hash ^ (hash >>> 13)) * 1274126177;
          const threshold = ((hash ^ (hash >>> 16)) >>> 0) / 4294967295;

          const idx = (y * width + x) * 4;
          const isAccentBand = ridgeA > 0.45 || ridgeB > 0.5;
          const dotOn = density * 0.94 > threshold;

          if (dotOn) {
            const blend = isAccentBand ? 0.65 : 0.88;
            const r = Math.round(fgR * blend + secR * (1 - blend));
            const g = Math.round(fgG * blend + secG * (1 - blend));
            const b = Math.round(fgB * blend + secB * (1 - blend));
            data[idx] = r;
            data[idx + 1] = g;
            data[idx + 2] = b;
            data[idx + 3] = Math.round(255 * Math.min(1, fade * 1.08));
          } else {
            data[idx] = bgR;
            data[idx + 1] = bgG;
            data[idx + 2] = bgB;
            data[idx + 3] = Math.round(255 * Math.max(0, fade * 0.14));
          }
        }
      }
      ctx.putImageData(imageData, 0, 0);
    };

    renderField(0, 0);

    const onMove = (e: PointerEvent) => {
      const rect = canvas.getBoundingClientRect();
      if (rect.width === 0 || rect.height === 0) return;
      const inside =
        e.clientX >= rect.left &&
        e.clientX <= rect.right &&
        e.clientY >= rect.top - 40 &&
        e.clientY <= rect.bottom + 40;
      if (!inside) return;
      pointerRef.current.x = (e.clientX - rect.left) / rect.width;
      pointerRef.current.y = (e.clientY - rect.top) / rect.height;
      if (!pointerRef.current.active) {
        pointerRef.current.active = true;
        window.requestAnimationFrame(() => {
          renderField(pointerRef.current.x - 0.5, pointerRef.current.y - 0.5);
          pointerRef.current.active = false;
        });
      }
    };

    window.addEventListener('pointermove', onMove, { passive: true });
    return () => {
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
