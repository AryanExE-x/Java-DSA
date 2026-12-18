import { ArrowRight } from 'lucide-react';
import type { DesignPiece } from '../../types/portfolio';
import { BrandMark } from '../layout/BrandMark';

interface DesignSectionProps {
  designs: DesignPiece[];
  onSelectDesign: (design: DesignPiece) => void;
  onViewAll: () => void;
}

export function DesignArtwork({ variant }: { variant: DesignPiece['variant'] }) {
  switch (variant) {
    case 'scroll-site':
      return (
        <div className="relative w-full h-full bg-gradient-to-br from-[#2563eb] via-[#3b82f6] to-[#dbeafe] overflow-hidden flex items-center justify-center">
          <div
            aria-hidden="true"
            className="absolute inset-0 opacity-25"
            style={{
              backgroundImage:
                'radial-gradient(circle at 25% 20%, rgba(255,255,255,0.9), transparent 45%), radial-gradient(circle at 75% 80%, rgba(15,23,42,0.4), transparent 50%)',
            }}
          />
          <svg viewBox="0 0 360 220" className="absolute inset-0 w-full h-full" aria-hidden="true">
            <circle cx="180" cy="110" r="90" fill="none" stroke="rgba(255,255,255,0.35)" strokeWidth="1" />
            <ellipse cx="180" cy="148" rx="160" ry="38" fill="none" stroke="#bef264" strokeWidth="5" />
            <circle cx="290" cy="128" r="14" fill="#0f172a" opacity="0.2" />
          </svg>
          <span className="relative font-display text-[36px] sm:text-[42px] font-bold tracking-tighter text-white drop-shadow-sm select-none">
            TO DESIGN
          </span>
        </div>
      );

    case 'intro-mark':
      return (
        <div className="relative w-full h-full bg-[#050608] flex items-center justify-center overflow-hidden">
          <div
            aria-hidden="true"
            className="absolute w-44 h-44 rounded-full bg-white/15 blur-2xl"
          />
          <BrandMark className="relative w-24 h-24 text-white drop-shadow-[0_0_24px_rgba(255,255,255,0.45)]" />
        </div>
      );

    case 'stack-wave':
      return (
        <div className="relative w-full h-full bg-[#e2eaf6] flex items-center justify-center overflow-hidden">
          <div className="flex items-center -space-x-6">
            {[0, 1, 2, 3, 4].map((idx) => (
              <div
                key={idx}
                className="w-16 h-24 rounded-xl border border-slate-900/15 shadow-lg transition-transform duration-300"
                style={{
                  background:
                    idx % 2 === 0
                      ? 'linear-gradient(160deg, #0f172a, #1e3a8a)'
                      : 'linear-gradient(160deg, #f8fafc, #cbd5e1)',
                  transform: `translateY(${Math.sin(idx * 1.15) * 16}px) rotate(${(idx - 2) * 5}deg)`,
                }}
              />
            ))}
          </div>
        </div>
      );

    case 'halden-saltire':
      return (
        <div className="relative w-full h-full bg-[#111318] flex items-center justify-center overflow-hidden">
          <svg viewBox="0 0 220 140" className="w-36 h-28" aria-hidden="true">
            <rect x="46" y="18" width="128" height="104" rx="18" fill="none" stroke="rgba(255,255,255,0.14)" strokeWidth="1.5" />
            <path d="M78 38 L142 102 M142 38 L78 102" stroke="#f8fafc" strokeWidth="14" strokeLinecap="square" />
            <circle cx="110" cy="70" r="8" fill="#3b82f6" />
          </svg>
        </div>
      );

    case 'ostra-lens':
      return (
        <div className="relative w-full h-full bg-gradient-to-br from-[#0b1020] via-[#101828] to-[#050608] flex items-center justify-center overflow-hidden">
          <div className="relative w-28 h-28 rounded-full border-[10px] border-white/15 flex items-center justify-center">
            <div className="w-16 h-16 rounded-full border-[6px] border-blue-400/70 shadow-[0_0_30px_rgba(59,130,246,0.5)]" />
          </div>
        </div>
      );

    case 'orbit-chain':
      return (
        <div className="relative w-full h-full bg-[#f8fafc] flex items-center justify-center gap-6 overflow-hidden">
          <div className="w-12 h-12 rounded-full bg-gradient-to-br from-blue-600/80 to-indigo-400/40 blur-[2px]" />
          <span
            className="font-display text-[50px] font-bold tracking-tight text-slate-900 select-none"
            style={{ filter: 'blur(0.8px)', opacity: 0.9 }}
          >
            What
          </span>
        </div>
      );

    case 'signal-bars':
      return (
        <div className="relative w-full h-full bg-[#eb361a] flex flex-col items-center justify-center overflow-hidden leading-[0.82]">
          {Array.from({ length: 8 }).map((_, i) => (
            <span
              key={i}
              className="font-display text-[26px] font-extrabold tracking-tight text-[#0d0d0d] select-none"
            >
              SIGNAL
            </span>
          ))}
        </div>
      );

    case 'meridian-plus':
      return (
        <div className="relative w-full h-full bg-[#0a0d12] flex items-center justify-center overflow-hidden">
          <div
            aria-hidden="true"
            className="absolute inset-0 opacity-20"
            style={{
              backgroundImage:
                'linear-gradient(to right, rgba(255,255,255,0.22) 1px, transparent 1px), linear-gradient(to bottom, rgba(255,255,255,0.22) 1px, transparent 1px)',
              backgroundSize: '28px 28px',
            }}
          />
          <svg viewBox="0 0 120 120" className="w-20 h-20 text-white" aria-hidden="true">
            <path d="M60 12 V108 M12 60 H108" stroke="currentColor" strokeWidth="10" />
            <circle cx="60" cy="60" r="14" fill="#3b82f6" />
          </svg>
        </div>
      );

    case 'lowtide-tickets':
      return (
        <div className="relative w-full h-full bg-[#dde5f0] flex items-center justify-center gap-3 overflow-hidden px-6">
          {[0, 1].map((idx) => (
            <div
              key={idx}
              className="w-28 h-20 rounded-lg border border-dashed border-slate-400 bg-white shadow-sm p-3 flex flex-col justify-between"
              style={{ transform: idx === 0 ? 'rotate(-6deg)' : 'rotate(5deg)' }}
            >
              <div className="flex justify-between items-center">
                <span className="text-[10px] font-mono-tabular font-semibold text-slate-900">
                  0{idx + 1}
                </span>
                <span className="w-2 h-2 rounded-full bg-blue-600" />
              </div>
              <div className="h-2 w-16 rounded bg-slate-200" />
            </div>
          ))}
        </div>
      );

    case 'kerf-square':
      return (
        <div className="relative w-full h-full bg-[#15171c] flex items-center justify-center overflow-hidden">
          <div className="w-24 h-24 rounded-md bg-white/95 relative overflow-hidden">
            <div className="absolute right-0 top-1/2 -translate-y-1/2 w-14 h-4 bg-[#15171c]" />
            <div className="absolute bottom-0 left-1/3 w-4 h-12 bg-[#15171c]" />
          </div>
        </div>
      );
  }
}

