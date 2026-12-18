├── README.md                          # Folder map & quick-edit guide
├── SUPABASE_VERCEL_GUIDE.md           # Full step-by-step Supabase + Vercel guide
├── .env.example                       # Optional Supabase env variable template
├── supabase/
│   └── schema.sql                     # Ready-to-run SQL (tables, Storage bucket, RLS)
└── src/
    ├── App.tsx                        # Main app orchestrator
    ├── index.css                      # Theme colors, dark/light tokens, animations
    ├── assets/images/                 # Your portrait & project showcase images
    ├── data/portfolioConfig.ts        # Edit your name, bio, projects, links & resume here
    ├── services/drawboardStorage.ts   # Drawboard storage adapter (Supabase swap point)
    ├── types/portfolio.ts             # TypeScript interfaces
    ├── utils/                         # Logic helpers & unit tests
    └── components/
        ├── layout/                    # BrandMark, Header, DitherBanner, ThemeInkSweep
        ├── sections/                  # ProfileHero, Projects, Design, UI Lab, Experience, Drawboard
        └── modals/                    # SearchPalette, PortfolioModals, DrawboardModals, EditorDrawer