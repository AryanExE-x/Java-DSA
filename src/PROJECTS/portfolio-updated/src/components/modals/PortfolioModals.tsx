import { useEffect, useState } from 'react';
import { createPortal } from 'react-dom';
import {
  ArrowLeft,
  ArrowRight,
  ArrowUpRight,
  Check,
  Copy,
  Layers,
  Printer,
  X,
} from 'lucide-react';
import type {
  PortfolioConfig,
  ProjectItem,
} from '../../types/portfolio';
import { copyTextToClipboard } from '../../utils/portfolioLogic';

function ModalShell({
  title,
  subtitle,
  maxWidth = 'max-w-[820px]',
  printable = false,
  onClose,
  children,
}: {
  title: string;
  subtitle?: string;
  maxWidth?: string;
  /** Marks the dialog so print CSS outputs only this dialog, on a single page. */
  printable?: boolean;

  onClose: () => void;
  children: React.ReactNode;
}) {
  useEffect(() => {
    const onKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape') onClose();
    };
    document.addEventListener('keydown', onKey);
    const prevOverflow = document.body.style.overflow;
    document.body.style.overflow = 'hidden';
    return () => {
      document.removeEventListener('keydown', onKey);
      document.body.style.overflow = prevOverflow;
    };
  }, [onClose]);

  return (
    <div
      className={`fixed inset-0 z-[110] flex items-center justify-center p-4 sm:p-6 bg-black/72 backdrop-blur-sm ${printable ? 'print-modal-root' : ''}`}
      onMouseDown={(e) => {
        if (e.target === e.currentTarget) onClose();
      }}
    >
      <div
        role="dialog"
        aria-modal="true"
        aria-label={title}
        className={`relative z-10 animate-dialog-in w-full ${maxWidth} max-h-[90vh] rounded-2xl border flex flex-col overflow-hidden ${printable ? 'print-modal-dialog' : ''}`}
        style={{
          backgroundColor: 'var(--bg-canvas)',
          borderColor: 'var(--border-strong)',
          boxShadow: 'var(--shadow-elevated)',
        }}
      >
        <div
          className={`px-6 py-4 border-b flex items-center justify-between gap-4 shrink-0 ${printable ? 'print-modal-header' : ''}`}
          style={{ borderColor: 'var(--border-hairline)' }}
        >
          <div className="min-w-0">
            <h2
              className="font-display text-[18px] sm:text-[20px] font-semibold tracking-tight truncate"
              style={{ color: 'var(--text-primary)' }}
            >
              {title}
            </h2>
            {subtitle && (
              <p className="text-[12.5px] truncate mt-0.5" style={{ color: 'var(--text-muted)' }}>
                {subtitle}
              </p>
            )}
          </div>
          <button
            type="button"
            onClick={onClose}
            aria-label={`Close ${title}`}
            className="no-print w-9 h-9 rounded-lg border flex items-center justify-center cursor-pointer shrink-0 hover:border-[var(--border-strong)]"
            style={{
              backgroundColor: 'var(--bg-surface)',
              borderColor: 'var(--border-hairline)',
              color: 'var(--text-primary)',
            }}
          >
            <X className="w-4 h-4" />
          </button>
        </div>

        <div
          data-lenis-prevent
          className={`overflow-y-auto p-6 sm:p-8 ${printable ? 'print-modal-body' : ''}`}
        >
          {children}
        </div>
      </div>
    </div>
  );
}

