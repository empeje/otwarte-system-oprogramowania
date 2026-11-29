# Otwarte System Oprogramowania (Open Software System)

> A personal polyglot monorepo and software workspace maintained by [@empeje](https://github.com/empeje).

## Structure & Taxonomy

```text
.
├── apps/               # Active web applications, bots, and extensions
│   ├── my-custom-gpts  # Next.js directory and catalog of custom GPT prompts
│   ├── next-dashboard  # Next.js financial dashboard UI & tests
│   ├── mpj.io          # Personal portfolio & website (Elm + JS)
│   ├── purr-spective   # Chrome extension for AI web credibility & fact checking
│   ├── telecal         # Next.js calendar booking application
│   ├── telecal-bot     # Telegram companion bot with iCal free-slot engine
│   ├── tma-trial       # Telegram Mini App trial (React + Vite)
│   └── webpigram       # Fullstack epigram platform (Docker / Fly.io)
│
├── libs/               # Reusable internal packages & utilities
│   ├── biggest-number  # Algorithmic string comparator utility
│   ├── ethereum-address-generator-js # BIP39 Web3 key & address utility
│   ├── address-book-snap # MetaMask Snap for address book management
│   ├── gas-fee-snap    # MetaMask Snap for gas fee estimation
│   └── gnosis-snap     # MetaMask Snap for Gnosis Safe
│
├── modules/            # External public repositories linked via Git Submodules
│   └── README.md       # Guide for adding and syncing standalone submodules
│
├── content/            # Writing, books, and educational content
│   ├── journey-to-personal-software  # Draft of free book on Personal Software
│   ├── codementor-guide              # Guides for freelance mentoring
│   └── devops-article-series         # Articles on DevOps practices
│
├── tools/              # Developer tooling, infrastructure, and API test suites
│   ├── midtrans-iris-collections     # Postman collection for Indonesian payout API
│   ├── reverse-proxy-demo            # Multi-service Nginx reverse proxy Docker setup
│   └── homebrew-bos-cli              # Homebrew tap formulae
│
├── archive/            # Historical workshops, tutorials, and course exercises
│   └── ... (50+ past learning projects: Spring, Ruby, Haskell, Android, Webpack, etc.)
│
└── bin/                # Monorepo migration and repository scripts
```

## Quick Start

### 1. Prerequisites
- **Node.js**: v20+
- **pnpm**: v10+
- **mise** or **asdf**: configured via `.tool-versions` / `mise.toml`

### 2. Clone with Submodules
```bash
git clone --recurse-submodules git@github.com:empeje/otwarte-system-oprogramowania.git
cd otwarte-system-oprogramowania
```

### 3. Install Dependencies
```bash
pnpm install
```

### 4. Common Commands
```bash
# Run tests across affected projects
pnpm test

# Build all affected projects
pnpm build

# Update all external git submodules
pnpm submodule:update
```

## License
ISC © [Abdurrachman Mappuji](https://github.com/empeje)
