import { useState } from 'react';
import { Menu, Moon, Search, Sun, X } from 'lucide-react';
import type { ThemeMode } from '../../types/portfolio';
import { BrandMark } from './BrandMark';

interface HeaderProps {
  wordmark: string;
  theme: ThemeMode;
  onToggleTheme: () => void;
  onOpenSearch: () => void;
}

const NAV_LINKS = [
  { label: 'About', href: '#about' },
  { label: 'Projects', href: '#projects' },
  { label: 'Design', href: '#design' },
  { label: 'UI', href: '#ui' },
  { label: 'Education', href: '#education' },
];

export function Header({
  wordmark,
  theme,
  onToggleTheme,
  onOpenSearch,
}: HeaderProps) {
  const [mobileMenuOpen, setMobileMenuOpen] = useState(false);

  return (
    <header
      className="sticky top-0 z-50 w-full backdrop-blur-md border-b transition-colors duration-200"
      style={{
        backgroundColor: 'var(--header-bg)',
        borderColor: 'var(--border-hairline)',
      }}
    >
      <div className="mx-auto max-w-[920px] h-16 px-5 sm:px-8 flex items-center justify-between gap-4 sm:gap-8">
        {/* Zone 1: Brand mark & single-line wordmark */}
        <a
          href="#top"
          className="inline-flex items-center gap-2.5 text-[15px] font-display font-semibold tracking-tight whitespace-nowrap shrink-0 transition-opacity hover:opacity-80"
          style={{ color: 'var(--text-primary)' }}
          aria-label={`${wordmark} home`}
        >
          <BrandMark className="w-5 h-5" />
          <span>{wordmark}</span>
        </a>

        {/* Zone 2: Clean single-line text navigation links */}
        <nav aria-label="Main" className="hidden md:flex items-center gap-6">
          {NAV_LINKS.map((link) => (
            <a
              key={link.href}
              href={link.href}
              className="text-[13.5px] font-medium whitespace-nowrap shrink-0 transition-colors duration-150 hover:text-[var(--text-primary)]"
              style={{ color: 'var(--text-secondary)' }}
            >
              {link.label}
            </a>
          ))}
        </nav>

        {/* Zone 3: Search trigger & Theme switch */}
        <div className="flex items-center gap-2 sm:gap-3 shrink-0">
          <button
            type="button"
            onClick={onOpenSearch}
            className="inline-flex items-center gap-2 h-9 px-3 rounded-lg border text-[13px] transition-colors duration-150 cursor-pointer whitespace-nowrap shrink-0 hover:border-[var(--border-strong)]"
            style={{
              backgroundColor: 'var(--bg-surface)',
              borderColor: 'var(--border-hairline)',
              color: 'var(--text-secondary)',
            }}
            aria-label="Search"
          >
            <Search className="w-3.5 h-3.5 shrink-0" />
            <span className="hidden sm:inline">Search</span>
            <kbd
              className="hidden sm:inline-flex items-center px-1.5 py-0.5 rounded text-[11px] font-mono-tabular border"
              style={{
                backgroundColor: 'var(--bg-subtle)',
                borderColor: 'var(--border-hairline)',
                color: 'var(--text-muted)',
              }}
            >
              Ctrl K
            </kbd>
          </button>

          <button
            type="button"
            onClick={onToggleTheme}
            className="inline-flex items-center justify-center w-9 h-9 rounded-lg border transition-colors duration-150 cursor-pointer shrink-0 hover:border-[var(--border-strong)]"
            style={{
              backgroundColor: 'var(--bg-surface)',
              borderColor: 'var(--border-hairline)',
              color: 'var(--text-primary)',
            }}
            aria-label={theme === 'dark' ? 'Light theme' : 'Dark theme'}
            title={theme === 'dark' ? 'Switch to light theme' : 'Switch to matte black theme'}
          >
            {theme === 'dark' ? <Sun className="w-4 h-4" /> : <Moon className="w-4 h-4" />}
          </button>

          <button
            type="button"
            onClick={() => setMobileMenuOpen((prev) => !prev)}
            className="md:hidden inline-flex items-center justify-center w-9 h-9 rounded-lg border cursor-pointer shrink-0"
            style={{
              backgroundColor: 'var(--bg-surface)',
              borderColor: 'var(--border-hairline)',
              color: 'var(--text-primary)',
            }}
            aria-label={mobileMenuOpen ? 'Close navigation menu' : 'Open navigation menu'}
            aria-expanded={mobileMenuOpen}
          >
            {mobileMenuOpen ? <X className="w-4 h-4" /> : <Menu className="w-4 h-4" />}
          </button>
        </div>
      </div>

      {mobileMenuOpen && (
        <nav
          aria-label="Mobile navigation"
          className="md:hidden border-t px-5 py-4 flex flex-col gap-1"
          style={{
            backgroundColor: 'var(--bg-canvas)',
            borderColor: 'var(--border-hairline)',
          }}
        >
          {NAV_LINKS.map((link) => (
            <a
              key={link.href}
              href={link.href}
              onClick={() => setMobileMenuOpen(false)}
              className="py-2.5 text-[15px] font-medium border-b last:border-b-0"
              style={{
                color: 'var(--text-primary)',
                borderColor: 'var(--border-hairline)',
              }}
            >
              {link.label}
            </a>
          ))}
        </nav>
      )}
    </header>
  );
}