export function CaseStudyModal({
  project,
  allProjects,
  onClose,
  onSelectProject,
}: {
  project: ProjectItem | null;
  allProjects: ProjectItem[];
  onClose: () => void;
  onSelectProject: (p: ProjectItem) => void;
}) {
  const [imgFailed, setImgFailed] = useState(false);

  useEffect(() => {
    setImgFailed(false);
  }, [project?.id]);

  if (!project) return null;

  const currentIdx = allProjects.findIndex((p) => p.id === project.id);
  const prevProject = allProjects[(currentIdx - 1 + allProjects.length) % allProjects.length];
  const nextProject = allProjects[(currentIdx + 1) % allProjects.length];

  return (
    <ModalShell
      title={project.title}
      subtitle={`${project.category} · ${project.year} · ${project.timeline}`}
      onClose={onClose}
    >
      <div className="space-y-8">
        <div
          className="w-full aspect-[16/9] rounded-xl overflow-hidden border"
          style={{ borderColor: 'var(--border-hairline)', backgroundColor: 'var(--bg-subtle)' }}
        >
          {project.imageUrl && !imgFailed ? (
            <img
              src={project.imageUrl}
              alt={project.imageAlt}
              referrerPolicy="no-referrer"
              onError={() => setImgFailed(true)}
              className="w-full h-full object-cover"
            />
          ) : (
            <div
              className="w-full h-full flex flex-col items-center justify-center gap-2"
              style={{
                background: `radial-gradient(circle at 30% 20%, ${project.accentColor}26, transparent 60%), var(--bg-subtle)`,
              }}
            >
              <Layers className="w-7 h-7" style={{ color: project.accentColor }} />
              <span className="font-display text-2xl font-semibold" style={{ color: 'var(--text-primary)' }}>
                {project.title}
              </span>
            </div>
          )}
        </div>

        <div className="flex flex-wrap items-center justify-between gap-4 pb-6 border-b" style={{ borderColor: 'var(--border-hairline)' }}>
          <div className="space-y-1">
            <p className="text-[16px] font-medium" style={{ color: 'var(--text-primary)' }}>
              {project.tagline}
            </p>
            <p className="text-[13px]" style={{ color: 'var(--text-muted)' }}>
              Role: {project.role} <span aria-hidden="true">·</span> {project.stack.join(' / ')}
            </p>
          </div>
          <a
            href={project.liveUrl}
            target="_blank"
            rel="noopener noreferrer"
            className="inline-flex items-center gap-1.5 h-10 px-5 rounded-full text-[13.5px] font-medium whitespace-nowrap"
            style={{ backgroundColor: 'var(--text-primary)', color: 'var(--bg-canvas)' }}
          >
            <span>Visit live site</span>
            <ArrowUpRight className="w-4 h-4" />
          </a>
        </div>

        {/* Metrics row */}
        <div className="grid grid-cols-1 sm:grid-cols-3 gap-6">
          {project.metrics.map((metric) => (
            <div
              key={metric.label}
              className="pb-4 border-b"
              style={{ borderColor: 'var(--border-hairline)' }}
            >
              <p className="text-[12.5px]" style={{ color: 'var(--text-muted)' }}>
                {metric.label}
              </p>
              <p
                className="mt-1 font-display text-[22px] font-semibold font-mono-tabular tracking-tight"
                style={{ color: 'var(--text-primary)' }}
              >
                {metric.value}
              </p>
            </div>
          ))}
        </div>

        <div className="space-y-6 text-[15px] leading-[1.7]" style={{ color: 'var(--text-secondary)' }}>
          <div>
            <h3 className="font-display text-[15px] font-semibold mb-2" style={{ color: 'var(--text-primary)' }}>
              Overview
            </h3>
            <p>{project.summary}</p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
            <div>
              <h3 className="font-display text-[15px] font-semibold mb-2" style={{ color: 'var(--text-primary)' }}>
                Challenge
              </h3>
              <p>{project.challenge}</p>
            </div>
            <div>
              <h3 className="font-display text-[15px] font-semibold mb-2" style={{ color: 'var(--text-primary)' }}>
                Approach
              </h3>
              <p>{project.solution}</p>
            </div>
          </div>

          <div>
            <h3 className="font-display text-[15px] font-semibold mb-2.5" style={{ color: 'var(--text-primary)' }}>
              Key Highlights
            </h3>
            <ul className="space-y-2">
              {project.highlights.map((item) => (
                <li key={item} className="flex items-start gap-2.5">
                  <span className="mt-2 w-1.5 h-1.5 rounded-full bg-blue-500 shrink-0" aria-hidden="true" />
                  <span>{item}</span>
                </li>
              ))}
            </ul>
          </div>
        </div>

        {/* Next / Previous navigation */}
        <div
          className="pt-6 border-t flex items-center justify-between gap-4"
          style={{ borderColor: 'var(--border-hairline)' }}
        >
          <button
            type="button"
            onClick={() => onSelectProject(prevProject)}
            className="inline-flex items-center gap-2 text-[13.5px] font-medium cursor-pointer hover:text-blue-500"
            style={{ color: 'var(--text-secondary)' }}
          >
            <ArrowLeft className="w-4 h-4" />
            <span>{prevProject.title}</span>
          </button>

          <button
            type="button"
            onClick={() => onSelectProject(nextProject)}
            className="inline-flex items-center gap-2 text-[13.5px] font-medium cursor-pointer hover:text-blue-500"
            style={{ color: 'var(--text-secondary)' }}
          >
            <span>{nextProject.title}</span>
            <ArrowRight className="w-4 h-4" />
          </button>
        </div>
      </div>
    </ModalShell>
  );
}

