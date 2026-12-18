import { useEffect, useRef, useState } from 'react';
import {
  ArrowRight,
  Bookmark,
  Check,
  ChevronDown,
  ChevronRight,
  Copy,
  Download,
  Pause,
  Play,
  Shuffle,
} from 'lucide-react';
import type { ThemeMode, UiComponentItem } from '../../types/portfolio';
import { copyTextToClipboard } from '../../utils/portfolioLogic';

interface UiLabSectionProps {
  items: UiComponentItem[];
  theme: ThemeMode;
  onViewAll: () => void;
  onNotify: (message: string) => void;
}

const SCULPTURE_PALETTES = [
  { id: 'blue', label: 'Blue', dot: '#2563eb', base: [59, 130, 246], highlight: [191, 219, 254] },
  { id: 'obsidian', label: 'Silver', dot: '#94a3b8', base: [148, 163, 184], highlight: [248, 250, 252] },
  { id: 'ember', label: 'Ember', dot: '#f97316', base: [249, 115, 22], highlight: [254, 215, 170] },
  { id: 'emerald', label: 'Jade', dot: '#10b981', base: [16, 185, 129], highlight: [167, 243, 208] },
] as const;

const SCULPTURE_SHAPES = ['Tidal Loop', 'Helix Ribbon', 'Lattice Ring'] as const;

const LIGHTING_PRESETS = [
  {
    id: 'dawn',
    label: 'Dawn',
    darkGrad: 'radial-gradient(ellipse 80% 75% at 50% 45%, rgba(59, 130, 246, 0.22), transparent 72%)',
    lightGrad: 'radial-gradient(ellipse 80% 75% at 50% 45%, rgba(251, 191, 36, 0.22), transparent 72%)',
  },
  {
    id: 'noon',
    label: 'Noon',
    darkGrad: 'radial-gradient(ellipse 80% 75% at 50% 45%, rgba(226, 232, 240, 0.16), transparent 72%)',
    lightGrad: 'radial-gradient(ellipse 80% 75% at 50% 45%, rgba(59, 130, 246, 0.18), transparent 72%)',
  },
  {
    id: 'dusk',
    label: 'Dusk',
    darkGrad: 'radial-gradient(ellipse 80% 75% at 50% 45%, rgba(249, 115, 22, 0.22), transparent 72%)',
    lightGrad: 'radial-gradient(ellipse 80% 75% at 50% 45%, rgba(244, 63, 94, 0.2), transparent 72%)',
  },
  {
    id: 'midnight',
    label: 'Midnight',
    darkGrad: 'radial-gradient(ellipse 80% 75% at 50% 45%, rgba(99, 102, 241, 0.28), transparent 72%)',
    lightGrad: 'radial-gradient(ellipse 80% 75% at 50% 45%, rgba(30, 41, 59, 0.22), transparent 72%)',
  },
] as const;

function RoomStage({
  children,
  overlayStyle,
}: {
  children: React.ReactNode;
  overlayStyle?: React.CSSProperties;
}) {
  return (
    <div className="ui-room-stage w-full aspect-[16/11] rounded-xl border" style={{ borderColor: 'var(--border-hairline)' }}>
      {/* Architectural 3D room walls */}
      <div aria-hidden="true" className="ui-room-back absolute inset-x-[14%] inset-y-[12%] border" style={{ borderColor: 'var(--stage-line)' }} />
      <div aria-hidden="true" className="ui-room-floor absolute inset-x-[-20%] top-[68%] h-[62%]" />
      <div aria-hidden="true" className="ui-room-left absolute left-0 top-[6%] bottom-[6%] w-[19%]" />
      <div aria-hidden="true" className="ui-room-right absolute right-0 top-[6%] bottom-[6%] w-[19%]" />
      {overlayStyle && (
        <div
          aria-hidden="true"
          className="absolute inset-0 transition-all duration-500 pointer-events-none"
          style={overlayStyle}
        />
      )}
      <div className="relative z-10 w-full h-full flex items-center justify-center p-4">
        {children}
      </div>
    </div>
  );
}

