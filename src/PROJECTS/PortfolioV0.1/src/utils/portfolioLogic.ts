import type {
  InquiryFormData,
  InquiryValidationResult,
  PortfolioConfig,
  SearchEntry,
} from '../types/portfolio';

const MS_PER_YEAR = 365.2425 * 24 * 60 * 60 * 1000;

export function computeDecimalAge(birthDateIso: string, nowMs: number = Date.now()): number {
  const birthMs = Date.parse(birthDateIso);
  if (Number.isNaN(birthMs)) {
    return 0;
  }
  const diff = Math.max(0, nowMs - birthMs);
  return diff / MS_PER_YEAR;
}

export function formatDecimalAge(age: number, precision: number = 9): string {
  const clampedPrecision = Math.max(0, Math.min(12, precision));
  const safeAge = Number.isFinite(age) && age >= 0 ? age : 0;
  return `${safeAge.toFixed(clampedPrecision)} yrs`;
}

export function buildSearchEntries(config: PortfolioConfig): SearchEntry[] {
  const sections: SearchEntry[] = [
    {
      id: 'sec-about',
      label: 'About',
      subtitle: 'Introduction & philosophy',
      group: 'Sections',
      actionType: 'scroll',
      target: 'about',
    },
    {
      id: 'sec-contact',
      label: 'Contact',
      subtitle: config.email,
      group: 'Sections',
      actionType: 'scroll',
      target: 'contact',
    },
    {
      id: 'sec-projects',
      label: 'Projects',
      subtitle: `${config.projects.length} selected builds`,
      group: 'Sections',
      actionType: 'scroll',
      target: 'projects',
    },
    {
      id: 'sec-design',
      label: 'Design',
      subtitle: 'Interactive posters & motion studies',
      group: 'Sections',
      actionType: 'scroll',
      target: 'design',
    },
    {
      id: 'sec-ui',
      label: 'UI',
      subtitle: 'Interactive component lab',
      group: 'Sections',
      actionType: 'scroll',
      target: 'ui',
    },
    {
      id: 'sec-experience',
      label: 'Experience',
      subtitle: 'Roles & independent practice',
      group: 'Sections',
      actionType: 'scroll',
      target: 'experience',
    },
    {
      id: 'sec-education',
      label: 'Education',
      subtitle: config.education[0]?.institution ?? 'Academic background',
      group: 'Sections',
      actionType: 'scroll',
      target: 'education',
    },
    {
      id: 'sec-drawboard',
      label: 'Drawboard',
      subtitle: 'Guestbook sketch wall',
      group: 'Sections',
      actionType: 'scroll',
      target: 'drawboard',
    },
  ];

  const projects: SearchEntry[] = config.projects.map((project) => ({
    id: `proj-${project.id}`,
    label: `${project.title} · Case study`,
    subtitle: project.tagline,
    group: 'Case Studies',
    actionType: 'project',
    target: project.id,
  }));

  const designs: SearchEntry[] = config.designs.map((design) => ({
    id: `des-${design.id}`,
    label: design.title,
    subtitle: `${design.category} · ${design.year}`,
    group: 'Design',
    actionType: 'design',
    target: design.id,
  }));

  const uiLab: SearchEntry[] = config.uiItems.map((item) => ({
    id: `ui-${item.id}`,
    label: item.title,
    subtitle: item.category,
    group: 'UI Lab',
    actionType: 'ui',
    target: item.id,
  }));

  const actions: SearchEntry[] = [
    {
      id: 'act-theme',
      label: 'Toggle color theme',
      subtitle: 'Switch between matte black and light mode',
      group: 'Actions',
      actionType: 'theme',
      target: 'toggle',
    },
    {
      id: 'act-hire',
      label: 'Request a call',
      subtitle: 'Open inquiry dialog',
      group: 'Actions',
      actionType: 'modal',
      target: 'hire',
    },
    {
      id: 'act-resume',
      label: 'View resume',
      subtitle: 'Preview CV and download summary',
      group: 'Actions',
      actionType: 'modal',
      target: 'resume',
    },
    {
      id: 'act-edit',
      label: 'Edit portfolio',
      subtitle: 'Customize name, projects, links, and bio',
      group: 'Actions',
      actionType: 'modal',
      target: 'editor',
    },
    {
      id: 'act-draw',
      label: 'Draw on Drawboard',
      subtitle: 'Leave a quick sketch in the gallery',
      group: 'Actions',
      actionType: 'modal',
      target: 'draw',
    },
  ];

  return [...sections, ...projects, ...designs, ...uiLab, ...actions];
}

export function filterSearchEntries(entries: SearchEntry[], query: string): SearchEntry[] {
  const normalized = query.trim().toLowerCase();
  if (!normalized) {
    return entries.filter((item) => item.group === 'Sections' || item.group === 'Case Studies');
  }

  const scored = entries
    .map((entry) => {
      const label = entry.label.toLowerCase();
      const subtitle = entry.subtitle.toLowerCase();
      const group = entry.group.toLowerCase();
      let score = 0;

      if (label === normalized) score = 100;
      else if (label.startsWith(normalized)) score = 70;
      else if (label.includes(normalized)) score = 45;
      else if (subtitle.includes(normalized)) score = 25;
      else if (group.includes(normalized)) score = 10;

      return { entry, score };
    })
    .filter((item) => item.score > 0)
    .sort((a, b) => b.score - a.score || a.entry.label.localeCompare(b.entry.label));

  return scored.map((item) => item.entry);
}

