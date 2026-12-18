export type ThemeMode = 'dark' | 'light';

export interface SocialLink {
  id: 'mail' | 'linkedin' | 'x' | 'github';
  label: string;
  url: string;
}

export interface ProjectMetric {
  label: string;
  value: string;
}

export interface ProjectItem {
  id: string;
  title: string;
  tagline: string;
  category: 'Creative Tools' | 'AI Systems' | 'Developer Tools' | 'Design Systems';
  year: string;
  role: string;
  timeline: string;
  liveUrl: string;
  imageUrl?: string;
  imageAlt: string;
  featured: boolean;
  stack: string[];
  summary: string;
  challenge: string;
  solution: string;
  highlights: string[];
  metrics: ProjectMetric[];
  accentColor: string;
}

export interface DesignPiece {
  id: string;
  title: string;
  subtitle: string;
  category: 'Motion' | 'Identity' | 'WebGL' | 'Typography';
  year: string;
  row: 1 | 2;
  description: string;
  tools: string[];
  variant:
    | 'scroll-site'
    | 'intro-mark'
    | 'stack-wave'
    | 'halden-saltire'
    | 'ostra-lens'
    | 'orbit-chain'
    | 'signal-bars'
    | 'meridian-plus'
    | 'lowtide-tickets'
    | 'kerf-square';
}

export interface UiComponentItem {
  id: 'tidal-loop' | 'collection' | 'slide-confirm' | 'select';
  title: string;
  category: string;
  description: string;
  prompt: string;
}

export interface ExperienceItem {
  id: string;
  company: string;
  role: string;
  location: string;
  period: string;
  description: string;
}

export interface EducationItem {
  id: string;
  institution: string;
  shortMark: string;
  degree: string;
  location: string;
  period: string;
}

export interface PortfolioConfig {
  brandWordmark: string;
  fullName: string;
  pronouns: string;
  role: string;
  location: string;
  availability: string;
  birthDateIso: string;
  avatarUrl: string;
  email: string;
  aboutLines: string[];
  hireModalTitle: string;
  hireModalBody: string;
  closingHeadline: string;
  footerCopyright: string;
  resumeSummary: string;
  resumeSkills: string[];
  socials: SocialLink[];
  projects: ProjectItem[];
  designs: DesignPiece[];
  uiItems: UiComponentItem[];
  experience: ExperienceItem[];
  education: EducationItem[];
}

export interface DrawingStroke {
  points: { x: number; y: number }[];
  color: string;
  width: number;
}

export interface DrawboardEntry {
  id: string;
  author: string;
  createdAt: string;
  dataUrl?: string;
  strokes?: DrawingStroke[];
  isCustom?: boolean;
}

export interface SearchEntry {
  id: string;
  label: string;
  subtitle: string;
  group: 'Sections' | 'Case Studies' | 'Design' | 'UI Lab' | 'Actions';
  actionType: 'scroll' | 'project' | 'design' | 'ui' | 'modal' | 'theme';
  target: string;
}

export interface InquiryFormData {
  name: string;
  email: string;
  projectType: string;
  message: string;
}

export interface InquiryValidationResult {
  valid: boolean;
  errors: Partial<Record<keyof InquiryFormData, string>>;
}