export function TidalLoopWidget({
  theme,
  onTitleChange,
  onNotify,
}: {
  theme: ThemeMode;
  onTitleChange?: (label: string) => void;
  onNotify: (msg: string) => void;
}) {
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const [glassEnabled, setGlassEnabled] = useState(true);
  const [tint, setTint] = useState(32);
  const [playing, setPlaying] = useState(true);
  const [bookmarked, setBookmarked] = useState(false);
  const [paletteIdx, setPaletteIdx] = useState(0);
  const [shapeIdx, setShapeIdx] = useState(0);
  const [colorMenuOpen, setColorMenuOpen] = useState(false);

  const palette = SCULPTURE_PALETTES[paletteIdx];
  const shapeName = SCULPTURE_SHAPES[shapeIdx];

  useEffect(() => {
    onTitleChange?.(shapeName);
  }, [shapeName, onTitleChange]);

  useEffect(() => {
    const canvas = canvasRef.current;
    if (!canvas) return;
    const ctx = canvas.getContext('2d');
    if (!ctx) return;

    const w = 420;
    const h = 280;
    canvas.width = w;
    canvas.height = h;

    let rafId = 0;
    let angle = 0.6;
    const isDark = theme === 'dark';

    const drawFrame = () => {
      ctx.clearRect(0, 0, w, h);
      const cx = w / 2;
      const cy = h / 2 + 4;
      const points: { x: number; y: number; z: number; alpha: number }[] = [];

      const countU = 78;
      const countV = 12;

      for (let i = 0; i < countU; i++) {
        const u = (i / countU) * Math.PI * 2;
        for (let j = 0; j < countV; j++) {
          const v = (j / countV) * Math.PI * 2;
          let x = 0;
          let y = 0;
          let z = 0;

          if (shapeIdx === 0) {
            // Tidal Loop (trefoil torus knot)
            const p = 2;
            const q = 3;
            const r = 46 + 18 * Math.cos(q * u);
            const tubeR = 14 + (glassEnabled ? 4 : 0) * Math.sin(u * 4 + angle);
            x = (r + tubeR * Math.cos(v)) * Math.cos(p * u);
            y = (r + tubeR * Math.cos(v)) * Math.sin(p * u);
            z = 26 * Math.sin(q * u) + tubeR * Math.sin(v);
          } else if (shapeIdx === 1) {
            // Helix Ribbon
            const rad = 54 + 14 * Math.cos(u * 3);
            x = Math.cos(u * 2) * rad + Math.cos(v) * 16;
            y = Math.sin(u) * 52 + Math.sin(v) * 12;
            z = Math.sin(u * 2) * rad;
          } else {
            // Lattice Ring
            const major = 58;
            const minor = 22;
            x = (major + minor * Math.cos(v)) * Math.cos(u);
            y = minor * Math.sin(v) + Math.sin(u * 5 + angle) * 8;
            z = (major + minor * Math.cos(v)) * Math.sin(u);
          }

          // Rotate 3D
          const cosY = Math.cos(angle);
          const sinY = Math.sin(angle);
          const rx = x * cosY - z * sinY;
          const rz = x * sinY + z * cosY;

          const cosX = Math.cos(0.45);
          const sinX = Math.sin(0.45);
          const ry = y * cosX - rz * sinX;
          const finalZ = y * sinX + rz * cosX;

          const scale = 250 / (250 + finalZ);
          points.push({
            x: cx + rx * scale,
            y: cy + ry * scale,
            z: finalZ,
            alpha: Math.max(0.18, Math.min(1, (scale - 0.55) * 1.45)),
          });
        }
      }

      points.sort((a, b) => a.z - b.z);
      const tintRatio = tint / 100;

      for (const pt of points) {
        const size = glassEnabled ? 1.6 + pt.alpha * 1.5 : 1.1 + pt.alpha * 0.9;
        const r = Math.round(palette.base[0] * tintRatio + palette.highlight[0] * (1 - tintRatio));
        const g = Math.round(palette.base[1] * tintRatio + palette.highlight[1] * (1 - tintRatio));
        const b = Math.round(palette.base[2] * tintRatio + palette.highlight[2] * (1 - tintRatio));

        const opacity = isDark
          ? pt.alpha * (glassEnabled ? 0.88 : 0.72)
          : pt.alpha * (glassEnabled ? 0.82 : 0.9);

        ctx.fillStyle = `rgba(${r}, ${g}, ${b}, ${opacity.toFixed(3)})`;
        ctx.beginPath();
        ctx.arc(pt.x, pt.y, size, 0, Math.PI * 2);
        ctx.fill();
      }
    };

    const loop = () => {
      if (playing) {
        angle += 0.014;
      }
      drawFrame();
      rafId = window.requestAnimationFrame(loop);
    };

    const prefersReduced =
      typeof window !== 'undefined' &&
      window.matchMedia('(prefers-reduced-motion: reduce)').matches;
    if (prefersReduced) {
      drawFrame();
    } else {
      rafId = window.requestAnimationFrame(loop);
    }

    return () => window.cancelAnimationFrame(rafId);
  }, [glassEnabled, tint, playing, palette, shapeIdx, theme]);

  const handleDownload = () => {
    const canvas = canvasRef.current;
    if (!canvas) return;
    const url = canvas.toDataURL('image/png');
    const a = document.createElement('a');
    a.href = url;
    a.download = `${shapeName.toLowerCase().replace(/\s+/g, '-')}.png`;
    a.click();
    onNotify(`Saved ${shapeName} snapshot`);
  };

  return (
    <RoomStage>
      <canvas ref={canvasRef} className="w-full h-full object-contain pointer-events-none" />

      {/* Top floating glass control strip */}
      <div
        className="absolute top-3 left-3 flex items-center gap-2.5 h-8 px-2.5 rounded-full border backdrop-blur-md text-[11.5px]"
        style={{
          backgroundColor: theme === 'dark' ? 'rgba(15, 18, 25, 0.78)' : 'rgba(255, 255, 255, 0.85)',
          borderColor: 'var(--border-strong)',
          color: 'var(--text-primary)',
        }}
      >
        <span className="font-medium">Glass</span>
        <button
          type="button"
          role="switch"
          aria-checked={glassEnabled}
          aria-label="Toggle glass shader mode"
          onClick={() => setGlassEnabled((v) => !v)}
          className={`relative w-8 h-4.5 rounded-full transition-colors cursor-pointer ${
            glassEnabled ? 'bg-blue-600' : 'bg-slate-400/50'
          }`}
        >
          <span
            className={`absolute top-0.5 w-3.5 h-3.5 rounded-full bg-white shadow-sm transition-transform ${
              glassEnabled ? 'left-4' : 'left-0.5'
            }`}
          />
        </button>

        <span className="ml-0.5 font-medium">Tint</span>
        <input
          type="range"
          min={0}
          max={100}
          value={tint}
          onChange={(e) => setTint(Number(e.target.value))}
          aria-label="Sculpture tint intensity"
          className="w-16 accent-blue-600 cursor-pointer"
        />
        <span className="w-8 font-mono-tabular text-[11px]" style={{ color: 'var(--text-muted)' }}>
          {tint}%
        </span>
      </div>

      <button
        type="button"
        onClick={() => {
          setBookmarked((b) => !b);
          onNotify(bookmarked ? 'Removed from saved studies' : 'Saved sculpture preset');
        }}
        aria-label={bookmarked ? 'Remove sculpture bookmark' : 'Bookmark sculpture'}
        className="absolute top-3 right-3 w-8 h-8 rounded-full border backdrop-blur-md flex items-center justify-center cursor-pointer transition-colors"
        style={{
          backgroundColor: theme === 'dark' ? 'rgba(15, 18, 25, 0.78)' : 'rgba(255, 255, 255, 0.85)',
          borderColor: 'var(--border-strong)',
          color: bookmarked ? '#3b82f6' : 'var(--text-primary)',
        }}
      >
        <Bookmark className={`w-3.5 h-3.5 ${bookmarked ? 'fill-current' : ''}`} />
      </button>

      {/* Bottom floating playback bar */}
      <div
        className="absolute bottom-3 left-1/2 -translate-x-1/2 flex items-center gap-1.5 h-9 px-2.5 rounded-full border backdrop-blur-md text-[11.5px]"
        style={{
          backgroundColor: theme === 'dark' ? 'rgba(15, 18, 25, 0.82)' : 'rgba(255, 255, 255, 0.88)',
          borderColor: 'var(--border-strong)',
          color: 'var(--text-primary)',
        }}
      >
        <button
          type="button"
          onClick={() => setPlaying((p) => !p)}
          aria-label={playing ? 'Pause sculpture' : 'Play sculpture'}
          className="p-1.5 rounded-full hover:bg-black/10 dark:hover:bg-white/10 cursor-pointer"
        >
          {playing ? <Pause className="w-3.5 h-3.5" /> : <Play className="w-3.5 h-3.5" />}
        </button>

        <div className="relative">
          <button
            type="button"
            onClick={() => setColorMenuOpen((o) => !o)}
            className="inline-flex items-center gap-1.5 h-6 px-2 rounded-full border cursor-pointer"
            style={{ borderColor: 'var(--border-hairline)' }}
            aria-label="Choose sculpture color"
          >
            <span className="w-2.5 h-2.5 rounded-full" style={{ backgroundColor: palette.dot }} />
            <span>{palette.label}</span>
            <ChevronDown className="w-3 h-3 opacity-60" />
          </button>

          {colorMenuOpen && (
            <div
              className="absolute bottom-8 left-0 min-w-[104px] rounded-lg border p-1 shadow-xl z-20"
              style={{
                backgroundColor: 'var(--bg-elevated)',
                borderColor: 'var(--border-strong)',
              }}
            >
              {SCULPTURE_PALETTES.map((p, idx) => (
                <button
                  key={p.id}
                  type="button"
                  onClick={() => {
                    setPaletteIdx(idx);
                    setColorMenuOpen(false);
                  }}
                  className="w-full flex items-center gap-2 px-2 py-1 rounded text-[11.5px] cursor-pointer hover:bg-black/5 dark:hover:bg-white/10"
                  style={{ color: 'var(--text-primary)' }}
                >
                  <span className="w-2 h-2 rounded-full" style={{ backgroundColor: p.dot }} />
                  <span>{p.label}</span>
                </button>
              ))}
            </div>
          )}
        </div>

        <button
          type="button"
          onClick={() => setShapeIdx((s) => (s + 1) % SCULPTURE_SHAPES.length)}
          aria-label="Shuffle sculpture geometry"
          title="Switch sculpture shape"
          className="p-1.5 rounded-full hover:bg-black/10 dark:hover:bg-white/10 cursor-pointer"
        >
          <Shuffle className="w-3.5 h-3.5" />
        </button>

        <button
          type="button"
          onClick={handleDownload}
          aria-label="Download sculpture snapshot"
          title="Download PNG"
          className="p-1.5 rounded-full hover:bg-black/10 dark:hover:bg-white/10 cursor-pointer"
        >
          <Download className="w-3.5 h-3.5" />
        </button>
      </div>
    </RoomStage>
  );
}