export function ProjectsArchiveModal({
  open,
  projects,
  onClose,
  onSelectProject,
}: {
  open: boolean;
  projects: ProjectItem[];
  onClose: () => void;
  onSelectProject: (p: ProjectItem) => void;
}) {
  const [filter, setFilter] = useState<string>('All');
  if (!open) return null;

  const categories = ['All', ...Array.from(new Set(projects.map((p) => p.category)))];
  const filtered = filter === 'All' ? projects : projects.filter((p) => p.category === filter);

  return (
    <ModalShell
      title="All Projects"
      subtitle={`${projects.length} selected builds & experiments`}
      maxWidth="max-w-[920px]"
      onClose={onClose}
    >
      <div className="flex flex-wrap items-center gap-1.5 mb-6">
        {categories.map((cat) => {
          const active = cat === filter;
          return (
            <button
              key={cat}
              type="button"
              onClick={() => setFilter(cat)}
              className="h-8 px-3.5 rounded-lg text-[13px] font-medium cursor-pointer transition-colors whitespace-nowrap"
              style={{
                backgroundColor: active ? 'var(--text-primary)' : 'var(--bg-subtle)',
                color: active ? 'var(--bg-canvas)' : 'var(--text-secondary)',
              }}
            >
              {cat}
            </button>
          );
        })}
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        {filtered.map((project) => (
          <article key={project.id} className="group flex flex-col">
            <button
              type="button"
              onClick={() => {
                onClose();
                onSelectProject(project);
              }}
              className="w-full aspect-[16/10] rounded-xl overflow-hidden border text-left cursor-pointer"
              style={{ borderColor: 'var(--border-hairline)', backgroundColor: 'var(--bg-subtle)' }}
            >
              {project.imageUrl ? (
                <img
                  src={project.imageUrl}
                  alt={project.imageAlt}
                  referrerPolicy="no-referrer"
                  className="w-full h-full object-cover transition-transform duration-300 group-hover:scale-[1.03]"
                />
              ) : (
                <div
                  className="w-full h-full flex flex-col items-center justify-center gap-2"
                  style={{
                    background: `radial-gradient(circle at 30% 20%, ${project.accentColor}26, transparent 60%), var(--bg-subtle)`,
                  }}
                >
                  <Layers className="w-6 h-6" style={{ color: project.accentColor }} />
                  <span className="font-display text-lg font-semibold" style={{ color: 'var(--text-primary)' }}>
                    {project.title}
                  </span>
                </div>
              )}
            </button>
            <div className="mt-3 flex items-baseline justify-between gap-2">
              <h3 className="font-display text-[16px] font-semibold" style={{ color: 'var(--text-primary)' }}>
                {project.title}
              </h3>
              <span className="text-[12px] font-mono-tabular" style={{ color: 'var(--text-muted)' }}>
                {project.category} · {project.year}
              </span>
            </div>
            <p className="mt-1 text-[13.5px]" style={{ color: 'var(--text-secondary)' }}>
              {project.tagline}
            </p>
          </article>
        ))}
      </div>
    </ModalShell>
  );
}

