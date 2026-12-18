import { useEffect, useRef, useState } from 'react';
import { Eraser, Trash2, Undo2, X } from 'lucide-react';
import type { DrawboardEntry, DrawingStroke } from '../../types/portfolio';
import { sanitizeAuthorName } from '../../utils/portfolioLogic';
import { DrawingPreview } from '../sections/DrawboardSection';

const BRUSH_COLORS = ['#111827', '#2563eb', '#dc2626', '#059669', '#d97706'];

export function DrawCanvasModal({
  open,
  onClose,
  onSubmitDrawing,
}: {
  open: boolean;
  onClose: () => void;
  onSubmitDrawing: (entry: DrawboardEntry) => void;
}) {
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const [strokes, setStrokes] = useState<DrawingStroke[]>([]);
  const [currentStroke, setCurrentStroke] = useState<DrawingStroke | null>(null);
  const [color, setColor] = useState(BRUSH_COLORS[0]);
  const [width, setWidth] = useState(3);
  const [author, setAuthor] = useState('');
  const [error, setError] = useState('');

  useEffect(() => {
    if (!open) return;
    setStrokes([]);
    setCurrentStroke(null);
    setAuthor('');
    setError('');
    const onKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape') onClose();
    };
    document.addEventListener('keydown', onKey);
    return () => document.removeEventListener('keydown', onKey);
  }, [open, onClose]);

  useEffect(() => {
    const canvas = canvasRef.current;
    if (!canvas) return;
    const ctx = canvas.getContext('2d');
    if (!ctx) return;

    ctx.fillStyle = '#f7f4ee';
    ctx.fillRect(0, 0, canvas.width, canvas.height);

    const all = currentStroke ? [...strokes, currentStroke] : strokes;
    for (const s of all) {
      if (s.points.length === 0) continue;
      ctx.strokeStyle = s.color;
      ctx.fillStyle = s.color;
      ctx.lineWidth = s.width;
      ctx.lineCap = 'round';
      ctx.lineJoin = 'round';

      if (s.points.length === 1) {
        ctx.beginPath();
        ctx.arc(s.points[0].x, s.points[0].y, s.width / 2, 0, Math.PI * 2);
        ctx.fill();
      } else {
        ctx.beginPath();
        s.points.forEach((pt, idx) => {
          if (idx === 0) ctx.moveTo(pt.x, pt.y);
          else ctx.lineTo(pt.x, pt.y);
        });
        ctx.stroke();
      }
    }
  }, [strokes, currentStroke, open]);

  if (!open) return null;

  const getPoint = (e: React.PointerEvent<HTMLCanvasElement>) => {
    const rect = e.currentTarget.getBoundingClientRect();
    const scaleX = e.currentTarget.width / rect.width;
    const scaleY = e.currentTarget.height / rect.height;
    return {
      x: (e.clientX - rect.left) * scaleX,
      y: (e.clientY - rect.top) * scaleY,
    };
  };

  const handlePointerDown = (e: React.PointerEvent<HTMLCanvasElement>) => {
    e.currentTarget.setPointerCapture?.(e.pointerId);
    setError('');
    setCurrentStroke({ points: [getPoint(e)], color, width });
  };

  const handlePointerMove = (e: React.PointerEvent<HTMLCanvasElement>) => {
    if (!currentStroke) return;
    const pt = getPoint(e);
    setCurrentStroke((prev) =>
      prev ? { ...prev, points: [...prev.points, pt] } : null
    );
  };

  const handlePointerUp = () => {
    if (!currentStroke) return;
    setStrokes((prev) => [...prev, currentStroke]);
    setCurrentStroke(null);
  };

  const handlePost = () => {
    if (strokes.length === 0) {
      setError('Draw at least one stroke before posting.');
      return;
    }
    const canvas = canvasRef.current;
    const dataUrl = canvas?.toDataURL('image/png');
    onSubmitDrawing({
      id: `draw-${Date.now()}`,
      author: sanitizeAuthorName(author),
      createdAt: new Date().toISOString().slice(0, 10),
      dataUrl,
      strokes,
      isCustom: true,
    });
    onClose();
  };

  return (
    <div
      className="fixed inset-0 z-[100] flex items-center justify-center p-4 bg-black/72 backdrop-blur-md"
      onMouseDown={(e) => {
        if (e.target === e.currentTarget) onClose();
      }}
    >
      <div
        role="dialog"
        aria-modal="true"
        aria-label="Draw on Drawboard"
        className="animate-dialog-in w-full max-w-[580px] rounded-2xl border p-6"
        style={{
          backgroundColor: 'var(--bg-elevated)',
          borderColor: 'var(--border-strong)',
          boxShadow: 'var(--shadow-elevated)',
        }}
      >
        <div className="flex items-center justify-between gap-4 mb-4">
          <div>
            <h2 className="font-display text-[19px] font-semibold" style={{ color: 'var(--text-primary)' }}>
              Drawboard
            </h2>
            <p className="text-[13px]" style={{ color: 'var(--text-muted)' }}>
              Leave a quick signature or sketch on the guestbook wall.
            </p>
          </div>
          <button
            type="button"
            onClick={onClose}
            aria-label="Close drawing studio"
            className="w-8 h-8 rounded-lg border flex items-center justify-center cursor-pointer"
            style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-secondary)' }}
          >
            <X className="w-4 h-4" />
          </button>
        </div>

        <canvas
          ref={canvasRef}
          width={520}
          height={280}
          data-testid="drawboard-canvas"
          onPointerDown={handlePointerDown}
          onPointerMove={handlePointerMove}
          onPointerUp={handlePointerUp}
          onPointerLeave={handlePointerUp}
          className="w-full aspect-[520/280] rounded-xl border touch-none cursor-crosshair bg-[#f7f4ee]"
          style={{ borderColor: 'var(--border-strong)' }}
        />

        {error && <p className="mt-2 text-[12.5px] text-rose-500">{error}</p>}

        {/* Brush controls */}
        <div className="mt-4 flex flex-wrap items-center justify-between gap-3">
          <div className="flex items-center gap-2">
            {BRUSH_COLORS.map((swatch) => (
              <button
                key={swatch}
                type="button"
                aria-label={`Select brush color ${swatch}`}
                onClick={() => setColor(swatch)}
                className={`w-6 h-6 rounded-full cursor-pointer transition-transform ${
                  color === swatch ? 'scale-115 ring-2 ring-blue-500 ring-offset-2 ring-offset-[var(--bg-elevated)]' : ''
                }`}
                style={{ backgroundColor: swatch }}
              />
            ))}
            <input
              type="range"
              min={2}
              max={10}
              value={width}
              onChange={(e) => setWidth(Number(e.target.value))}
              aria-label="Brush stroke width"
              className="w-20 ml-2 accent-blue-600 cursor-pointer"
            />
          </div>

          <div className="flex items-center gap-2">
            <button
              type="button"
              onClick={() => setStrokes((prev) => prev.slice(0, -1))}
              disabled={strokes.length === 0}
              className="inline-flex items-center gap-1 h-8 px-2.5 rounded-lg border text-[12.5px] cursor-pointer disabled:opacity-40"
              style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-secondary)' }}
            >
              <Undo2 className="w-3.5 h-3.5" />
              <span>Undo</span>
            </button>
            <button
              type="button"
              onClick={() => setStrokes([])}
              disabled={strokes.length === 0}
              className="inline-flex items-center gap-1 h-8 px-2.5 rounded-lg border text-[12.5px] cursor-pointer disabled:opacity-40"
              style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-secondary)' }}
            >
              <Eraser className="w-3.5 h-3.5" />
              <span>Clear</span>
            </button>
          </div>
        </div>

        <div className="mt-5 pt-4 border-t flex flex-col sm:flex-row sm:items-center gap-3" style={{ borderColor: 'var(--border-hairline)' }}>
          <input
            type="text"
            value={author}
            onChange={(e) => setAuthor(e.target.value)}
            placeholder="Your name (optional)"
            aria-label="Your name"
            className="flex-1 h-10 px-3.5 rounded-lg border text-[13.5px] bg-transparent outline-none focus:border-blue-500"
            style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-primary)' }}
          />
          <button
            type="button"
            onClick={handlePost}
            className="h-10 px-5 rounded-full text-[13.5px] font-medium cursor-pointer whitespace-nowrap"
            style={{ backgroundColor: 'var(--text-primary)', color: 'var(--bg-canvas)' }}
          >
            Post to gallery
          </button>
        </div>
      </div>
    </div>
  );
}