export function CollectionButtonWidget({ onNotify }: { onNotify: (msg: string) => void }) {
  const [saved, setSaved] = useState(false);

  return (
    <RoomStage>
      <button
        type="button"
        onClick={() => {
          const next = !saved;
          setSaved(next);
          onNotify(next ? 'Added to collection' : 'Removed from collection');
        }}
        className={`group inline-flex items-center gap-4 h-14 px-7 rounded-full font-medium text-[15.5px] transition-all duration-200 cursor-pointer active:scale-[0.97] ${
          saved
            ? 'bg-emerald-600 text-white shadow-[0_14px_34px_-10px_rgba(16,185,129,0.75)]'
            : 'bg-gradient-to-b from-blue-500 to-blue-700 text-white shadow-[0_16px_38px_-10px_rgba(37,99,235,0.78)] hover:-translate-y-0.5'
        }`}
      >
        <span>{saved ? 'Saved to collection' : 'Add to collection'}</span>
        <span className="w-7 h-7 rounded-full bg-white/18 flex items-center justify-center">
          {saved ? <Check className="w-4 h-4" /> : <Bookmark className="w-4 h-4" />}
        </span>
      </button>
    </RoomStage>
  );
}

export function SlideToConfirmWidget({
  theme,
  onNotify,
}: {
  theme: ThemeMode;
  onNotify: (msg: string) => void;
}) {
  const trackRef = useRef<HTMLDivElement | null>(null);
  const [progress, setProgress] = useState(0);
  const [confirmed, setConfirmed] = useState(false);
  const draggingRef = useRef(false);

  const updateFromClientX = (clientX: number) => {
    const track = trackRef.current;
    if (!track || confirmed) return;
    const rect = track.getBoundingClientRect();
    const maxTravel = rect.width - 52;
    const next = Math.max(0, Math.min(1, (clientX - rect.left - 26) / maxTravel));
    setProgress(next);
    if (next >= 0.85) {
      setProgress(1);
      setConfirmed(true);
      draggingRef.current = false;
      onNotify('Action confirmed');
    }
  };

  useEffect(() => {
    const onMove = (e: PointerEvent) => {
      if (!draggingRef.current) return;
      updateFromClientX(e.clientX);
    };
    const onUp = () => {
      if (!draggingRef.current) return;
      draggingRef.current = false;
      setProgress((prev) => (prev >= 0.85 ? 1 : 0));
    };
    window.addEventListener('pointermove', onMove);
    window.addEventListener('pointerup', onUp);
    return () => {
      window.removeEventListener('pointermove', onMove);
      window.removeEventListener('pointerup', onUp);
    };
  });

  const handleResetOrConfirmKey = () => {
    if (confirmed) {
      setConfirmed(false);
      setProgress(0);
    } else {
      setConfirmed(true);
      setProgress(1);
      onNotify('Action confirmed');
    }
  };

  return (
    <RoomStage>
      <div
        ref={trackRef}
        className="relative w-full max-w-[268px] h-14 rounded-full border p-1 flex items-center select-none overflow-hidden shadow-lg"
        style={{
          backgroundColor: theme === 'dark' ? 'rgba(20, 24, 33, 0.92)' : 'rgba(241, 245, 249, 0.95)',
          borderColor: confirmed ? 'rgba(16, 185, 129, 0.55)' : 'var(--border-strong)',
        }}
      >
        <div
          aria-hidden="true"
          className="absolute inset-0 transition-opacity duration-200 pointer-events-none"
          style={{
            background: confirmed
              ? 'linear-gradient(90deg, rgba(16,185,129,0.22), rgba(16,185,129,0.1))'
              : 'linear-gradient(90deg, rgba(59,130,246,0.24), transparent)',
            opacity: confirmed ? 1 : progress * 0.9,
          }}
        />

        <span
          className="w-full text-center text-[13.5px] font-medium pl-10 transition-opacity duration-150"
          style={{
            color: confirmed ? '#10b981' : 'var(--text-secondary)',
            opacity: confirmed ? 1 : Math.max(0.25, 1 - progress * 1.15),
          }}
        >
          {confirmed ? 'Confirmed — click to reset' : 'Slide to confirm'}
        </span>

        <button
          type="button"
          onPointerDown={(e) => {
            if (confirmed) {
              setConfirmed(false);
              setProgress(0);
              return;
            }
            draggingRef.current = true;
            e.currentTarget.setPointerCapture?.(e.pointerId);
          }}
          onClick={() => {
            if (confirmed) {
              setConfirmed(false);
              setProgress(0);
            }
          }}
          onKeyDown={(e) => {
            if (e.key === 'Enter' || e.key === ' ') {
              e.preventDefault();
              handleResetOrConfirmKey();
            }
          }}
          aria-label={confirmed ? 'Reset slide confirmation' : 'Slide handle to confirm'}
          className={`absolute left-1 w-12 h-12 rounded-full flex items-center justify-center text-white cursor-grab active:cursor-grabbing transition-all ${
            confirmed
              ? 'bg-emerald-500 shadow-[0_0_24px_rgba(16,185,129,0.55)]'
              : 'bg-gradient-to-br from-blue-400 to-blue-700 shadow-[0_0_22px_rgba(59,130,246,0.55)]'
          }`}
          style={{
            transform: `translateX(${progress * 212}px)`,
            transitionDuration: draggingRef.current ? '0ms' : '240ms',
          }}
        >
          {confirmed ? <Check className="w-5 h-5" /> : <ChevronRight className="w-5 h-5" />}
        </button>
      </div>
    </RoomStage>
  );
}

