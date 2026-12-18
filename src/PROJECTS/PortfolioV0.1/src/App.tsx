import { useCallback, useEffect, useState } from 'react';
import { ArrowUp } from 'lucide-react';
import { DEFAULT_PORTFOLIO_CONFIG } from './data/portfolioConfig';
import type {
  DesignPiece,
  DrawboardEntry,
  PortfolioConfig,
  ProjectItem,
  SearchEntry,
  ThemeMode,
} from './types/portfolio';
import { mergePortfolioConfig } from './utils/portfolioLogic';
import {
  loadDrawboardEntries,
  saveDrawboardEntries,
} from './services/drawboardStorage';
import { Header } from './components/layout/Header';
import { DitherBanner } from './components/layout/DitherBanner';
import { ThemeInkSweep } from './components/layout/ThemeInkSweep';
import { ProfileHero } from './components/sections/ProfileHero';
import { ProjectsSection } from './components/sections/ProjectsSection';
import { DesignSection } from './components/sections/DesignSection';
import { UiLabSection } from './components/sections/UiLabSection';
import { ExperienceEducation } from './components/sections/ExperienceEducation';
import { DrawboardSection } from './components/sections/DrawboardSection';
import { SearchPalette } from './components/modals/SearchPalette';
import {
  CaseStudyModal,
  DesignLightboxModal,
  ProjectsArchiveModal,
  ResumeModal,
  UiFoldModal,
} from './components/modals/PortfolioModals';
import { DrawCanvasModal, DrawGalleryModal } from './components/modals/DrawboardModals';
import { EditorDrawer } from './components/modals/EditorDrawer';

const STORAGE_CONFIG_KEY = 'flagship_portfolio_config_v1';
const STORAGE_THEME_KEY = 'flagship_portfolio_theme_v1';

function loadInitialConfig(): PortfolioConfig {
  try {
    const raw = window.localStorage.getItem(STORAGE_CONFIG_KEY);
    if (!raw) return DEFAULT_PORTFOLIO_CONFIG;
    return mergePortfolioConfig(DEFAULT_PORTFOLIO_CONFIG, JSON.parse(raw));
  } catch {
    return DEFAULT_PORTFOLIO_CONFIG;
  }
}

function loadInitialTheme(): ThemeMode {
  try {
    const stored = window.localStorage.getItem(STORAGE_THEME_KEY);
    if (stored === 'light' || stored === 'dark') return stored;
  } catch {
    // default dark matte black
  }
  return 'dark';
}