export function DrawGalleryModal({
  open,
  entries,
  onClose,
  onOpenDraw,
  onDeleteEntry,
}: {
  open: boolean;
  entries: DrawboardEntry[];
  onClose: () => void;
  onOpenDraw: () => void;
  onDeleteEntry: (id: string) => void;
}) {
  useEffect(() => {
    if (!open) return;
    const onKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape') onClose();
    };
    document.addEventListener('keydown', onKey);
    return () => document.removeEventListener('keydown', onKey);
  }, [open, onClose]);

  if (!open) return null;

  return (
    <div
      className="fixed inset-0 z-[100] flex items-center justify-center p-4 bg-black/72 backdrop-blur-md"
      onMouseDown={(e) => {
        if (e.target === e.currentTarget) onClose();
      }}
    >
      <div
        role="dialog"
        aria-modal="true"
        aria-label="Drawboard Gallery"
        className="animate-dialog-in w-full max-w-[820px] max-h-[88vh] rounded-2xl border flex flex-col overflow-hidden"
        style={{
          backgroundColor: 'var(--bg-canvas)',
          borderColor: 'var(--border-strong)',
          boxShadow: 'var(--shadow-elevated)',
        }}
      >
        <div
          className="px-6 py-4 border-b flex items-center justify-between gap-4 shrink-0"
          style={{ borderColor: 'var(--border-hairline)' }}
        >
          <div>
            <h2 className="font-display text-[19px] font-semibold" style={{ color: 'var(--text-primary)' }}>
              Drawboard Gallery
            </h2>
            <p className="text-[12.5px]" style={{ color: 'var(--text-muted)' }}>
              {entries.length} sketches on the wall
            </p>
          </div>
          <div className="flex items-center gap-2">
            <button
              type="button"
              onClick={() => {
                onClose();
                onOpenDraw();
              }}
              className="h-9 px-4 rounded-full text-[13px] font-medium cursor-pointer"
              style={{ backgroundColor: 'var(--text-primary)', color: 'var(--bg-canvas)' }}
            >
              Draw one
            </button>
            <button
              type="button"
              onClick={onClose}
              aria-label="Close gallery"
              className="w-9 h-9 rounded-lg border flex items-center justify-center cursor-pointer"
              style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-secondary)' }}
            >
              <X className="w-4 h-4" />
            </button>
          </div>
        </div>

        <div className="overflow-y-auto p-6 grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-5">
          {entries.map((entry) => (
            <div key={entry.id} className="flex flex-col">
              <div
                className="w-full aspect-[260/140] rounded-xl overflow-hidden border"
                style={{ borderColor: 'var(--border-hairline)' }}
              >
                <DrawingPreview entry={entry} />
              </div>
              <div className="mt-2 flex items-center justify-between gap-2">
                <p className="text-[13px] font-medium truncate" style={{ color: 'var(--text-primary)' }}>
                  {entry.author}
                </p>
                <div className="flex items-center gap-2 shrink-0">
                  <span className="text-[11.5px] font-mono-tabular" style={{ color: 'var(--text-muted)' }}>
                    {entry.createdAt}
                  </span>
                  {entry.isCustom && (
                    <button
                      type="button"
                      onClick={() => onDeleteEntry(entry.id)}
                      aria-label={`Delete sketch by ${entry.author}`}
                      className="p-1 text-rose-500 hover:bg-rose-500/10 rounded cursor-pointer"
                    >
                      <Trash2 className="w-3.5 h-3.5" />
                    </button>
                  )}
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}
