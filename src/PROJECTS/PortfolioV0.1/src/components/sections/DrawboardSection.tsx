import { useState } from 'react';
import { Pause, Play } from 'lucide-react';
import type { DrawboardEntry } from '../../types/portfolio';

interface DrawboardSectionProps {
  entries: DrawboardEntry[];
  onOpenDraw: () => void;
  onOpenGallery: () => void;
}

export function DrawingPreview({ entry }: { entry: DrawboardEntry }) {
  if (entry.dataUrl) {
    return (
      <img
        src={entry.dataUrl}
        alt={`Sketch by ${entry.author}`}
        referrerPolicy="no-referrer"
        className="w-full h-full object-contain bg-[#f7f4ee]"
      />
    );
  }

  return (
    <svg
      viewBox="0 0 260 140"
      className="w-full h-full bg-[#f7f4ee]"
      aria-label={`Sketch by ${entry.author}`}
    >
      {entry.strokes?.map((stroke, idx) => {
        if (stroke.points.length === 1) {
          const pt = stroke.points[0];
          return (
            <circle
              key={idx}
              cx={pt.x}
              cy={pt.y}
              r={stroke.width / 2}
              fill={stroke.color}
            />
          );
        }
        const d = stroke.points
          .map((pt, i) => `${i === 0 ? 'M' : 'L'} ${pt.x} ${pt.y}`)
          .join(' ');
        return (
          <path
            key={idx}
            d={d}
            fill="none"
            stroke={stroke.color}
            strokeWidth={stroke.width}
            strokeLinecap="round"
            strokeLinejoin="round"
          />
        );
      })}
    </svg>
  );
}

export function DrawboardSection({
  entries,
  onOpenDraw,
  onOpenGallery,
}: DrawboardSectionProps) {
  const [paused, setPaused] = useState(false);

  return (
    <section
      id="drawboard"
      className="py-12 border-t scroll-mt-20"
      style={{ borderColor: 'var(--border-hairline)' }}
    >
      <div className="px-5 sm:px-10 flex items-baseline justify-between gap-4 mb-6">
        <h2
          className="text-[14px] font-medium"
          style={{ color: 'var(--text-secondary)' }}
        >
          Drawboard
        </h2>

        <div className="flex items-center gap-4 text-[13.5px]">
          <button
            type="button"
            onClick={onOpenDraw}
            className="font-semibold cursor-pointer transition-opacity hover:opacity-75 whitespace-nowrap"
            style={{ color: 'var(--text-primary)' }}
          >
            Draw one
          </button>
          <button
            type="button"
            onClick={onOpenGallery}
            className="cursor-pointer transition-colors hover:text-[var(--text-primary)] whitespace-nowrap"
            style={{ color: 'var(--text-muted)' }}
          >
            View gallery
          </button>
        </div>
      </div>

      <div
        className={`marquee-wrap relative w-full overflow-hidden ${
          paused ? 'marquee-paused' : ''
        }`}
      >
        <div className="marquee-track animate-marquee-slow flex w-max gap-4 px-5 sm:px-10">
          {[...entries, ...entries].map((entry, idx) => (
            <button
              key={`${entry.id}-${idx}`}
              type="button"
              onClick={onOpenGallery}
              className="w-[186px] shrink-0 text-left cursor-pointer group"
            >
              <div
                className="w-full h-[106px] rounded-xl overflow-hidden border transition-transform duration-200 group-hover:-translate-y-0.5"
                style={{ borderColor: 'var(--border-hairline)' }}
              >
                <DrawingPreview entry={entry} />
              </div>
              <p
                className="mt-2 text-[12px] truncate"
                style={{ color: 'var(--text-muted)' }}
              >
                {entry.author}
              </p>
            </button>
          ))}
        </div>
      </div>

      <div className="px-5 sm:px-10 mt-5">
        <button
          type="button"
          onClick={() => setPaused((p) => !p)}
          className="inline-flex items-center gap-1.5 text-[12.5px] cursor-pointer transition-colors hover:text-[var(--text-primary)]"
          style={{ color: 'var(--text-muted)' }}
        >
          {paused ? <Play className="w-3 h-3" /> : <Pause className="w-3 h-3" />}
          <span>{paused ? 'Resume gallery' : 'Pause gallery'}</span>
        </button>
      </div>
    </section>
  );
}
