import Lenis from 'lenis';

let instance: Lenis | null = null;

export function initSmoothScroll(): () => void {
  if (window.matchMedia('(prefers-reduced-motion: reduce)').matches) {
    return () => undefined;
  }

  const lenis = new Lenis({
    duration: 1.25,
    easing: (t: number) => 1 - Math.pow(1 - t, 4),
    smoothWheel: true,
    wheelMultiplier: 0.9,
    anchors: { offset: -72 },
    // Let dialogs, drawers and the drawing canvas scroll natively
    prevent: (node: Element) =>
      !!node.closest('[role="dialog"], [data-lenis-prevent], canvas'),
  });
  instance = lenis;

  let raf = 0;
  const tick = (time: number) => {
    lenis.raf(time);
    raf = requestAnimationFrame(tick);
  };
  raf = requestAnimationFrame(tick);

  return () => {
    cancelAnimationFrame(raf);
    lenis.destroy();
    instance = null;
  };
}

/** Smooth-scroll to an element id (falls back to native scrolling). */
export function scrollToId(id: string) {
  const el = document.getElementById(id);
  if (!el) return;
  if (instance) instance.scrollTo(el, { offset: -72, duration: 1.4 });
  else el.scrollIntoView({ behavior: 'smooth' });
}
