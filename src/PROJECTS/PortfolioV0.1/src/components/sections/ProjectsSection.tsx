import { useState } from 'react';
import { ArrowRight, ArrowUpRight, Layers } from 'lucide-react';
import type { ProjectItem } from '../../types/portfolio';

interface ProjectsSectionProps {
  projects: ProjectItem[];
  onSelectProject: (project: ProjectItem) => void;
  onViewAll: () => void;
}

function ProjectCardMedia({ project }: { project: ProjectItem }) {
  const [failed, setFailed] = useState(false);

  if (!project.imageUrl || failed) {
    return (
      <div
        className="w-full h-full flex flex-col items-center justify-center gap-2 p-6 text-center"
        style={{
          background: `radial-gradient(circle at 30% 20%, ${project.accentColor}26, transparent 60%), var(--bg-subtle)`,
        }}
      >
        <Layers className="w-6 h-6" style={{ color: project.accentColor }} />
        <span className="font-display text-lg font-semibold" style={{ color: 'var(--text-primary)' }}>
          {project.title}
        </span>
      </div>
    );
  }

  return (
    <img
      src={project.imageUrl}
      alt={project.imageAlt}
      referrerPolicy="no-referrer"
      onError={() => setFailed(true)}
      className="w-full h-full object-cover transition-transform duration-500 ease-[cubic-bezier(0.16,1,0.3,1)] group-hover:scale-[1.035]"
    />
  );
}

export function ProjectsSection({
  projects,
  onSelectProject,
  onViewAll,
}: ProjectsSectionProps) {
  const featured = projects.filter((p) => p.featured).slice(0, 4);
  const displayProjects = featured.length > 0 ? featured : projects.slice(0, 4);

  return (
    <section id="projects" className="px-5 sm:px-10 py-12 scroll-mt-20">
      <div className="flex items-baseline justify-between gap-4 mb-6">
        <h2
          className="font-display text-[22px] sm:text-[24px] font-semibold tracking-tight"
          style={{ color: 'var(--text-primary)' }}
        >
          Projects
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

      <div className="grid grid-cols-1 md:grid-cols-2 gap-x-6 gap-y-9">
        {displayProjects.map((project) => (
          <article key={project.id} className="group flex flex-col">
            <button
              type="button"
              onClick={() => onSelectProject(project)}
              aria-label={`Read the ${project.title} case study`}
              className="relative w-full aspect-[16/10] rounded-xl overflow-hidden border text-left cursor-pointer transition-all duration-300"
              style={{
                borderColor: 'var(--border-hairline)',
                backgroundColor: 'var(--bg-subtle)',
                boxShadow: 'var(--shadow-card)',
              }}
            >
              <ProjectCardMedia project={project} />
              <div
                aria-hidden="true"
                className="pointer-events-none absolute inset-0 bg-gradient-to-t from-black/30 via-transparent to-transparent opacity-0 group-hover:opacity-100 transition-opacity duration-300"
              />
            </button>

            <div className="mt-3.5 flex items-baseline justify-between gap-3">
              <h3 className="font-display text-[17px] font-semibold tracking-tight">
                <a
                  href={project.liveUrl}
                  target="_blank"
                  rel="noopener noreferrer"
                  className="inline-flex items-center gap-1 transition-colors hover:text-blue-500"
                  style={{ color: 'var(--text-primary)' }}
                >
                  <span>{project.title}</span>
                  <ArrowUpRight className="w-3.5 h-3.5 opacity-60" />
                </a>
              </h3>

              <button
                type="button"
                onClick={() => onSelectProject(project)}
                className="inline-flex items-center gap-1 text-[13px] font-medium cursor-pointer transition-colors hover:text-[var(--text-primary)] whitespace-nowrap shrink-0"
                style={{ color: 'var(--text-muted)' }}
              >
                <span>Case study</span>
                <ArrowRight className="w-3.5 h-3.5 transition-transform duration-150 group-hover:translate-x-0.5" />
              </button>
            </div>

            <p className="mt-1 text-[13.5px] leading-relaxed" style={{ color: 'var(--text-secondary)' }}>
              {project.tagline}
            </p>
          </article>
        ))}
      </div>
    </section>
  );
}