export function DesignSection({
  designs,
  onSelectDesign,
  onViewAll,
}: DesignSectionProps) {
  const row1 = designs.filter((d) => d.row === 1);
  const row2 = designs.filter((d) => d.row === 2);

  return (
    <section id="design" className="py-12 scroll-mt-20">
      <div className="px-5 sm:px-10 flex items-baseline justify-between gap-4 mb-6">
        <h2
          className="font-display text-[22px] sm:text-[24px] font-semibold tracking-tight"
          style={{ color: 'var(--text-primary)' }}
        >
          Design
        </h2>
        <button
          type="button"
          onClick={onViewAll}
          className="inline-flex items-center gap-1 text-[13.5px] font-medium cursor-pointer transition-colors hover:text-[var(--text-primary)] whitespace-nowrap"
          style={{ color: 'var(--text-secondary)' }}
        >
          <span>View all</span>
          <ArrowRight className="w-3.5 h-3.5" />
        </button>
      </div>

      {/* Dual-row horizontal infinite marquee */}
      <div className="space-y-6 overflow-hidden">
        {/* Row 1 */}
        <div className="marquee-wrap relative w-full overflow-hidden px-5 sm:px-0">
          <div className="marquee-track animate-marquee-left flex w-max gap-5">
            {[...row1, ...row1].map((item, idx) => (
              <article key={`${item.id}-r1-${idx}`} className="w-[300px] sm:w-[340px] shrink-0">
                <button
                  type="button"
                  aria-label={`Inspect ${item.title}`}
                  onClick={() => onSelectDesign(item)}
                  className="group block w-full text-left cursor-pointer"
                >
                  <div
                    className="w-full aspect-[16/10] rounded-xl overflow-hidden border transition-transform duration-300 group-hover:-translate-y-0.5"
                    style={{ borderColor: 'var(--border-hairline)' }}
                  >
                    <DesignArtwork variant={item.variant} />
                  </div>
                  <p
                    className="mt-2.5 text-[13px] font-medium truncate"
                    style={{ color: 'var(--text-secondary)' }}
                  >
                    {item.title}
                  </p>
                </button>
              </article>
            ))}
          </div>
        </div>

        {/* Row 2 */}
        <div className="marquee-wrap relative w-full overflow-hidden px-5 sm:px-0">
          <div className="marquee-track animate-marquee-right flex w-max gap-5">
            {[...row2, ...row2].map((item, idx) => (
              <article key={`${item.id}-r2-${idx}`} className="w-[300px] sm:w-[340px] shrink-0">
                <button
                  type="button"
                  aria-label={`Inspect ${item.title}`}
                  onClick={() => onSelectDesign(item)}
                  className="group block w-full text-left cursor-pointer"
                >
                  <div
                    className="w-full aspect-[16/10] rounded-xl overflow-hidden border transition-transform duration-300 group-hover:-translate-y-0.5"
                    style={{ borderColor: 'var(--border-hairline)' }}
                  >
                    <DesignArtwork variant={item.variant} />
                  </div>
                  <p
                    className="mt-2.5 text-[13px] font-medium truncate"
                    style={{ color: 'var(--text-secondary)' }}
                  >
                    {item.title}
                  </p>
                </button>
              </article>
            ))}
          </div>
        </div>
      </div>
    </section>
  );
}