export default function App() {
  const [config, setConfig] = useState<PortfolioConfig>(loadInitialConfig);
  const [drawings, setDrawings] = useState<DrawboardEntry[]>(loadDrawboardEntries);
  const [theme, setTheme] = useState<ThemeMode>(loadInitialTheme);

  // Theme ink sweep state
  const [sweeping, setSweeping] = useState(false);
  const [pendingTheme, setPendingTheme] = useState<ThemeMode>('light');

  // Modals & popovers
  const [searchOpen, setSearchOpen] = useState(false);
  const [hirePopoverOpen, setHirePopoverOpen] = useState(false);
  const [activeProject, setActiveProject] = useState<ProjectItem | null>(null);
  const [projectsArchiveOpen, setProjectsArchiveOpen] = useState(false);
  const [activeDesign, setActiveDesign] = useState<DesignPiece | null>(null);
  const [designArchiveOpen, setDesignArchiveOpen] = useState(false);
  const [uiFoldOpen, setUiFoldOpen] = useState(false);
  const [resumeOpen, setResumeOpen] = useState(false);
  const [drawModalOpen, setDrawModalOpen] = useState(false);
  const [drawGalleryOpen, setDrawGalleryOpen] = useState(false);
  const [editorOpen, setEditorOpen] = useState(false);

  // Quiet toast feedback
  const [toast, setToast] = useState<string | null>(null);
  const notify = useCallback((message: string) => {
    setToast(message);
  }, []);

  useEffect(() => {
    if (!toast) return;
    const id = window.setTimeout(() => setToast(null), 2400);
    return () => window.clearTimeout(id);
  }, [toast]);

  // Apply theme class to <html>
  useEffect(() => {
    const root = document.documentElement;
    if (theme === 'dark') root.classList.add('dark');
    else root.classList.remove('dark');
    try {
      window.localStorage.setItem(STORAGE_THEME_KEY, theme);
    } catch {
      // ignore storage errors
    }
  }, [theme]);

  // Global Cmd/Ctrl + K shortcut for Search
  useEffect(() => {
    const onKeyDown = (e: KeyboardEvent) => {
      if ((e.metaKey || e.ctrlKey) && e.key.toLowerCase() === 'k') {
        e.preventDefault();
        setSearchOpen((prev) => !prev);
      }
    };
    window.addEventListener('keydown', onKeyDown);
    return () => window.removeEventListener('keydown', onKeyDown);
  }, []);

  const handleToggleTheme = useCallback(() => {
    if (sweeping) return;
    const next: ThemeMode = theme === 'dark' ? 'light' : 'dark';
    setPendingTheme(next);
    setSweeping(true);
  }, [theme, sweeping]);

  const handleSweepComplete = useCallback(() => {
    setTheme(pendingTheme);
    window.setTimeout(() => {
      setSweeping(false);
    }, 320);
  }, [pendingTheme]);

  const handleSaveConfig = useCallback((next: PortfolioConfig) => {
    setConfig(next);
    try {
      window.localStorage.setItem(STORAGE_CONFIG_KEY, JSON.stringify(next));
    } catch {
      // ignore storage errors
    }
  }, []);

  const handleAddDrawing = useCallback(
    (entry: DrawboardEntry) => {
      setDrawings((prev) => {
        const next = [entry, ...prev];
        saveDrawboardEntries(next);
        return next;
      });
      notify(`Posted sketch by ${entry.author} to Drawboard.`);
    },
    [notify]
  );

  const handleDeleteDrawing = useCallback(
    (id: string) => {
      setDrawings((prev) => {
        const next = prev.filter((item) => item.id !== id);
        saveDrawboardEntries(next);
        return next;
      });
      notify('Removed sketch from Drawboard.');
    },
    [notify]
  );

  const handleSearchSelect = useCallback(
    (entry: SearchEntry) => {
      switch (entry.actionType) {
        case 'scroll': {
          const el = document.getElementById(entry.target);
          if (el) el.scrollIntoView({ behavior: 'smooth' });
          break;
        }
        case 'project': {
          const proj = config.projects.find((p) => p.id === entry.target);
          if (proj) setActiveProject(proj);
          break;
        }
        case 'design': {
          const des = config.designs.find((d) => d.id === entry.target);
          if (des) {
            setDesignArchiveOpen(false);
            setActiveDesign(des);
          }
          break;
        }
        case 'ui': {
          const el = document.getElementById('ui');
          if (el) el.scrollIntoView({ behavior: 'smooth' });
          break;
        }
        case 'theme':
          handleToggleTheme();
          break;
        case 'modal':
          if (entry.target === 'hire') {
            document.getElementById('contact')?.scrollIntoView({ behavior: 'smooth' });
            window.setTimeout(() => setHirePopoverOpen(true), 260);
          } else if (entry.target === 'resume') setResumeOpen(true);
          else if (entry.target === 'editor') setEditorOpen(true);
          else if (entry.target === 'draw') setDrawModalOpen(true);
          break;
      }
    },
    [config.projects, config.designs, handleToggleTheme]
  );

  return (
    <div id="top" className="min-h-screen portfolio-backdrop transition-colors duration-250">
      <Header
        wordmark={config.brandWordmark}
        theme={theme}
        onToggleTheme={handleToggleTheme}
        onOpenSearch={() => setSearchOpen(true)}
      />

      {/* Centered flagship architectural column */}
      <main
        className="mx-auto max-w-[920px] min-h-screen border-x transition-colors duration-250 overflow-x-clip"
        style={{
          backgroundColor: 'var(--bg-canvas)',
          borderColor: 'var(--border-hairline)',
          boxShadow: 'var(--shadow-card)',
        }}
      >
        <DitherBanner theme={theme} position="top" />

        <ProfileHero
          config={config}
          hirePopoverOpen={hirePopoverOpen}
          onToggleHirePopover={setHirePopoverOpen}
          onOpenResume={() => setResumeOpen(true)}
          onOpenEditor={() => setEditorOpen(true)}
          onNotify={notify}
        />

        <div className="mx-5 sm:mx-10 border-t" style={{ borderColor: 'var(--border-hairline)' }} />

        <ProjectsSection
          projects={config.projects}
          onSelectProject={setActiveProject}
          onViewAll={() => setProjectsArchiveOpen(true)}
        />

        <DesignSection
          designs={config.designs}
          onSelectDesign={(d) => {
            setDesignArchiveOpen(false);
            setActiveDesign(d);
          }}
          onViewAll={() => {
            setActiveDesign(null);
            setDesignArchiveOpen(true);
          }}
        />

        <UiLabSection
          items={config.uiItems}
          theme={theme}
          onViewAll={() => setUiFoldOpen(true)}
          onNotify={notify}
        />

        <ExperienceEducation
          experience={config.experience}
          education={config.education}
          closingHeadline={config.closingHeadline}
          email={config.email}
          onNotify={notify}
        />

        <DrawboardSection
          entries={drawings}
          onOpenDraw={() => setDrawModalOpen(true)}
          onOpenGallery={() => setDrawGalleryOpen(true)}
        />

        <footer className="relative">
          <div
            className="px-5 sm:px-10 py-6 border-t flex items-center justify-between gap-4 text-[13px]"
            style={{
              borderColor: 'var(--border-hairline)',
              color: 'var(--text-muted)',
            }}
          >
            <p>{config.footerCopyright}</p>
            <a
              href="#top"
              className="inline-flex items-center gap-1 transition-colors hover:text-[var(--text-primary)] whitespace-nowrap"
            >
              <span>Back to top</span>
              <ArrowUp className="w-3.5 h-3.5" />
            </a>
          </div>
          <DitherBanner theme={theme} position="bottom" />
        </footer>
      </main>

      {/* Organic theme switch ink sweep */}
      <ThemeInkSweep
        active={sweeping}
        targetTheme={pendingTheme}
        onComplete={handleSweepComplete}
      />

      {/* Modals & Drawers */}
      <SearchPalette
        open={searchOpen}
        config={config}
        onClose={() => setSearchOpen(false)}
        onSelectEntry={handleSearchSelect}
      />

      <CaseStudyModal
        project={activeProject}
        allProjects={config.projects}
        onClose={() => setActiveProject(null)}
        onSelectProject={setActiveProject}
      />

      <ProjectsArchiveModal
        open={projectsArchiveOpen}
        projects={config.projects}
        onClose={() => setProjectsArchiveOpen(false)}
        onSelectProject={setActiveProject}
      />

      <DesignLightboxModal
        design={activeDesign}
        allDesigns={config.designs}
        showAllMode={designArchiveOpen}
        onClose={() => {
          setActiveDesign(null);
          setDesignArchiveOpen(false);
        }}
        onSelectDesign={(d) => {
          setDesignArchiveOpen(false);
          setActiveDesign(d);
        }}
      />

      <UiFoldModal
        open={uiFoldOpen}
        items={config.uiItems}
        theme={theme}
        onClose={() => setUiFoldOpen(false)}
        onNotify={notify}
      />

      <ResumeModal
        open={resumeOpen}
        config={config}
        onClose={() => setResumeOpen(false)}
      />

      <DrawCanvasModal
        open={drawModalOpen}
        onClose={() => setDrawModalOpen(false)}
        onSubmitDrawing={handleAddDrawing}
      />

      <DrawGalleryModal
        open={drawGalleryOpen}
        entries={drawings}
        onClose={() => setDrawGalleryOpen(false)}
        onOpenDraw={() => setDrawModalOpen(true)}
        onDeleteEntry={handleDeleteDrawing}
      />

      <EditorDrawer
        open={editorOpen}
        config={config}
        defaultConfig={DEFAULT_PORTFOLIO_CONFIG}
        onSave={handleSaveConfig}
        onClose={() => setEditorOpen(false)}
        onNotify={notify}
      />

      {/* Subtle accessible toast */}
      {toast && (
        <div
          role="status"
          aria-live="polite"
          className="animate-popover-in fixed bottom-5 left-1/2 -translate-x-1/2 z-[130] px-4 py-2.5 rounded-full border text-[13px] font-medium shadow-xl whitespace-nowrap"
          style={{
            backgroundColor: 'var(--bg-elevated)',
            borderColor: 'var(--border-strong)',
            color: 'var(--text-primary)',
          }}
        >
          {toast}
        </div>
      )}
    </div>
  );
}