export function SelectLightingWidget({ theme }: { theme: ThemeMode }) {
  const [selectedId, setSelectedId] = useState<(typeof LIGHTING_PRESETS)[number]['id']>('dawn');
  const [open, setOpen] = useState(false);

  const selected = LIGHTING_PRESETS.find((p) => p.id === selectedId) ?? LIGHTING_PRESETS[0];

  return (
    <RoomStage
      overlayStyle={{
        background: theme === 'dark' ? selected.darkGrad : selected.lightGrad,
      }}
    >
      <div className="relative w-full max-w-[240px]">
        <span
          className="inline-block mb-2 px-2.5 py-0.5 rounded-full text-[11.5px] font-medium border backdrop-blur-md"
          style={{
            backgroundColor: theme === 'dark' ? 'rgba(20, 24, 33, 0.8)' : 'rgba(255, 255, 255, 0.88)',
            borderColor: 'var(--border-hairline)',
            color: 'var(--text-primary)',
          }}
        >
          Light
        </span>

        <button
          type="button"
          onClick={() => setOpen((o) => !o)}
          aria-expanded={open}
          aria-haspopup="listbox"
          className="w-full h-14 px-5 rounded-full border backdrop-blur-xl flex items-center justify-between text-[15px] font-medium cursor-pointer shadow-lg transition-colors"
          style={{
            backgroundColor: theme === 'dark' ? 'rgba(20, 24, 34, 0.65)' : 'rgba(255, 255, 255, 0.72)',
            borderColor: 'var(--border-strong)',
            color: 'var(--text-primary)',
          }}
        >
          <span>{selected.label}</span>
          <ChevronDown className={`w-4 h-4 transition-transform ${open ? 'rotate-180' : ''}`} />
        </button>

        {open && (
          <div
            role="listbox"
            className="absolute left-0 right-0 mt-2 rounded-2xl border p-1.5 backdrop-blur-xl shadow-2xl z-20"
            style={{
              backgroundColor: 'var(--bg-elevated)',
              borderColor: 'var(--border-strong)',
            }}
          >
            {LIGHTING_PRESETS.map((preset) => {
              const active = preset.id === selectedId;
              return (
                <button
                  key={preset.id}
                  type="button"
                  role="option"
                  aria-selected={active}
                  onClick={() => {
                    setSelectedId(preset.id);
                    setOpen(false);
                  }}
                  className="w-full flex items-center justify-between px-3.5 py-2 rounded-xl text-[13.5px] font-medium cursor-pointer transition-colors hover:bg-black/5 dark:hover:bg-white/10"
                  style={{
                    color: active ? '#3b82f6' : 'var(--text-primary)',
                  }}
                >
                  <span>{preset.label}</span>
                  {active && <Check className="w-3.5 h-3.5" />}
                </button>
              );
            })}
          </div>
        )}
      </div>
    </RoomStage>
  );
}

