import { useEffect, useRef } from 'react';

const INTERACTIVE =
  'a, button, input, textarea, select, summary, label, [role="button"], [data-cursor="hover"]';

/**
 * A small glossy 3D sphere that follows the pointer with a soft spring.
 * Only mounts on devices with a fine pointer (mouse / trackpad).
 */
export function Cursor3D() {
  const rootRef = useRef<HTMLDivElement | null>(null);
  const orbRef = useRef<HTMLDivElement | null>(null);

  useEffect(() => {
    if (!window.matchMedia('(hover: hover) and (pointer: fine)').matches) return;
    const root = rootRef.current;
    const orb = orbRef.current;
    if (!root || !orb) return;

    document.documentElement.classList.add('has-3d-cursor');

    let tx = -100;
    let ty = -100;
    let x = tx;
    let y = ty;
    let scale = 1;
    let targetScale = 1;
    let visible = false;
    let raf = 0;

    const onMove = (e: PointerEvent) => {
      tx = e.clientX;
      ty = e.clientY;
      if (!visible) {
        visible = true;
        x = tx;
        y = ty;
        root.style.opacity = '1';
      }
      const el = e.target as Element | null;
      targetScale = el && el.closest?.(INTERACTIVE) ? 2.1 : 1;
    };
    const onDown = () => {
      targetScale *= 0.72;
    };
    const onUp = (e: PointerEvent) => {
      const el = e.target as Element | null;
      targetScale = el && el.closest?.(INTERACTIVE) ? 2.1 : 1;
    };
    const onLeave = () => {
      visible = false;
      root.style.opacity = '0';
    };

    const frame = () => {
      const px = x;
      const py = y;
      x += (tx - x) * 0.22;
      y += (ty - y) * 0.22;
      scale += (targetScale - scale) * 0.18;

      // Stretch the sphere slightly along its direction of travel
      const vx = x - px;
      const vy = y - py;
      const speed = Math.min(1, Math.hypot(vx, vy) / 22);
      const angle = Math.atan2(vy, vx) * (180 / Math.PI);
      const stretch = 1 + speed * 0.35;
      const squash = 1 - speed * 0.15;

      root.style.transform = `translate3d(${x}px, ${y}px, 0)`;
      orb.style.transform = `rotate(${angle}deg) scale(${scale * stretch}, ${scale * squash})`;
      raf = requestAnimationFrame(frame);
    };

    window.addEventListener('pointermove', onMove, { passive: true });
    window.addEventListener('pointerdown', onDown, { passive: true });
    window.addEventListener('pointerup', onUp, { passive: true });
    document.documentElement.addEventListener('pointerleave', onLeave);
    raf = requestAnimationFrame(frame);

    return () => {
      cancelAnimationFrame(raf);
      document.documentElement.classList.remove('has-3d-cursor');
      window.removeEventListener('pointermove', onMove);
      window.removeEventListener('pointerdown', onDown);
      window.removeEventListener('pointerup', onUp);
      document.documentElement.removeEventListener('pointerleave', onLeave);
    };
  }, []);

  return (
    <div ref={rootRef} className="cursor-3d-root" aria-hidden="true">
      <div className="cursor-3d-shadow" />
      <div ref={orbRef} className="cursor-3d-orb" />
    </div>
  );
}
