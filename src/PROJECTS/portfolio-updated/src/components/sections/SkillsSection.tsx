import type { SkillGroup } from '../../types/portfolio';

interface SkillsSectionProps {
  groups: SkillGroup[];
}

export function SkillsSection({ groups }: SkillsSectionProps) {
  const total = groups.reduce((sum, g) => sum + g.items.length, 0);

  return (
    <section id="skills" className="px-5 sm:px-10 py-12 scroll-mt-20">
      <div className="flex items-end justify-between gap-4 mb-6">
        <h2
          className="font-display text-[22px] sm:text-[24px] font-semibold tracking-tight"
          style={{ color: 'var(--text-primary)' }}
        >
          Skills
        </h2>
        <span className="text-[12.5px] font-mono-tabular" style={{ color: 'var(--text-muted)' }}>
          {total} technologies
        </span>
      </div>

      <div className="grid gap-4 sm:grid-cols-2">
        {groups.map((group) => (
          <div
            key={group.id}
            className="skill-card rounded-2xl border p-5"
            style={{
              backgroundColor: 'var(--bg-surface)',
              borderColor: 'var(--border-hairline)',
            }}
          >
            <h3
              className="font-display text-[14px] font-semibold mb-3.5"
              style={{ color: 'var(--text-primary)' }}
            >
              {group.title}
            </h3>
            <div className="flex flex-wrap gap-2">
              {group.items.map((item) => (
                <span
                  key={item}
                  className="skill-chip inline-flex items-center h-7 px-3 rounded-full border text-[12.5px] font-medium"
                  style={{
                    backgroundColor: 'var(--bg-subtle)',
                    borderColor: 'var(--border-hairline)',
                    color: 'var(--text-secondary)',
                  }}
                >
                  {item}
                </span>
              ))}
            </div>
          </div>
        ))}
      </div>
    </section>
  );
}
