import { useEffect, useState } from 'react';
import { Check, Download, RotateCcw, Upload, X } from 'lucide-react';
import type { PortfolioConfig } from '../../types/portfolio';
import { copyTextToClipboard, mergePortfolioConfig } from '../../utils/portfolioLogic';

interface EditorDrawerProps {
  open: boolean;
  config: PortfolioConfig;
  defaultConfig: PortfolioConfig;
  onSave: (next: PortfolioConfig) => void;
  onClose: () => void;
  onNotify: (msg: string) => void;
}

type EditorTab = 'profile' | 'projects' | 'experience';

export function EditorDrawer({
  open,
  config,
  defaultConfig,
  onSave,
  onClose,
  onNotify,
}: EditorDrawerProps) {
  const [draft, setDraft] = useState<PortfolioConfig>(config);
  const [tab, setTab] = useState<EditorTab>('profile');
  const [aboutText, setAboutText] = useState(config.aboutLines.join('\n'));
  const [copiedJson, setCopiedJson] = useState(false);

  useEffect(() => {
    if (open) {
      setDraft(config);
      setAboutText(config.aboutLines.join('\n'));
    }
  }, [open, config]);

  useEffect(() => {
    if (!open) return;
    const onKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape') onClose();
    };
    document.addEventListener('keydown', onKey);
    return () => document.removeEventListener('keydown', onKey);
  }, [open, onClose]);

  if (!open) return null;

  const handleSave = () => {
    const cleanedLines = aboutText
      .split('\n')
      .map((l) => l.trim())
      .filter(Boolean);
    const updated: PortfolioConfig = {
      ...draft,
      aboutLines: cleanedLines.length > 0 ? cleanedLines : draft.aboutLines,
    };
    onSave(updated);
    onNotify('Portfolio changes saved locally.');
    onClose();
  };

  const handleExportJson = async () => {
    const json = JSON.stringify(draft, null, 2);
    const blob = new Blob([json], { type: 'application/json' });
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'portfolio-config.json';
    a.click();
    URL.revokeObjectURL(url);
    await copyTextToClipboard(json);
    setCopiedJson(true);
    onNotify('Exported portfolio-config.json and copied to clipboard.');
    window.setTimeout(() => setCopiedJson(false), 1800);
  };

  const handleImportJson = (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0];
    if (!file) return;
    const reader = new FileReader();
    reader.onload = () => {
      try {
        const parsed = JSON.parse(String(reader.result));
        const merged = mergePortfolioConfig(defaultConfig, parsed);
        setDraft(merged);
        setAboutText(merged.aboutLines.join('\n'));
        onNotify('Imported config — click Save changes to apply.');
      } catch {
        onNotify('Invalid JSON file. Please check the format.');
      }
    };
    reader.readAsText(file);
  };

  const handleReset = () => {
    setDraft(defaultConfig);
    setAboutText(defaultConfig.aboutLines.join('\n'));
    onSave(defaultConfig);
    onNotify('Restored default portfolio content.');
  };

  return (
    <div
      className="fixed inset-0 z-[105] flex justify-end bg-black/65 backdrop-blur-sm"
      onMouseDown={(e) => {
        if (e.target === e.currentTarget) onClose();
      }}
    >
      <div
        role="dialog"
        aria-modal="true"
        aria-label="Edit Portfolio"
        className="w-full max-w-[460px] h-full border-l flex flex-col"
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
            <h2 className="font-display text-[18px] font-semibold" style={{ color: 'var(--text-primary)' }}>
              Edit Portfolio
            </h2>
            <p className="text-[12.5px]" style={{ color: 'var(--text-muted)' }}>
              Updates apply immediately & persist in your browser.
            </p>
          </div>
          <button
            type="button"
            onClick={onClose}
            aria-label="Close editor"
            className="w-8 h-8 rounded-lg border flex items-center justify-center cursor-pointer"
            style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-secondary)' }}
          >
            <X className="w-4 h-4" />
          </button>
        </div>

        {/* Tabs */}
        <div
          className="px-6 pt-3 pb-0 border-b flex items-center gap-5 shrink-0"
          style={{ borderColor: 'var(--border-hairline)' }}
        >
          {(['profile', 'projects', 'experience'] as const).map((t) => {
            const active = tab === t;
            return (
              <button
                key={t}
                type="button"
                onClick={() => setTab(t)}
                className={`pb-3 text-[13.5px] font-medium capitalize border-b-2 transition-colors cursor-pointer ${
                  active ? 'border-blue-500' : 'border-transparent'
                }`}
                style={{ color: active ? 'var(--text-primary)' : 'var(--text-muted)' }}
              >
                {t}
              </button>
            );
          })}
        </div>

        <div className="flex-1 overflow-y-auto px-6 py-5 space-y-4">
          {tab === 'profile' && (
            <>
              <Field label="Brand wordmark" id="ed-wordmark">
                <input
                  id="ed-wordmark"
                  type="text"
                  value={draft.brandWordmark}
                  onChange={(e) => setDraft({ ...draft, brandWordmark: e.target.value })}
                  className={INPUT_CLS}
                  style={INPUT_STYLE}
                />
              </Field>

              <div className="grid grid-cols-1 sm:grid-cols-2 gap-3">
                <Field label="Full name" id="ed-name">
                  <input
                    id="ed-name"
                    type="text"
                    value={draft.fullName}
                    onChange={(e) => setDraft({ ...draft, fullName: e.target.value })}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                </Field>
                <Field label="Pronouns" id="ed-pronouns">
                  <input
                    id="ed-pronouns"
                    type="text"
                    value={draft.pronouns}
                    onChange={(e) => setDraft({ ...draft, pronouns: e.target.value })}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                </Field>
              </div>

              <Field label="Role / Title" id="ed-role">
                <input
                  id="ed-role"
                  type="text"
                  value={draft.role}
                  onChange={(e) => setDraft({ ...draft, role: e.target.value })}
                  className={INPUT_CLS}
                  style={INPUT_STYLE}
                />
              </Field>

              <div className="grid grid-cols-1 sm:grid-cols-2 gap-3">
                <Field label="Location" id="ed-location">
                  <input
                    id="ed-location"
                    type="text"
                    value={draft.location}
                    onChange={(e) => setDraft({ ...draft, location: e.target.value })}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                </Field>
                <Field label="Availability" id="ed-availability">
                  <input
                    id="ed-availability"
                    type="text"
                    value={draft.availability}
                    onChange={(e) => setDraft({ ...draft, availability: e.target.value })}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                </Field>
              </div>

              <div className="grid grid-cols-1 sm:grid-cols-2 gap-3">
                <Field label="Contact email" id="ed-email">
                  <input
                    id="ed-email"
                    type="email"
                    value={draft.email}
                    onChange={(e) => setDraft({ ...draft, email: e.target.value })}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                </Field>
                <Field label="Birth date (age counter)" id="ed-birth">
                  <input
                    id="ed-birth"
                    type="date"
                    value={draft.birthDateIso.slice(0, 10)}
                    onChange={(e) =>
                      setDraft({
                        ...draft,
                        birthDateIso: `${e.target.value}T00:00:00.000Z`,
                      })
                    }
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                </Field>
              </div>

              <Field label="About lines (one paragraph per line)" id="ed-about">
                <textarea
                  id="ed-about"
                  rows={5}
                  value={aboutText}
                  onChange={(e) => setAboutText(e.target.value)}
                  className="w-full px-3 py-2 rounded-lg border text-[13.5px] bg-transparent outline-none focus:border-blue-500 resize-y"
                  style={INPUT_STYLE}
                />
              </Field>

              <Field label="Closing headline" id="ed-closing">
                <input
                  id="ed-closing"
                  type="text"
                  value={draft.closingHeadline}
                  onChange={(e) => setDraft({ ...draft, closingHeadline: e.target.value })}
                  className={INPUT_CLS}
                  style={INPUT_STYLE}
                />
              </Field>
            </>
          )}

          {tab === 'projects' && (
            <div className="space-y-5">
              {draft.projects.map((project, idx) => (
                <div
                  key={project.id}
                  className="p-4 rounded-xl border space-y-3"
                  style={{ borderColor: 'var(--border-hairline)', backgroundColor: 'var(--bg-surface)' }}
                >
                  <div className="flex items-center justify-between gap-2">
                    <span className="text-[12px] font-mono-tabular" style={{ color: 'var(--text-muted)' }}>
                      Project 0{idx + 1}
                    </span>
                    <label className="inline-flex items-center gap-1.5 text-[12px] cursor-pointer" style={{ color: 'var(--text-secondary)' }}>
                      <input
                        type="checkbox"
                        checked={project.featured}
                        onChange={(e) => {
                          const nextProjects = [...draft.projects];
                          nextProjects[idx] = { ...project, featured: e.target.checked };
                          setDraft({ ...draft, projects: nextProjects });
                        }}
                      />
                      <span>Featured</span>
                    </label>
                  </div>
                  <input
                    type="text"
                    value={project.title}
                    aria-label={`Project ${idx + 1} title`}
                    onChange={(e) => {
                      const nextProjects = [...draft.projects];
                      nextProjects[idx] = { ...project, title: e.target.value };
                      setDraft({ ...draft, projects: nextProjects });
                    }}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                  <input
                    type="text"
                    value={project.tagline}
                    aria-label={`Project ${idx + 1} tagline`}
                    onChange={(e) => {
                      const nextProjects = [...draft.projects];
                      nextProjects[idx] = { ...project, tagline: e.target.value };
                      setDraft({ ...draft, projects: nextProjects });
                    }}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                  <input
                    type="url"
                    value={project.liveUrl}
                    aria-label={`Project ${idx + 1} URL`}
                    onChange={(e) => {
                      const nextProjects = [...draft.projects];
                      nextProjects[idx] = { ...project, liveUrl: e.target.value };
                      setDraft({ ...draft, projects: nextProjects });
                    }}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                </div>
              ))}
            </div>
          )}

          {tab === 'experience' && (
            <div className="space-y-5">
              <h3 className="text-[13px] font-semibold" style={{ color: 'var(--text-primary)' }}>
                Experience
              </h3>
              {draft.experience.map((exp, idx) => (
                <div
                  key={exp.id}
                  className="p-4 rounded-xl border space-y-2.5"
                  style={{ borderColor: 'var(--border-hairline)', backgroundColor: 'var(--bg-surface)' }}
                >
                  <input
                    type="text"
                    value={exp.company}
                    aria-label={`Experience ${idx + 1} company`}
                    onChange={(e) => {
                      const next = [...draft.experience];
                      next[idx] = { ...exp, company: e.target.value };
                      setDraft({ ...draft, experience: next });
                    }}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                  <input
                    type="text"
                    value={exp.role}
                    aria-label={`Experience ${idx + 1} role`}
                    onChange={(e) => {
                      const next = [...draft.experience];
                      next[idx] = { ...exp, role: e.target.value };
                      setDraft({ ...draft, experience: next });
                    }}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                  <div className="grid grid-cols-2 gap-2">
                    <input
                      type="text"
                      value={exp.location}
                      aria-label={`Experience ${idx + 1} location`}
                      onChange={(e) => {
                        const next = [...draft.experience];
                        next[idx] = { ...exp, location: e.target.value };
                        setDraft({ ...draft, experience: next });
                      }}
                      className={INPUT_CLS}
                      style={INPUT_STYLE}
                    />
                    <input
                      type="text"
                      value={exp.period}
                      aria-label={`Experience ${idx + 1} period`}
                      onChange={(e) => {
                        const next = [...draft.experience];
                        next[idx] = { ...exp, period: e.target.value };
                        setDraft({ ...draft, experience: next });
                      }}
                      className={INPUT_CLS}
                      style={INPUT_STYLE}
                    />
                  </div>
                </div>
              ))}

              <h3 className="text-[13px] font-semibold pt-2" style={{ color: 'var(--text-primary)' }}>
                Education
              </h3>
              {draft.education.map((edu, idx) => (
                <div
                  key={edu.id}
                  className="p-4 rounded-xl border space-y-2.5"
                  style={{ borderColor: 'var(--border-hairline)', backgroundColor: 'var(--bg-surface)' }}
                >
                  <input
                    type="text"
                    value={edu.institution}
                    aria-label={`Education ${idx + 1} institution`}
                    onChange={(e) => {
                      const next = [...draft.education];
                      next[idx] = { ...edu, institution: e.target.value };
                      setDraft({ ...draft, education: next });
                    }}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                  <input
                    type="text"
                    value={edu.degree}
                    aria-label={`Education ${idx + 1} degree`}
                    onChange={(e) => {
                      const next = [...draft.education];
                      next[idx] = { ...edu, degree: e.target.value };
                      setDraft({ ...draft, education: next });
                    }}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                  <input
                    type="text"
                    value={edu.period}
                    aria-label={`Education ${idx + 1} period`}
                    onChange={(e) => {
                      const next = [...draft.education];
                      next[idx] = { ...edu, period: e.target.value };
                      setDraft({ ...draft, education: next });
                    }}
                    className={INPUT_CLS}
                    style={INPUT_STYLE}
                  />
                </div>
              ))}
            </div>
          )}
        </div>

        {/* Footer actions */}
        <div
          className="px-6 py-4 border-t space-y-3 shrink-0"
          style={{ borderColor: 'var(--border-hairline)', backgroundColor: 'var(--bg-surface)' }}
        >
          <div className="flex items-center justify-between gap-2 text-[12.5px]">
            <div className="flex items-center gap-2">
              <button
                type="button"
                onClick={handleExportJson}
                className="inline-flex items-center gap-1.5 h-8 px-2.5 rounded-lg border cursor-pointer hover:border-[var(--border-strong)]"
                style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-secondary)' }}
              >
                {copiedJson ? <Check className="w-3.5 h-3.5 text-emerald-500" /> : <Download className="w-3.5 h-3.5" />}
                <span>Export JSON</span>
              </button>
              <label
                className="inline-flex items-center gap-1.5 h-8 px-2.5 rounded-lg border cursor-pointer hover:border-[var(--border-strong)]"
                style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-secondary)' }}
              >
                <Upload className="w-3.5 h-3.5" />
                <span>Import</span>
                <input type="file" accept="application/json" onChange={handleImportJson} className="hidden" />
              </label>
            </div>

            <button
              type="button"
              onClick={handleReset}
              className="inline-flex items-center gap-1 h-8 px-2 cursor-pointer hover:text-rose-500"
              style={{ color: 'var(--text-muted)' }}
            >
              <RotateCcw className="w-3 h-3" />
              <span>Reset</span>
            </button>
          </div>

          <div className="flex items-center justify-end gap-2">
            <button
              type="button"
              onClick={onClose}
              className="h-10 px-4 rounded-lg border text-[13.5px] font-medium cursor-pointer"
              style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-secondary)' }}
            >
              Cancel
            </button>
            <button
              type="button"
              onClick={handleSave}
              className="h-10 px-5 rounded-full text-[13.5px] font-medium cursor-pointer bg-blue-600 hover:bg-blue-500 text-white transition-colors"
            >
              Save changes
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}

const INPUT_CLS =
  'w-full h-9 px-3 rounded-lg border text-[13.5px] bg-transparent outline-none focus:border-blue-500';
const INPUT_STYLE: React.CSSProperties = {
  borderColor: 'var(--border-hairline)',
  color: 'var(--text-primary)',
};

function Field({
  label,
  id,
  children,
}: {
  label: string;
  id: string;
  children: React.ReactNode;
}) {
  return (
    <div>
      <label
        htmlFor={id}
        className="block text-[12px] font-medium mb-1"
        style={{ color: 'var(--text-secondary)' }}
      >
        {label}
      </label>
      {children}
    </div>
  );
}
