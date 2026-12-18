import { useEffect, useRef } from 'react';
import type { ThemeMode } from '../../types/portfolio';

interface ThemeInkSweepProps {
  active: boolean;
  targetTheme: ThemeMode;
  onComplete: () => void;
}

export function ThemeInkSweep({ active, targetTheme, onComplete }: ThemeInkSweepProps) {
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const completedRef = useRef(false);

  useEffect(() => {
    if (!active) {
      completedRef.current = false;
      return;
    }

    const prefersReduced =
      typeof window !== 'undefined' &&
      window.matchMedia('(prefers-reduced-motion: reduce)').matches;
    if (prefersReduced) {
      onComplete();
      return;
    }

    const canvas = canvasRef.current;
    if (!canvas) {
      onComplete();
      return;
    }
    const ctx = canvas.getContext('2d');
    if (!ctx) {
      onComplete();
      return;
    }

    const w = window.innerWidth;
    const h = window.innerHeight;
    canvas.width = w;
    canvas.height = h;

    const inkColor = targetTheme === 'dark' ? '#050608' : '#f8fafc';
    const rimColor = targetTheme === 'dark' ? 'rgba(96, 165, 250, 0.35)' : 'rgba(15, 23, 42, 0.22)';

    const tendrils = Array.from({ length: 14 }, (_, i) => ({
      yRatio: (i + 0.5) / 14,
      amp: 28 + (i % 4) * 18,
      freq: 0.008 + (i % 3) * 0.004,
      phase: i * 0.85,
      speed: 0.72 + (i % 5) * 0.09,
    }));

    const duration = 640;
    const start = performance.now();
    let rafId = 0;

    const draw = (now: number) => {
      const t = Math.min(1, (now - start) / duration);
      // Fast dramatic ease-in-out curve
      const ease = t < 0.5 ? 2 * t * t : 1 - Math.pow(-2 * t + 2, 2) / 2;

      ctx.clearRect(0, 0, w, h);

      if (t < 0.58) {
        const fillProgress = Math.min(1, t / 0.52);
        const edgeX = w * (1.28 - fillProgress * 1.48);

        ctx.save();
        ctx.beginPath();
        ctx.moveTo(w + 80, -40);

        const steps = 40;
        for (let s = 0; s <= steps; s++) {
          const y = (s / steps) * (h + 80) - 40;
          const wave =
            Math.sin(y * 0.011 + ease * 5) * 62 +
            Math.cos(y * 0.029 - ease * 3) * 34;
          const x = edgeX + wave;
          ctx.lineTo(x, y);
        }

        ctx.lineTo(w + 80, h + 40);
        ctx.closePath();
        ctx.fillStyle = inkColor;
        ctx.fill();
        ctx.strokeStyle = rimColor;
        ctx.lineWidth = 2;
        ctx.stroke();

        // Organic sweeping tendrils leading the ink edge
        for (const td of tendrils) {
          const baseY = td.yRatio * h;
          const reach = (1 - Math.abs(fillProgress - 0.45) * 1.4) * 190 * td.speed;
          const startX = edgeX + 20;
          const endX = edgeX - Math.max(40, reach);

          ctx.beginPath();
          ctx.moveTo(startX, baseY - 12);
          ctx.bezierCurveTo(
            startX - reach * 0.4,
            baseY + Math.sin(td.phase + ease * 6) * td.amp,
            endX + reach * 0.25,
            baseY - Math.cos(td.phase) * td.amp * 0.7,
            endX,
            baseY
          );
          ctx.bezierCurveTo(
            endX + reach * 0.25,
            baseY + 8 - Math.cos(td.phase) * td.amp * 0.5,
            startX - reach * 0.35,
            baseY + 14 + Math.sin(td.phase + ease * 6) * td.amp,
            startX,
            baseY + 12
          );
          ctx.closePath();
          ctx.fillStyle = inkColor;
          ctx.fill();
        }
        ctx.restore();
      } else {
        const fadeOut = 1 - (t - 0.58) / 0.42;
        ctx.fillStyle = inkColor;
        ctx.globalAlpha = Math.max(0, fadeOut);
        ctx.fillRect(0, 0, w, h);
        ctx.globalAlpha = 1;
      }

      if (t >= 0.44 && !completedRef.current) {
        completedRef.current = true;
        onComplete();
      }

      if (t < 1) {
        rafId = window.requestAnimationFrame(draw);
      } else {
        ctx.clearRect(0, 0, w, h);
      }
    };

    rafId = window.requestAnimationFrame(draw);
    return () => {
      window.cancelAnimationFrame(rafId);
    };
  }, [active, targetTheme, onComplete]);

  if (!active) return null;

  return (
    <canvas
      ref={canvasRef}
      aria-hidden="true"
      className="fixed inset-0 z-[120] w-screen h-screen pointer-events-none"
    />
  );
}
