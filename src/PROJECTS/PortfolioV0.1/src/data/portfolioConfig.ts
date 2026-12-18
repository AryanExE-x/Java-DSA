import type { DrawboardEntry, PortfolioConfig } from '../types/portfolio';

export const DEFAULT_PORTFOLIO_CONFIG: PortfolioConfig = {
  brandWordmark: 'aryan',
  fullName: 'Aryan Prasad',
  pronouns: 'he/him',
  role: 'Full Stack Dev, Sophomore @SNU (IoE)',
  location: 'Vadodara · Gujarat',
  availability: 'Open to work',
  birthDateIso: '2005-11-14T09:30:00.000Z',
  avatarUrl: '/src/assets/images/pfp.jpeg',
  email: 'contact.aryan.p@gmail.com',
  aboutLines: [
    'Hey, I’m Aryan.',
    'a computer science student passionate about full-stack development, AI, and problem-solving.',
    'I love turning complex problems into simple, intuitive experiences and building products that solve real-world challenges.',
    'My goal is to become a versatile software engineer who builds scalable, AI-powered products that make a meaningful impact.',
  ],
  hireModalTitle: 'Have a role in mind?',
  hireModalBody:
    'I’m open to design engineering leadership roles, brand experience sprints, and flagship product builds.',
  closingHeadline: 'Let’s talk about what I could bring to your team.',
  footerCopyright: '© 2026 Aryan Prasad',
  resumeSummary:
    'Creative Developer and Brand Experience Director specializing in ultra-premium web experiences, React/Next.js architecture, Framer-grade motion systems, shader art direction, and tactile developer tools for global technology teams.',
  resumeSkills: [
    'Design Engineering',
    'React & Next.js',
    'TypeScript',
    'WebGL / GLSL / Canvas',
    'Interaction Design',
    'Design Systems',
    'Brand Direction',
    'Motion Choreography',
  ],
  socials: [
    { id: 'mail', label: 'Mail', url: 'mailto:contact.aryan.p@gmail.com' },
    { id: 'linkedin', label: 'LinkedIn', url: 'https://www.linkedin.com/in/aryanprasad8888/' },
    { id: 'x', label: 'X', url: 'https://x.com/' },
    { id: 'github', label: 'GitHub', url: 'https://github.com/AryanExE-x/' },
  ],
  projects: [
    {
      id: 'aether',
      title: 'Aether',
      tagline: 'A browser studio for dither, type and optical glass effects.',
      category: 'Creative Tools',
      year: '2026',
      role: 'Design & Engineering',
      timeline: '8 weeks',
      liveUrl: 'https://example.com/aether',
      imageUrl: '/src/assets/images/project_aether_1797618552171.jpg',
      imageAlt: 'Aether matte-black glass viewport showcasing cobalt dithered particle wave',
      featured: true,
      stack: ['TypeScript', 'WebGL2', 'React', 'GLSL Shaders'],
      summary:
        'A real-time GPU image manipulation studio designed for creative directors who want tactile halftone dithering, chromatic glass refraction, and editorial type distortion directly inside the browser.',
      challenge:
        'Browser-based creative effects tools either drown users in node graphs or choke on 4K assets. The goal was to deliver hardware-grade shader fidelity with instant slider responsiveness and zero install friction.',
      solution:
        'Built a custom multi-pass fragment pipeline with adaptive resolution scaling during drag gestures, paired with a monochrome matte studio shell that keeps full visual focus on the canvas.',
      highlights: [
        '14 real-time dithering algorithms including Atkinson, Bayer 8×8, and blue-noise stipple.',
        'One-click lossless PNG, SVG halftone path, and WebM loop export.',
        'Shareable URL preset states so art directors can trade looks in seconds.',
      ],
      metrics: [
        { label: 'Frame budget', value: '60 fps @ 4K' },
        { label: 'Export presets', value: '14 shaders' },
        { label: 'Monthly creators', value: '18.4k' },
      ],
      accentColor: '#3b82f6',
    },
    {
      id: 'helm',
      title: 'Helm',
      tagline: 'Steer laptop AI agents from your phone with zero friction.',
      category: 'AI Systems',
      year: '2026',
      role: 'Product Design & Full-Stack',
      timeline: '6 weeks',
      liveUrl: 'https://example.com/helm',
      imageUrl: '/src/assets/images/project_helm_1797618554148.jpg',
      imageAlt: 'Helm matte-black titanium smartphone displaying dark monochrome interface',
      featured: true,
      stack: ['React', 'WebSockets', 'Node.js', 'Tailwind CSS'],
      summary:
        'A secure mobile companion interface that pairs with your desktop workstation over an encrypted local bridge, letting engineers approve diffs, inspect terminal logs, and queue prompts while away from their desk.',
      challenge:
        'Long-running autonomous coding tasks often pause on a single confirmation prompt. Existing remote desktop tools feel cramped and clumsy on a smartphone screen.',
      solution:
        'Designed a gesture-first command card system centered on crisp typography, QR pairing, and high-contrast matte surfaces legible in any lighting.',
      highlights: [
        'Sub-100ms encrypted pairing via ephemeral QR code handshake.',
        'Thumb-zone approval cards with diff previews and quick follow-up chips.',
        'Zero-cloud mode that runs cleanly over local Wi-Fi or Tailscale.',
      ],
      metrics: [
        { label: 'Pairing time', value: '2.4 sec' },
        { label: 'Median latency', value: '38 ms' },
        { label: 'Active installs', value: '6.2k' },
      ],
      accentColor: '#60a5fa',
    },
    {
      id: 'termcute',
      title: 'TermCute',
      tagline: 'An animated CLI that themes modern developer terminals.',
      category: 'Developer Tools',
      year: '2025',
      role: 'Creator & Visual Direction',
      timeline: '3 weeks',
      liveUrl: 'https://example.com/termcute',
      imageUrl: '/src/assets/images/project_termcute_1797618555265.jpg',
      imageAlt: 'TermCute smoked-glass desktop window reflecting nocturnal moonlight ripples',
      featured: true,
      stack: ['TypeScript', 'Node CLI', 'ANSI Shaders', 'JSON Schema'],
      summary:
        'A lightweight command-line experience that pairs curated atmospheric backgrounds, balanced WCAG-verified ANSI palettes, and crisp prompt glyphs for Windows Terminal, Ghostty, and Kitty.',
      challenge:
        'Customizing terminal aesthetics usually means hand-editing brittle JSON configs and hunting for readable color contrast across light and dark syntax tokens.',
      solution:
        'Created an interactive previewer inside the CLI with instant live theme swaps, automatic backup snapshots, and curated cinema-grade palettes.',
      highlights: [
        'Non-destructive config patching with instant one-command rollback.',
        '12 handcrafted matte-black, atmospheric ocean, and minimal daylight palettes.',
        'Interactive keyboard carousel rendered smoothly in standard terminals.',
      ],
      metrics: [
        { label: 'CLI bundle', value: '142 KB' },
        { label: 'Curated themes', value: '12 palettes' },
        { label: 'Stars on GitHub', value: '3.1k' },
      ],
      accentColor: '#94a3b8',
    },
    {
      id: 'tastecode',
      title: 'TasteCode',
      tagline: 'Carry your engineering taste into any AI coding agent.',
      category: 'Design Systems',
      year: '2025',
      role: 'System Architect & UI',
      timeline: '5 weeks',
      liveUrl: 'https://example.com/tastecode',
      imageUrl: '/src/assets/images/project_tastecode_1797618555571.jpg',
      imageAlt: 'TasteCode stacked anodized matte-black aluminum slabs with copper rim light',
      featured: true,
      stack: ['Next.js', 'TypeScript', 'AST Rules', 'MDX'],
      summary:
        'A portable profile specification that captures your typography preferences, spacing math, component architecture, and code style conventions so every AI coding session ships work that feels unmistakably yours.',
      challenge:
        'Every new AI coding session resets to generic defaults—repeating boilerplate patterns, mismatched palettes, and inconsistent module structure.',
      solution:
        'Built an interactive rule studio that compiles human-curated visual and engineering principles into crisp, token-efficient rule packs compatible with modern IDE agents.',
      highlights: [
        'Portable JSON & Markdown rule export synced across Cursor, Claude, and Copilot.',
        'Live side-by-side preview comparing default output versus your taste profile.',
        'Opinionated anti-clutter presets for editorial, luxury tech, and SaaS systems.',
      ],
      metrics: [
        { label: 'Token reduction', value: '41% smaller' },
        { label: 'Rule packs', value: '28 templates' },
        { label: 'Teams using', value: '420+' },
      ],
      accentColor: '#f59e0b',
    },
    {
      id: 'monolith-os',
      title: 'Brutal Awake',
      tagline: 'Kinetic alarm and morning ritual web app with brutalist typography.',
      category: 'Creative Tools',
      year: '2025',
      role: 'Brand & Interaction',
      timeline: '4 weeks',
      liveUrl: 'https://example.com/brutal-awake',
      imageAlt: 'Brutal Awake architectural typographic interface card',
      featured: false,
      stack: ['React', 'Web Audio API', 'CSS Grid'],
      summary:
        'An uncompromising minimalist desktop wake-up tool built with procedural Web Audio harmonic chimes, oversized Swiss typography, and zero snooze distractions.',
      challenge:
        'Most focus and alarm utilities drown users in gamification loops and muddy pastel screens right when clarity matters most.',
      solution:
        'Stripped the interface down to monumental tabular numerals, high-contrast daylight polarity shifts, and tactile keyboard dismissal.',
      highlights: [
        'Synthesized harmonic bell envelopes via native Web Audio API.',
        'Instant dark-to-light ambient transition synchronized with dawn timing.',
        'Offline-first PWA shell with sub-second cold boot.',
      ],
      metrics: [
        { label: 'First paint', value: '0.32 sec' },
        { label: 'Audio payload', value: '0 KB' },
        { label: 'Daily wakes', value: '4.8k' },
      ],
      accentColor: '#ef4444',
    },
  ],
  designs: [
    {
      id: 'scroll-site',
      title: 'Design, build, ship · scroll site',
      subtitle: 'Scroll storytelling hero study',
      category: 'Motion',
      year: '2026',
      row: 1,
      description:
        'Kinetic editorial poster blending classical sculpture photography with oversized architectural typography and spring-driven orbital arcs.',
      tools: ['Figma', 'React', 'Canvas'],
      variant: 'scroll-site',
    },
    {
      id: 'intro-mark',
      title: 'Welcome to my world · intro',
      subtitle: 'Monogram reveal sequence',
      category: 'Identity',
      year: '2026',
      row: 1,
      description:
        'Minimal monochrome intro title frame exploring soft optical bloom on matte black velvet negative space.',
      tools: ['After Effects', 'GLSL'],
      variant: 'intro-mark',
    },
    {
      id: 'stack-wave',
      title: 'Stack wave',
      subtitle: 'Layered depth cards',
      category: 'Motion',
      year: '2026',
      row: 1,
      description:
        'Rhythmic card stack wave exploring staggered cubic-bezier easing and subtle atmospheric perspective.',
      tools: ['Framer Motion', 'React'],
      variant: 'stack-wave',
    },
    {
      id: 'halden-saltire',
      title: 'Halden · saltire',
      subtitle: 'Geometric brand mark',
      category: 'Identity',
      year: '2025',
      row: 1,
      description:
        'Modular Swiss-inspired identity mark built from opposing rotational cuts and hairline construction guides.',
      tools: ['Illustrator', 'SVG'],
      variant: 'halden-saltire',
    },
    {
      id: 'ostra-lens',
      title: 'Ostra · lens',
      subtitle: 'Refractive ring system',
      category: 'WebGL',
      year: '2025',
      row: 1,
      description:
        'Anamorphic optical ring study simulating subtle chromatic aberration over dark brushed aluminum.',
      tools: ['Three.js', 'GLSL'],
      variant: 'ostra-lens',
    },
    {
      id: 'orbit-chain',
      title: 'Orbit · brand chain',
      subtitle: 'Kinetic wordmark track',
      category: 'Typography',
      year: '2026',
      row: 2,
      description:
        'High-velocity directional motion blur study linking cobalt orbital tokens into a bold neo-grotesque wordmark.',
      tools: ['CSS Motion', 'SVG Filters'],
      variant: 'orbit-chain',
    },
    {
      id: 'signal-bars',
      title: 'Signal · type to bars',
      subtitle: 'Experimental poster grid',
      category: 'Typography',
      year: '2026',
      row: 2,
      description:
        'High-voltage vermilion and jet-black stacked condensed headline transforming typographic rhythm into barcode density.',
      tools: ['Variable Fonts', 'Canvas'],
      variant: 'signal-bars',
    },
    {
      id: 'meridian-plus',
      title: 'Meridian · plus',
      subtitle: 'Precision crosshair grid',
      category: 'Identity',
      year: '2025',
      row: 2,
      description:
        'Architectural coordinate grid identity using calibrated positive space and metallic hairline anchors.',
      tools: ['Figma', 'SVG'],
      variant: 'meridian-plus',
    },
    {
      id: 'lowtide-tickets',
      title: 'Lowtide · tickets',
      subtitle: 'Tactile print stubs',
      category: 'Motion',
      year: '2025',
      row: 2,
      description:
        'Perforated digital pass system combining tabular numbering with subtle spring hover separation.',
      tools: ['React', 'Tailwind'],
      variant: 'lowtide-tickets',
    },
    {
      id: 'kerf-square',
      title: 'Kerf · square',
      subtitle: 'Negative space mark',
      category: 'Identity',
      year: '2025',
      row: 2,
      description:
        'Minimal woodcut-inspired negative space square derived from architectural joinery proportions.',
      tools: ['Illustrator', 'Figma'],
      variant: 'kerf-square',
    },
  ],
  uiItems: [
    {
      id: 'tidal-loop',
      title: 'Tidal Loop',
      category: '3D Canvas · Interactive Controls',
      description:
        'Real-time projected torus-knot particle sculpture inside an architectural grid stage with glass shader toggle, tint intensity, color themes, shape shuffle, and PNG snapshot download.',
      prompt:
        'Build an interactive 3D-projected Canvas particle sculpture called "Tidal Loop" inside an architectural perspective-grid stage. Include a floating glass control bar with a Glass/Solid toggle, a Tint intensity slider (0–100%), a bookmark button, and a bottom floating playback bar with Play/Pause, Color selector (Cobalt, Obsidian, Silver, Ember), Shape Shuffle (Tidal Loop, Helix Ribbon, Lattice Ring), and Download PNG snapshot.',
    },
    {
      id: 'collection',
      title: 'Collection',
      category: 'Tactile Button · Micro-interaction',
      description:
        'Luminous cobalt glass action pill with spring-settled press depth, crisp bookmark fill transition, and live saved counter feedback.',
      prompt:
        'Create a tactile luxury "Add to collection" button centered inside an architectural perspective-grid stage. Feature subtle cobalt outer glow, crisp hairline inner highlight, hover lift (transform only), active press compression, and a toggled "Saved to collection" state with filled bookmark icon and undo click.',
    },
    {
      id: 'slide-confirm',
      title: 'Slide to Confirm',
      category: 'Gesture Control · Pointer Drag',
      description:
        'Accessible pointer-draggable confirmation rail supporting mouse drag, touch swipe, and keyboard activation with crisp completion snap and reset.',
      prompt:
        'Implement a pointer-draggable "Slide to Confirm" control inside a minimal perspective-grid stage. Support mouse drag, touch drag, and Enter/Space keyboard fallback. Smoothly clamp the circular cobalt handle inside the track, reveal progress text opacity as it slides, snap cleanly to Confirmed at >= 82% drag progress, and offer a one-click reset.',
    },
    {
      id: 'select',
      title: 'Select',
      category: 'Glass Menu · Ambient Lighting',
      description:
        'Frosted studio select dropdown that dynamically shifts stage atmosphere across Dawn, Noon, Dusk, and Midnight lighting presets.',
      prompt:
        'Design a frosted glass Select dropdown inside an architectural room stage. Include lighting presets (Dawn, Noon, Dusk, Midnight) with keyboard navigation, outside-click dismissal, and a live ambient backdrop gradient shift inside the stage whenever a new preset is selected.',
    },
  ],
  experience: [
    {
      id: 'exp-1',
      company: 'Freelance',
      role: 'Designer & engineer',
      location: 'Remote',
      period: 'Present',
      description:
        'Partnering with founders and flagship tech teams on launch websites, interactive product demos, design systems, and creative tooling.',
    },
    {
      id: 'exp-2',
      company: 'Kinetix Lab',
      role: 'Creative Technologist',
      location: 'San Francisco',
      period: '2024 – 2025',
      description:
        'Led motion choreography, WebGL storytelling prototypes, and flagship web architecture for global hardware product reveals.',
    },
  ],
  education: [
    {
      id: 'edu-1',
      institution: 'Shiv Nadar University (IoE)',
      shortMark: 'SNU',
      degree: 'B.Tech in Computer Science and Engineering',
      location: 'Greater Noida',
      period: 'Expected May 2029',
    },
  ],
};