export function UiLabSection({
  items,
  theme,
  onViewAll,
  onNotify,
}: UiLabSectionProps) {
  const [copiedId, setCopiedId] = useState<string | null>(null);
  const [sculptureTitle, setSculptureTitle] = useState('Tidal Loop');

  const handleCopyPrompt = async (item: UiComponentItem) => {
    const ok = await copyTextToClipboard(item.prompt);
    if (ok) {
      setCopiedId(item.id);
      onNotify(`Copied prompt for ${item.id === 'tidal-loop' ? sculptureTitle : item.title}`);
      window.setTimeout(() => setCopiedId((prev) => (prev === item.id ? null : prev)), 1800);
    }
  };

  return (
    <section id="ui" className="px-5 sm:px-10 py-12 scroll-mt-20">
      <div className="flex items-baseline justify-between gap-4 mb-6">
        <h2
          className="font-display text-[22px] sm:text-[24px] font-semibold tracking-tight"
          style={{ color: 'var(--text-primary)' }}
        >
          UI
        </h2>
        <button
          type="button"
          onClick={onViewAll}
          aria-label="More UI components in Fold"
          className="inline-flex items-center gap-1 text-[13.5px] font-medium cursor-pointer transition-colors hover:text-[var(--text-primary)] whitespace-nowrap"
          style={{ color: 'var(--text-secondary)' }}
        >
          <span>View all</span>
          <ArrowRight className="w-3.5 h-3.5" />
        </button>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-x-6 gap-y-8">
        {items.map((item) => {
          const isCopied = copiedId === item.id;
          const displayLabel = item.id === 'tidal-loop' ? sculptureTitle : item.title;

          return (
            <article key={item.id} className="flex flex-col">
              {item.id === 'tidal-loop' && (
                <TidalLoopWidget
                  theme={theme}
                  onTitleChange={setSculptureTitle}
                  onNotify={onNotify}
                />
              )}
              {item.id === 'collection' && <CollectionButtonWidget onNotify={onNotify} />}
              {item.id === 'slide-confirm' && (
                <SlideToConfirmWidget theme={theme} onNotify={onNotify} />
              )}
              {item.id === 'select' && <SelectLightingWidget theme={theme} />}

              <div className="mt-3 flex items-center justify-between gap-3">
                <span className="text-[13.5px] font-medium" style={{ color: 'var(--text-primary)' }}>
                  {displayLabel}
                </span>

                <button
                  type="button"
                  onClick={() => handleCopyPrompt(item)}
                  aria-label={`Copy prompt for ${displayLabel}`}
                  className="inline-flex items-center gap-1.5 text-[12.5px] font-medium cursor-pointer transition-colors hover:text-[var(--text-primary)] whitespace-nowrap"
                  style={{ color: isCopied ? '#10b981' : 'var(--text-muted)' }}
                >
                  {isCopied ? (
                    <Check className="w-3.5 h-3.5" />
                  ) : (
                    <Copy className="w-3.5 h-3.5" />
                  )}
                  <span role="status">{isCopied ? 'Copied' : 'Copy prompt'}</span>
                </button>
              </div>
            </article>
          );
        })}
      </div>
    </section>
  );
}
