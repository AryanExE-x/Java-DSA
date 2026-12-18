import { useState } from 'react';
import { Check, Copy } from 'lucide-react';
import type { EducationItem, ExperienceItem } from '../../types/portfolio';
import { copyTextToClipboard } from '../../utils/portfolioLogic';
import { BrandMark } from '../layout/BrandMark';

interface ExperienceEducationProps {
  experience: ExperienceItem[];
  education: EducationItem[];
  closingHeadline: string;
  email: string;
  onNotify: (msg: string) => void;
}

export function ExperienceEducation({
  experience,
  education,
  closingHeadline,
  email,
  onNotify,
}: ExperienceEducationProps) {
  const [copied, setCopied] = useState(false);

  const handleCopyEmail = async () => {
    const ok = await copyTextToClipboard(email);
    if (ok) {
      setCopied(true);
      onNotify(`Copied ${email}`);
      window.setTimeout(() => setCopied(false), 1800);
    }
  };

  return (
    <div className="px-5 sm:px-10">
      {/* Experience */}
      <section id="experience" className="py-12 scroll-mt-20">
        <h2
          className="font-display text-[22px] sm:text-[24px] font-semibold tracking-tight mb-6"
          style={{ color: 'var(--text-primary)' }}
        >
          Experience
        </h2>

        <div className="divide-y border-y" style={{ borderColor: 'var(--border-hairline)' }}>
          {experience.map((item, idx) => (
            <div
              key={item.id}
              className="py-5 flex flex-col sm:flex-row sm:items-center justify-between gap-4"
            >
              <div className="flex items-start gap-4">
                <div
                  className="w-11 h-11 rounded-xl border flex items-center justify-center shrink-0"
                  style={{
                    backgroundColor: idx === 0 ? 'var(--text-primary)' : 'var(--bg-subtle)',
                    borderColor: 'var(--border-hairline)',
                    color: idx === 0 ? 'var(--bg-canvas)' : 'var(--text-primary)',
                  }}
                >
                  {idx === 0 ? (
                    <BrandMark className="w-5 h-5" />
                  ) : (
                    <span className="font-display text-[13px] font-bold">
                      {item.company.slice(0, 2).toUpperCase()}
                    </span>
                  )}
                </div>
                <div>
                  <h3
                    className="font-display text-[16px] font-semibold tracking-tight"
                    style={{ color: 'var(--text-primary)' }}
                  >
                    {item.company}
                  </h3>
                  <p className="text-[13.5px] mt-0.5" style={{ color: 'var(--text-secondary)' }}>
                    {item.role} <span aria-hidden="true">·</span> {item.location}
                  </p>
                </div>
              </div>

              <p
                className="text-[13px] font-mono-tabular sm:text-right shrink-0 pl-15 sm:pl-0"
                style={{ color: 'var(--text-muted)' }}
              >
                {item.period}
              </p>
            </div>
          ))}
        </div>
      </section>

      {/* Education */}
      <section id="education" className="py-12 scroll-mt-20">
        <h2
          className="font-display text-[22px] sm:text-[24px] font-semibold tracking-tight mb-6"
          style={{ color: 'var(--text-primary)' }}
        >
          Education
        </h2>

        <div className="divide-y border-y" style={{ borderColor: 'var(--border-hairline)' }}>
          {education.map((item) => (
            <div
              key={item.id}
              className="py-5 flex flex-col sm:flex-row sm:items-center justify-between gap-4"
            >
              <div className="flex items-start gap-4">
                <div
                  className="w-11 h-11 rounded-xl border flex items-center justify-center shrink-0 font-display text-[11px] font-bold tracking-tight bg-gradient-to-br from-[#581c2c] to-[#2e0e18] text-white"
                  style={{ borderColor: 'var(--border-hairline)' }}
                >
                  {item.shortMark}
                </div>
                <div>
                  <h3
                    className="font-display text-[16px] font-semibold tracking-tight"
                    style={{ color: 'var(--text-primary)' }}
                  >
                    {item.institution}
                  </h3>
                  <p className="text-[13.5px] mt-0.5" style={{ color: 'var(--text-secondary)' }}>
                    {item.degree} <span aria-hidden="true">·</span> {item.location}
                  </p>
                </div>
              </div>

              <p
                className="text-[13px] font-mono-tabular sm:text-right shrink-0 pl-15 sm:pl-0"
                style={{ color: 'var(--text-muted)' }}
              >
                {item.period}
              </p>
            </div>
          ))}
        </div>
      </section>

      {/* Closing CTA */}
      <section className="py-12">
        <h2
          className="font-display text-[20px] sm:text-[24px] font-medium tracking-tight leading-snug max-w-[34ch]"
          style={{ color: 'var(--text-primary)' }}
        >
          {closingHeadline}
        </h2>
        <div className="mt-3 flex flex-wrap items-center gap-3">
          <a
            href={`mailto:${email}`}
            className="text-[15px] font-medium underline underline-offset-4 decoration-blue-500/50 hover:decoration-blue-500 transition-colors"
            style={{ color: 'var(--text-secondary)' }}
          >
            {email}
          </a>
          <button
            type="button"
            onClick={handleCopyEmail}
            aria-label="Copy email address"
            className="inline-flex items-center gap-1 text-[12.5px] cursor-pointer transition-colors hover:text-[var(--text-primary)]"
            style={{ color: copied ? '#10b981' : 'var(--text-muted)' }}
          >
            {copied ? <Check className="w-3.5 h-3.5" /> : <Copy className="w-3.5 h-3.5" />}
            <span>{copied ? 'Copied' : 'Copy'}</span>
          </button>
        </div>
      </section>
    </div>
  );
}