// Tasteful, clean minimalist seeded sketches for the Drawboard marquee
export const DEFAULT_DRAWBOARD_ENTRIES: DrawboardEntry[] = [
  {
    id: 'seed-hello',
    author: 'Maya',
    createdAt: '2026-12-10',
    strokes: [
      {
        color: '#1e293b',
        width: 2.6,
        points: [
          { x: 48, y: 98 },
          { x: 52, y: 44 },
          { x: 51, y: 74 },
          { x: 76, y: 72 },
          { x: 78, y: 44 },
          { x: 77, y: 96 },
        ],
      },
      {
        color: '#1e293b',
        width: 2.6,
        points: [
          { x: 96, y: 78 },
          { x: 112, y: 74 },
          { x: 114, y: 63 },
          { x: 102, y: 62 },
          { x: 96, y: 76 },
          { x: 101, y: 92 },
          { x: 117, y: 88 },
        ],
      },
      {
        color: '#1e293b',
        width: 2.6,
        points: [
          { x: 132, y: 42 },
          { x: 132, y: 94 },
        ],
      },
      {
        color: '#1e293b',
        width: 2.6,
        points: [
          { x: 150, y: 42 },
          { x: 150, y: 94 },
        ],
      },
      {
        color: '#1e293b',
        width: 2.6,
        points: [
          { x: 174, y: 66 },
          { x: 186, y: 65 },
          { x: 192, y: 79 },
          { x: 182, y: 94 },
          { x: 168, y: 84 },
          { x: 174, y: 66 },
        ],
      },
      {
        color: '#2563eb',
        width: 3,
        points: [
          { x: 210, y: 45 },
          { x: 208, y: 80 },
        ],
      },
      {
        color: '#2563eb',
        width: 4,
        points: [
          { x: 208, y: 92 },
          { x: 209, y: 93 },
        ],
      },
    ],
  },
  {
    id: 'seed-wave',
    author: 'Kenji',
    createdAt: '2026-12-12',
    strokes: [
      {
        color: '#0f172a',
        width: 2.4,
        points: [
          { x: 22, y: 76 },
          { x: 46, y: 48 },
          { x: 74, y: 98 },
          { x: 106, y: 42 },
          { x: 138, y: 96 },
          { x: 170, y: 44 },
          { x: 204, y: 92 },
          { x: 238, y: 62 },
        ],
      },
      {
        color: '#2563eb',
        width: 1.8,
        points: [
          { x: 22, y: 88 },
          { x: 56, y: 60 },
          { x: 90, y: 104 },
          { x: 126, y: 52 },
          { x: 162, y: 102 },
          { x: 198, y: 56 },
          { x: 238, y: 74 },
        ],
      },
    ],
  },
  {
    id: 'seed-orbit',
    author: 'Sora',
    createdAt: '2026-12-13',
    strokes: [
      {
        color: '#1e293b',
        width: 2.2,
        points: [
          { x: 64, y: 86 },
          { x: 90, y: 54 },
          { x: 138, y: 44 },
          { x: 186, y: 54 },
          { x: 194, y: 76 },
          { x: 166, y: 96 },
          { x: 112, y: 102 },
          { x: 64, y: 86 },
        ],
      },
      {
        color: '#2563eb',
        width: 2.6,
        points: [
          { x: 120, y: 56 },
          { x: 142, y: 56 },
          { x: 150, y: 74 },
          { x: 132, y: 90 },
          { x: 112, y: 78 },
          { x: 120, y: 56 },
        ],
      },
    ],
  },
  {
    id: 'seed-peaks',
    author: 'Devon',
    createdAt: '2026-12-14',
    strokes: [
      {
        color: '#0f172a',
        width: 2.5,
        points: [
          { x: 24, y: 98 },
          { x: 68, y: 44 },
          { x: 102, y: 84 },
          { x: 146, y: 34 },
          { x: 196, y: 94 },
          { x: 214, y: 72 },
          { x: 238, y: 98 },
        ],
      },
      {
        color: '#64748b',
        width: 1.8,
        points: [
          { x: 16, y: 108 },
          { x: 244, y: 108 },
        ],
      },
      {
        color: '#2563eb',
        width: 2.2,
        points: [
          { x: 196, y: 36 },
          { x: 204, y: 36 },
          { x: 208, y: 44 },
          { x: 200, y: 50 },
          { x: 192, y: 44 },
          { x: 196, y: 36 },
        ],
      },
    ],
  },
  {
    id: 'seed-star',
    author: 'Nadia',
    createdAt: '2026-12-15',
    strokes: [
      {
        color: '#1e293b',
        width: 2.4,
        points: [
          { x: 130, y: 24 },
          { x: 140, y: 62 },
          { x: 178, y: 72 },
          { x: 140, y: 82 },
          { x: 130, y: 120 },
          { x: 120, y: 82 },
          { x: 82, y: 72 },
          { x: 120, y: 62 },
          { x: 130, y: 24 },
        ],
      },
      {
        color: '#2563eb',
        width: 2,
        points: [
          { x: 64, y: 42 },
          { x: 64, y: 54 },
        ],
      },
      {
        color: '#2563eb',
        width: 2,
        points: [
          { x: 58, y: 48 },
          { x: 70, y: 48 },
        ],
      },
      {
        color: '#2563eb',
        width: 2,
        points: [
          { x: 198, y: 92 },
          { x: 198, y: 102 },
        ],
      },
      {
        color: '#2563eb',
        width: 2,
        points: [
          { x: 193, y: 97 },
          { x: 203, y: 97 },
        ],
      },
    ],
  },
  {
    id: 'seed-signature',
    author: 'Anonymous',
    createdAt: '2026-12-16',
    strokes: [
      {
        color: '#0f172a',
        width: 2.4,
        points: [
          { x: 36, y: 84 },
          { x: 64, y: 42 },
          { x: 66, y: 88 },
          { x: 96, y: 62 },
          { x: 108, y: 82 },
          { x: 132, y: 56 },
          { x: 148, y: 78 },
          { x: 178, y: 60 },
          { x: 222, y: 66 },
        ],
      },
    ],
  },
];
