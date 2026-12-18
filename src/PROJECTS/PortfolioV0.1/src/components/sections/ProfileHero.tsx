import { useEffect, useRef, useState } from 'react';
import {
  ArrowUpRight,
  Check,
  Copy,
  FileText,
  Github,
  Linkedin,
  Mail,
  MapPin,
  SlidersHorizontal,
  X,
} from 'lucide-react';
import type { InquiryFormData, PortfolioConfig, SocialLink } from '../../types/portfolio';
import {
  computeDecimalAge,
  copyTextToClipboard,
  formatDecimalAge,
  validateInquiryForm,
} from '../../utils/portfolioLogic';

interface ProfileHeroProps {
  config: PortfolioConfig;
  hirePopoverOpen: boolean;
  onToggleHirePopover: (open: boolean) => void;
  onOpenResume: () => void;
  onOpenEditor: () => void;
  onNotify: (message: string) => void;
}

function XIcon({ className = 'w-4 h-4' }: { className?: string }) {
  return (
    <svg viewBox="0 0 24 24" fill="currentColor" aria-hidden="true" className={className}>
      <path d="M18.244 2.25h3.308l-7.227 8.26 8.502 11.24H16.17l-5.214-6.817L4.99 21.75H1.68l7.73-8.835L1.254 2.25H8.08l4.713 6.231zm-1.161 17.52h1.833L7.084 4.126H5.117z" />
    </svg>
  );
}

function SocialGlyph({ id }: { id: SocialLink['id'] }) {
  switch (id) {
    case 'mail':
      return <Mail className="w-[17px] h-[17px]" />;
    case 'linkedin':
      return <Linkedin className="w-[17px] h-[17px]" />;
    case 'x':
      return <XIcon className="w-[16px] h-[16px]" />;
    case 'github':
      return <Github className="w-[17px] h-[17px]" />;
  }
}