export function ResumeModal({
  open,
  config,
  onClose,
}: {
  open: boolean;
  config: PortfolioConfig;
  onClose: () => void;
}) {
  if (!open) return null;

  return createPortal(
    <ModalShell
      printable
      title={`${config.fullName} — Resume`}
      subtitle={`${config.role} · ${config.location}`}
      maxWidth="max-w-[740px]"
      onClose={onClose}
    >
      <div className="resume-print space-y-8">
        <div className="resume-contact flex flex-wrap items-center justify-between gap-4 pb-6 border-b" style={{ borderColor: 'var(--border-hairline)' }}>
          <div>
            <p className="text-[14px]" style={{ color: 'var(--text-secondary)' }}>
              {config.email} <span aria-hidden="true">·</span> {config.location}
            </p>
          </div>
          <button
            type="button"
            onClick={() => window.print()}
            className="no-print inline-flex items-center gap-2 h-9 px-4 rounded-full text-[13px] font-medium cursor-pointer"
            style={{ backgroundColor: 'var(--text-primary)', color: 'var(--bg-canvas)' }}
          >
            <Printer className="w-3.5 h-3.5" />
            <span>Print / Save PDF</span>
          </button>
        </div>

        <div>
          <h3 className="font-display text-[14px] font-semibold mb-2" style={{ color: 'var(--text-primary)' }}>
            Summary
          </h3>
          <p className="text-[14.5px] leading-relaxed" style={{ color: 'var(--text-secondary)' }}>
            {config.resumeSummary}
          </p>
        </div>

        <div>
          <h3 className="font-display text-[14px] font-semibold mb-3" style={{ color: 'var(--text-primary)' }}>
            Experience
          </h3>
          <div className="space-y-4">
            {config.experience.map((exp) => (
              <div key={exp.id} className="pb-4 border-b last:border-b-0" style={{ borderColor: 'var(--border-hairline)' }}>
                <div className="flex flex-wrap justify-between gap-2">
                  <h4 className="font-semibold text-[14.5px]" style={{ color: 'var(--text-primary)' }}>
                    {exp.role} · {exp.company}
                  </h4>
                  <span className="text-[12.5px] font-mono-tabular" style={{ color: 'var(--text-muted)' }}>
                    {exp.period}
                  </span>
                </div>
                <p className="mt-1 text-[13.5px] leading-relaxed" style={{ color: 'var(--text-secondary)' }}>
                  {exp.description}
                </p>
              </div>
            ))}
          </div>
        </div>

        <div>
          <h3 className="font-display text-[14px] font-semibold mb-3" style={{ color: 'var(--text-primary)' }}>
            Selected Projects
          </h3>
          <div className="space-y-2.5">
            {config.projects.map((p) => (
              <div key={p.id} className="flex flex-wrap items-baseline justify-between gap-2 text-[13.5px]">
                <span style={{ color: 'var(--text-primary)' }}>
                  <strong>{p.title}</strong> — {p.tagline}
                </span>
                <span className="font-mono-tabular text-[12px]" style={{ color: 'var(--text-muted)' }}>
                  {p.year}
                </span>
              </div>
            ))}
          </div>
        </div>

        <div>
          <h3 className="font-display text-[14px] font-semibold mb-2.5" style={{ color: 'var(--text-primary)' }}>
            Education
          </h3>
          {config.education.map((edu) => (
            <div key={edu.id} className="flex flex-wrap justify-between gap-2 text-[14px]">
              <div>
                <p className="font-semibold" style={{ color: 'var(--text-primary)' }}>
                  {edu.institution}
                </p>
                <p style={{ color: 'var(--text-secondary)' }}>{edu.degree}</p>
              </div>
              <span className="text-[12.5px] font-mono-tabular" style={{ color: 'var(--text-muted)' }}>
                {edu.period}
              </span>
            </div>
          ))}
        </div>

        <div>
          <h3 className="font-display text-[14px] font-semibold mb-2" style={{ color: 'var(--text-primary)' }}>
            Capabilities
          </h3>
          <p className="text-[13.5px] leading-relaxed" style={{ color: 'var(--text-secondary)' }}>
            {config.resumeSkills.join(' · ')}
          </p>
        </div>
      </div>
    </ModalShell>,
    document.body
  );
}