const EMAIL_PATTERN = /^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/;

export function validateInquiryForm(data: InquiryFormData): InquiryValidationResult {
  const errors: Partial<Record<keyof InquiryFormData, string>> = {};

  if (!data.name.trim() || data.name.trim().length < 2) {
    errors.name = 'Please enter your name.';
  }

  if (!EMAIL_PATTERN.test(data.email.trim())) {
    errors.email = 'Please enter a valid email address.';
  }

  if (!data.projectType.trim()) {
    errors.projectType = 'Please choose an engagement type.';
  }

  if (!data.message.trim() || data.message.trim().length < 10) {
    errors.message = 'Share at least a short sentence about what you are building.';
  }

  return {
    valid: Object.keys(errors).length === 0,
    errors,
  };
}

export function sanitizeAuthorName(name: string): string {
  const trimmed = name.trim().replace(/\s+/g, ' ');
  if (!trimmed) return 'Anonymous';
  return trimmed.slice(0, 28);
}

export function isValidSafeUrl(url: string): boolean {
  const trimmed = url.trim();
  if (!trimmed) return false;
  if (trimmed.startsWith('mailto:') || trimmed.startsWith('/') || trimmed.startsWith('#')) {
    return true;
  }
  try {
    const parsed = new URL(trimmed);
    return parsed.protocol === 'https:' || parsed.protocol === 'http:';
  } catch {
    return false;
  }
}

export function mergePortfolioConfig(
  base: PortfolioConfig,
  partial: unknown
): PortfolioConfig {
  if (!partial || typeof partial !== 'object') {
    return base;
  }
  const input = partial as Partial<PortfolioConfig>;
  return {
    ...base,
    brandWordmark:
      typeof input.brandWordmark === 'string' && input.brandWordmark.trim()
        ? input.brandWordmark.trim()
        : base.brandWordmark,
    fullName:
      typeof input.fullName === 'string' && input.fullName.trim()
        ? input.fullName.trim()
        : base.fullName,
    pronouns: typeof input.pronouns === 'string' ? input.pronouns.trim() : base.pronouns,
    role:
      typeof input.role === 'string' && input.role.trim() ? input.role.trim() : base.role,
    location:
      typeof input.location === 'string' && input.location.trim()
        ? input.location.trim()
        : base.location,
    availability:
      typeof input.availability === 'string' && input.availability.trim()
        ? input.availability.trim()
        : base.availability,
    birthDateIso:
      typeof input.birthDateIso === 'string' && !Number.isNaN(Date.parse(input.birthDateIso))
        ? input.birthDateIso
        : base.birthDateIso,
    avatarUrl:
      typeof input.avatarUrl === 'string' && isValidSafeUrl(input.avatarUrl)
        ? input.avatarUrl
        : base.avatarUrl,
    email:
      typeof input.email === 'string' && EMAIL_PATTERN.test(input.email.trim())
        ? input.email.trim()
        : base.email,
    aboutLines:
      Array.isArray(input.aboutLines) && input.aboutLines.length > 0
        ? input.aboutLines.filter((line): line is string => typeof line === 'string')
        : base.aboutLines,
    closingHeadline:
      typeof input.closingHeadline === 'string' && input.closingHeadline.trim()
        ? input.closingHeadline.trim()
        : base.closingHeadline,
    footerCopyright:
      typeof input.footerCopyright === 'string' && input.footerCopyright.trim()
        ? input.footerCopyright.trim()
        : base.footerCopyright,
    socials: Array.isArray(input.socials) && input.socials.length > 0 ? input.socials : base.socials,
    projects:
      Array.isArray(input.projects) && input.projects.length > 0 ? input.projects : base.projects,
    designs: Array.isArray(input.designs) && input.designs.length > 0 ? input.designs : base.designs,
    uiItems: Array.isArray(input.uiItems) && input.uiItems.length > 0 ? input.uiItems : base.uiItems,
    experience: Array.isArray(input.experience) ? input.experience : base.experience,
    education: Array.isArray(input.education) ? input.education : base.education,
  };
}

export async function copyTextToClipboard(text: string): Promise<boolean> {
  try {
    if (typeof navigator !== 'undefined' && navigator.clipboard?.writeText) {
      await navigator.clipboard.writeText(text);
      return true;
    }
  } catch {
    // Fallback below
  }
  try {
    if (typeof document === 'undefined') return false;
    const area = document.createElement('textarea');
    area.value = text;
    area.setAttribute('readonly', '');
    area.style.position = 'fixed';
    area.style.opacity = '0';
    document.body.appendChild(area);
    area.select();
    const ok = document.execCommand('copy');
    document.body.removeChild(area);
    return ok;
  } catch {
    return false;
  }
}