export function ProfileHero({
  config,
  hirePopoverOpen,
  onToggleHirePopover,
  onOpenResume,
  onOpenEditor,
  onNotify,
}: ProfileHeroProps) {
  const [decimalAge, setDecimalAge] = useState(() =>
    formatDecimalAge(computeDecimalAge(config.birthDateIso), 9)
  );
  const [copiedEmail, setCopiedEmail] = useState(false);
  const [showInquiryForm, setShowInquiryForm] = useState(false);
  const [submitted, setSubmitted] = useState(false);
  const [avatarFailed, setAvatarFailed] = useState(false);
  const [formData, setFormData] = useState<InquiryFormData>({
    name: '',
    email: '',
    projectType: 'Design Engineering Role',
    message: '',
  });
  const [formErrors, setFormErrors] = useState<Partial<Record<keyof InquiryFormData, string>>>({});
  const popoverRef = useRef<HTMLDivElement | null>(null);

  useEffect(() => {
    const tick = () => {
      setDecimalAge(formatDecimalAge(computeDecimalAge(config.birthDateIso), 9));
    };
    tick();
    const id = window.setInterval(tick, 90);
    return () => window.clearInterval(id);
  }, [config.birthDateIso]);

  useEffect(() => {
    setAvatarFailed(false);
  }, [config.avatarUrl]);

  useEffect(() => {
    if (!hirePopoverOpen) return;
    const onKeyDown = (e: KeyboardEvent) => {
      if (e.key === 'Escape') {
        onToggleHirePopover(false);
        setShowInquiryForm(false);
      }
    };
    const onPointerDown = (e: MouseEvent) => {
      if (popoverRef.current && !popoverRef.current.contains(e.target as Node)) {
        onToggleHirePopover(false);
      }
    };
    document.addEventListener('keydown', onKeyDown);
    document.addEventListener('mousedown', onPointerDown);
    return () => {
      document.removeEventListener('keydown', onKeyDown);
      document.removeEventListener('mousedown', onPointerDown);
    };
  }, [hirePopoverOpen, onToggleHirePopover]);

  const handleCopyEmail = async () => {
    const ok = await copyTextToClipboard(config.email);
    if (ok) {
      setCopiedEmail(true);
      onNotify(`Copied ${config.email}`);
      window.setTimeout(() => setCopiedEmail(false), 1800);
    }
  };

  const handleInquirySubmit = (e: React.FormEvent) => {
    e.preventDefault();
    const result = validateInquiryForm(formData);
    setFormErrors(result.errors);
    if (!result.valid) return;

    setSubmitted(true);
    onNotify('Call request saved — ready to follow up.');
  };

  return (
    <div className="px-5 sm:px-10 pt-2 pb-10">
      {/* Profile row */}
      <section aria-label="Profile" className="flex flex-col sm:flex-row sm:items-start justify-between gap-6">
        <div className="flex items-start gap-5">
          <div
            className="w-24 h-24 sm:w-[104px] sm:h-[104px] rounded-2xl overflow-hidden border shrink-0 shadow-sm"
            style={{
              borderColor: 'var(--border-strong)',
              backgroundColor: 'var(--bg-subtle)',
            }}
          >
            {avatarFailed ? (
              <div className="w-full h-full flex items-center justify-center font-display text-2xl font-semibold bg-gradient-to-br from-slate-800 via-slate-900 to-blue-950 text-white">
                {config.fullName
                  .split(' ')
                  .map((p) => p[0])
                  .join('')
                  .slice(0, 2)}
              </div>
            ) : (
              <img
                src={config.avatarUrl}
                alt={config.fullName}
                referrerPolicy="no-referrer"
                onError={() => setAvatarFailed(true)}
                className="w-full h-full object-cover object-top"
              />
            )}
          </div>

          <div className="min-w-0 pt-1">
            <div className="flex flex-wrap items-baseline gap-2.5">
              <h1
                className="font-display text-[26px] sm:text-[30px] font-semibold tracking-tight leading-tight text-luxury-gradient"
              >
                {config.fullName}
              </h1>
              {config.pronouns && (
                <span className="text-[13px]" style={{ color: 'var(--text-muted)' }}>
                  {config.pronouns}
                </span>
              )}
            </div>
            <p className="mt-1 text-[15px] font-medium" style={{ color: 'var(--text-secondary)' }}>
              {config.role}
            </p>
            <p
              className="mt-1 inline-flex items-center gap-1.5 text-[13.5px]"
              style={{ color: 'var(--text-muted)' }}
            >
              <MapPin className="w-3.5 h-3.5 shrink-0" />
              <span>{config.location}</span>
            </p>
          </div>
        </div>

        {/* Right availability + live ticking age */}
        <div className="flex sm:flex-col items-center sm:items-end justify-between sm:justify-start gap-2 sm:gap-5 pt-1 shrink-0">
          <div className="inline-flex items-center gap-2 text-[13px] font-medium" style={{ color: 'var(--text-primary)' }}>
            <span className="w-1.5 h-1.5 rounded-full bg-emerald-500" aria-hidden="true" />
            <span>{config.availability}</span>
          </div>
          <p
            className="text-[12.5px] font-mono-tabular tracking-tight"
            style={{ color: 'var(--text-muted)' }}
            aria-label="Current exact age"
          >
            {decimalAge}
          </p>
        </div>
      </section>

      {/* About prose */}
      <section id="about" className="mt-10 scroll-mt-24">
        <h2 className="sr-only">About</h2>
        <div
          className="space-y-1.5 text-[15px] sm:text-[15.5px] leading-[1.68] max-w-[76ch]"
          style={{ color: 'var(--text-secondary)' }}
        >
          {config.aboutLines.map((line, index) => (
            <p
              key={`${index}-${line.slice(0, 12)}`}
              className={index === 0 ? 'font-medium' : ''}
              style={index === 0 ? { color: 'var(--text-primary)' } : undefined}
            >
              {line}
            </p>
          ))}
        </div>
      </section>

      {/* Contact action row */}
      <section id="contact" className="mt-8 scroll-mt-24">
        <h2 className="sr-only">Contact</h2>
        <div className="relative flex flex-wrap items-center gap-3 sm:gap-4" ref={popoverRef}>
          <button
            type="button"
            onClick={() => {
              onToggleHirePopover(!hirePopoverOpen);
              setSubmitted(false);
            }}
            aria-expanded={hirePopoverOpen}
            className="inline-flex items-center gap-1.5 h-10 px-5 rounded-full border text-[13.5px] font-medium transition-transform duration-150 active:scale-[0.98] cursor-pointer whitespace-nowrap shrink-0 hover:border-[var(--border-strong)]"
            style={{
              backgroundColor: 'var(--text-primary)',
              color: 'var(--bg-canvas)',
              borderColor: 'transparent',
            }}
          >
            <span>Hire me</span>
            <ArrowUpRight className="w-3.5 h-3.5" />
          </button>

          {/* Popover anchored downward so it stays completely visible below the sticky header */}
          {hirePopoverOpen && (
            <div
              role="dialog"
              aria-label="Hire me options"
              className="animate-popover-in absolute left-0 top-[calc(100%+12px)] z-[60] w-[min(360px,calc(100vw-2.5rem))] rounded-2xl border p-5"
              style={{
                backgroundColor: 'var(--bg-elevated)',
                borderColor: 'var(--border-strong)',
                boxShadow: 'var(--shadow-elevated)',
              }}
            >
              <div className="flex items-start justify-between gap-3">
                <div>
                  <h3
                    className="font-display text-[17px] font-semibold tracking-tight"
                    style={{ color: 'var(--text-primary)' }}
                  >
                    {config.hireModalTitle}
                  </h3>
                  <p className="mt-1.5 text-[13.5px] leading-relaxed" style={{ color: 'var(--text-secondary)' }}>
                    {config.hireModalBody}
                  </p>
                </div>
                <button
                  type="button"
                  onClick={() => {
                    onToggleHirePopover(false);
                    setShowInquiryForm(false);
                  }}
                  aria-label="Close Hire me dialog"
                  className="p-1 rounded-md hover:bg-black/5 dark:hover:bg-white/10 cursor-pointer shrink-0"
                  style={{ color: 'var(--text-muted)' }}
                >
                  <X className="w-4 h-4" />
                </button>
              </div>

              {!showInquiryForm ? (
                <>
                  <div className="mt-4 flex items-center gap-3">
                    <button
                      type="button"
                      onClick={() => setShowInquiryForm(true)}
                      className="inline-flex items-center gap-1.5 h-9 px-4 rounded-full text-[13px] font-medium cursor-pointer transition-opacity hover:opacity-90 whitespace-nowrap"
                      style={{
                        backgroundColor: 'var(--text-primary)',
                        color: 'var(--bg-canvas)',
                      }}
                    >
                      <span>Request a call</span>
                      <ArrowUpRight className="w-3.5 h-3.5" />
                    </button>
                    <button
                      type="button"
                      onClick={() => onToggleHirePopover(false)}
                      className="h-9 px-3 text-[13px] font-medium cursor-pointer hover:opacity-80 whitespace-nowrap"
                      style={{ color: 'var(--text-secondary)' }}
                    >
                      Not now
                    </button>
                  </div>

                  <div
                    className="mt-4 pt-3.5 border-t flex items-center justify-between gap-2"
                    style={{ borderColor: 'var(--border-hairline)' }}
                  >
                    <button
                      type="button"
                      onClick={handleCopyEmail}
                      className="inline-flex items-center gap-2 text-[13px] font-medium cursor-pointer hover:opacity-80 truncate"
                      style={{ color: 'var(--text-secondary)' }}
                    >
                      <span className="truncate">{config.email}</span>
                      {copiedEmail ? (
                        <Check className="w-3.5 h-3.5 text-emerald-500 shrink-0" />
                      ) : (
                        <Copy className="w-3.5 h-3.5 shrink-0" />
                      )}
                    </button>
                  </div>
                </>
              ) : submitted ? (
                <div className="mt-4 pt-3.5 border-t space-y-3" style={{ borderColor: 'var(--border-hairline)' }}>
                  <p className="text-[13.5px] font-medium text-emerald-500">
                    Request logged for {formData.name}.
                  </p>
                  <p className="text-[13px]" style={{ color: 'var(--text-secondary)' }}>
                    Reach out anytime at {config.email} or close this card to keep exploring.
                  </p>
                  <button
                    type="button"
                    onClick={() => {
                      setSubmitted(false);
                      setShowInquiryForm(false);
                      onToggleHirePopover(false);
                      setFormData({
                        name: '',
                        email: '',
                        projectType: 'Design Engineering Role',
                        message: '',
                      });
                    }}
                    className="h-9 px-4 rounded-lg border text-[13px] font-medium cursor-pointer"
                    style={{
                      borderColor: 'var(--border-strong)',
                      color: 'var(--text-primary)',
                    }}
                  >
                    Done
                  </button>
                </div>
              ) : (
                <form onSubmit={handleInquirySubmit} className="mt-4 pt-3.5 border-t space-y-3" style={{ borderColor: 'var(--border-hairline)' }} noValidate>
                  <div>
                    <label htmlFor="hire-name" className="block text-[12px] font-medium mb-1" style={{ color: 'var(--text-secondary)' }}>
                      Your name
                    </label>
                    <input
                      id="hire-name"
                      type="text"
                      value={formData.name}
                      onChange={(e) => setFormData((prev) => ({ ...prev, name: e.target.value }))}
                      placeholder="Maya Patel"
                      className="w-full h-9 px-3 rounded-lg border text-[13px] bg-transparent outline-none focus:border-blue-500"
                      style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-primary)' }}
                    />
                    {formErrors.name && (
                      <p className="mt-1 text-[12px] text-rose-500">{formErrors.name}</p>
                    )}
                  </div>

                  <div>
                    <label htmlFor="hire-email" className="block text-[12px] font-medium mb-1" style={{ color: 'var(--text-secondary)' }}>
                      Email
                    </label>
                    <input
                      id="hire-email"
                      type="email"
                      value={formData.email}
                      onChange={(e) => setFormData((prev) => ({ ...prev, email: e.target.value }))}
                      placeholder="maya@company.com"
                      className="w-full h-9 px-3 rounded-lg border text-[13px] bg-transparent outline-none focus:border-blue-500"
                      style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-primary)' }}
                    />
                    {formErrors.email && (
                      <p className="mt-1 text-[12px] text-rose-500">{formErrors.email}</p>
                    )}
                  </div>

                  <div>
                    <label htmlFor="hire-type" className="block text-[12px] font-medium mb-1" style={{ color: 'var(--text-secondary)' }}>
                      Focus
                    </label>
                    <select
                      id="hire-type"
                      value={formData.projectType}
                      onChange={(e) => setFormData((prev) => ({ ...prev, projectType: e.target.value }))}
                      className="w-full h-9 px-3 rounded-lg border text-[13px] outline-none focus:border-blue-500"
                      style={{
                        backgroundColor: 'var(--bg-surface)',
                        borderColor: 'var(--border-hairline)',
                        color: 'var(--text-primary)',
                      }}
                    >
                      <option value="Design Engineering Role">Design Engineering Role</option>
                      <option value="Flagship Launch Website">Flagship Launch Website</option>
                      <option value="Brand Experience Sprint">Brand Experience Sprint</option>
                      <option value="Design System Advisory">Design System Advisory</option>
                    </select>
                  </div>

                  <div>
                    <label htmlFor="hire-message" className="block text-[12px] font-medium mb-1" style={{ color: 'var(--text-secondary)' }}>
                      Project brief
                    </label>
                    <textarea
                      id="hire-message"
                      rows={3}
                      value={formData.message}
                      onChange={(e) => setFormData((prev) => ({ ...prev, message: e.target.value }))}
                      placeholder="Timeline, team, and what you want to ship."
                      className="w-full px-3 py-2 rounded-lg border text-[13px] bg-transparent outline-none focus:border-blue-500 resize-none"
                      style={{ borderColor: 'var(--border-hairline)', color: 'var(--text-primary)' }}
                    />
                    {formErrors.message && (
                      <p className="mt-1 text-[12px] text-rose-500">{formErrors.message}</p>
                    )}
                  </div>

                  <div className="flex items-center gap-2 pt-1">
                    <button
                      type="submit"
                      className="h-9 px-4 rounded-full text-[13px] font-medium cursor-pointer bg-blue-600 hover:bg-blue-500 text-white transition-colors"
                    >
                      Send request
                    </button>
                    <button
                      type="button"
                      onClick={() => setShowInquiryForm(false)}
                      className="h-9 px-3 text-[13px] cursor-pointer"
                      style={{ color: 'var(--text-muted)' }}
                    >
                      Back
                    </button>
                  </div>
                </form>
              )}
            </div>
          )}

          {/* Social links */}
          <div className="flex items-center gap-1.5">
            {config.socials.map((social) => (
              <a
                key={social.id}
                href={social.url}
                target={social.url.startsWith('http') ? '_blank' : undefined}
                rel={social.url.startsWith('http') ? 'noopener noreferrer' : undefined}
                aria-label={social.label}
                title={social.label}
                className="inline-flex items-center justify-center w-9 h-9 rounded-lg transition-colors duration-150 hover:bg-black/5 dark:hover:bg-white/10"
                style={{ color: 'var(--text-secondary)' }}
              >
                <SocialGlyph id={social.id} />
              </a>
            ))}
          </div>

          <span
            className="hidden sm:inline-block h-5 w-px"
            style={{ backgroundColor: 'var(--border-hairline)' }}
            aria-hidden="true"
          />

          <button
            type="button"
            onClick={onOpenResume}
            className="inline-flex items-center gap-1.5 h-9 px-2.5 rounded-lg text-[13.5px] font-medium cursor-pointer transition-colors duration-150 hover:bg-black/5 dark:hover:bg-white/10 whitespace-nowrap"
            style={{ color: 'var(--text-secondary)' }}
          >
            <FileText className="w-4 h-4 shrink-0" />
            <span>Resume</span>
          </button>

          <button
            type="button"
            onClick={onOpenEditor}
            className="inline-flex items-center gap-1.5 h-9 px-3 rounded-lg border text-[13px] font-medium cursor-pointer transition-colors duration-150 hover:border-[var(--border-strong)] sm:ml-auto whitespace-nowrap"
            style={{
              backgroundColor: 'var(--bg-surface)',
              borderColor: 'var(--border-hairline)',
              color: 'var(--text-primary)',
            }}
          >
            <SlidersHorizontal className="w-3.5 h-3.5 shrink-0" />
            <span>Edit portfolio</span>
          </button>
        </div>
      </section>
    </div>
  );
}
