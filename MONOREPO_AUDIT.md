# Monorepo Audit: Reusable Libraries & Modernization Plan

> **Date:** November 2026  
> **Repository:** `otwarte-system-oprogramowania`  
> **Status:** Discovery & Planning (Saved for future action)

---

## 1. Candidate Reusable Libraries & Modules

A list of valuable logic, modules, and templates discovered across the 57 packages in this monorepo that can be extracted, standardized, and reused.

| # | Candidate / Library Name | Source Location | Description & Reusability | Target Format |
|---|-------------------------|-----------------|---------------------------|---------------|
| 1 | **`iCal & Free-Slot Engine`** | `packages/telecal-bot` (`iCalManager.js`), `packages/telecal` | Fetches remote iCal calendars, parses date ranges, and calculates free slot intervals (`generateFreeSlots`). Standalone calendar engine for bots & booking widgets. | Internal TS/JS Library (`@empeje/ical-slots`) |
| 2 | **`Prompt Template Registry & Generator`** | `packages/my-custom-gpts` | Standardized prompt storage (`prompts/*.txt`), metadata index (`manifest.json`), and generator scripts to publish prompt catalogues. | Shared Prompt Kit / CLI Generator |
| 3 | **`AI Web Credibility / Sidebar Scaffold`** | `packages/purr-spective` | Manifest V3 Chrome extension architecture with sidebar injection, background workers, message passing, and LLM page analysis pipeline. | Extension Boilerplate / Starter Kit |
| 4 | **`Dashboard UI Kit & Types`** | `packages/next-dashboard` | Modern Next.js + Tailwind UI components, TypeScript types, and Jest test patterns. | Shared UI Component Library |
| 5 | **`Ethereum Keypair & Address Generator`** | `packages/ethereum-address-generator-js` | BIP39 mnemonic seed generation, key derivation, and checksummed address formatting. Modernizable with `viem` / `@noble/curves`. | Micro-utility package (`@empeje/crypto-keys`) |
| 6 | **`MetaMask Snaps Framework Kit`** | `packages/address-book-snap`, `packages/gas-fee-snap`, `packages/gnosis-snap` | Snap lifecycle management, custom UI dialogs, background RPC routing, and Snap unit test patterns. | Snap Starter Template / `@empeje/snap-kit` |
| 7 | **`Midtrans Iris Payout API Test Suite`** | `packages/midtrans-iris-collections` | Postman collections and environment with pre/post-request scripts for testing and chaining Indonesian disbursement APIs. | API Test Suite / Typed TS Client |
| 8 | **`Multi-Service Nginx Reverse Proxy Blueprint`** | `packages/reverse-proxy-demo` | Docker Compose + Nginx multi-service reverse proxy (`conf.d`, upstream definitions) for orchestrating polyglot apps locally. | Shared Dev Infrastructure Template |
| 9 | **`Biggest Number Concatenation Sort`** | `packages/biggest-number` | Custom string comparator algorithm for largest integer arrangement from array values. | Micro-utility package |
| 10 | **`Polyglot TDD Problem Harness`** | `packages/tdd-playground` | Shared algorithm problem specs with multi-language test runners across Python, Ruby, JavaScript, and Common Lisp. | Kata / Benchmarking Harness |

---

## 2. Monorepo Modernization Roadmap

The monorepo was assembled by migrating 50+ individual repositories via `git-filter-repo`. To transform it from a flat historical archive into an efficient polyglot monorepo, the following steps are recommended:

### Phase A: Repository Taxonomy & Directory Organization
Group the flat `packages/*` structure by project lifecycle and domain:

- **`apps/`**: Active deployable applications
  - `telecal` (Next.js appointment app)
  - `my-custom-gpts` (Next.js GPT directory)
  - `webpigram` (Fly.io fullstack app)
  - `mpj.io` (Personal website)
  - `purr-spective` (Chrome extension)
- **`libs/`**: Extracted shared libraries (e.g., `ical-slots`, `ui-kit`, `snap-kit`)
- **`content/`**: Writing, books, and courses
  - `journey-to-personal-software`
  - `codementor-guide`
  - `devops-article-series`
- **`tools/`**: Developer tooling, API test suites, and migration utilities
  - `midtrans-iris-collections`
  - `reverse-proxy-demo`
  - `bin/` migration scripts
- **`archive/`**: Historical workshops, tutorials, and course labs
  - `fem-layout`, `adopt-me`, `elm-0.19-workshop`, `webpack-workshop-2018`, `gatsby-intro`, `gatsby-intermediate`, `spring-in-5-steps`, `harvardx-data-science`, `cryptopals`, etc.

### Phase B: Package Management & Dependency Hygiene
1. **Remove Obsolete Root Dependencies:**
   - Clean up conflicting packages from root `package.json` (`@nrwl/linter`, `cpx`, `jshint`, `onchange`, `uglify-js`).
2. **Leverage pnpm Catalogs:**
   - Use `pnpm` catalogs in `pnpm-workspace.yaml` to define single source of truth for React, TypeScript, Next.js, and Vitest versions across all workspace packages.
3. **Eliminate Nested Workspace Configurations:**
   - Remove redundant nested `nx.json` and `pnpm-workspace.yaml` inside `packages/tdd-playground`.

### Phase C: Nx Workspace & Build Graph
1. **Standardize Target Defaults:**
   - Configure `nx.json` with target defaults for `build`, `test`, and `lint` with proper input/output caching.
2. **Fix Project Graph:**
   - Re-sync `pnpm-lock.yaml` and `.modules.yaml` so `nx show projects` and `nx graph` operate cleanly.
3. **Adopt Nx Affected:**
   - Only build/test packages modified in a given commit or pull request.

### Phase D: Polyglot Environment Standardization
1. **Multi-Runtime Tool Versions:**
   - Add a root `.tool-versions` or `mise.toml` pinning versions for Node.js (20+), Python (3.11+), Ruby (3.2+), and Java (OpenJDK 21).
2. **Python Modernization:**
   - Migrate Python packages from loose `requirements.txt` to `uv` and `pyproject.toml`.

### Phase E: GitHub Actions CI/CD Modernization
1. **Replace Placeholders:**
   - Replace the `echo "Do nothing for now"` test step in `.github/workflows/monorepo-ci.yml`.
2. **Selective Execution:**
   - Remove unconditional installation of legacy Android SDK 25 unless running mobile builds.
   - Use path filters or `nx affected` to run jobs only for touched stacks (e.g., Node tests only run if TS/JS files changed; Python tests only run if Python files changed).

---

## 3. Hybrid Monorepo Strategy: Integrating External Repos with Git Submodules

For public or standalone repositories that need to remain independent on GitHub (retaining their own stars, release cycles, issues, and contributor base), a **Hybrid Monorepo** approach using Git Submodules is recommended.

### Target Directory Layout
```text
otwarte-system-oprogramowania/
├── apps/               # Inlined active applications
├── libs/               # Inlined shared libraries
├── content/            # Inlined writing & documentation
├── archive/            # Inlined historical coursework
│
├── modules/            # <--- Dedicated location for git submodules
│   ├── my-public-gem/          # Submodule (git@github.com:empeje/my-public-gem.git)
│   ├── open-source-sdk/        # Submodule (git@github.com:empeje/open-source-sdk.git)
│   └── public-tool/            # Submodule (git@github.com:empeje/public-tool.git)
│
├── .gitmodules         # Defines submodule paths and branch tracking
├── pnpm-workspace.yaml # Includes "modules/*"
└── nx.json             # Automatically indexes "modules/*"
```

### Workspace Integration (pnpm + Nx)
1. **pnpm Workspace Linking:**
   ```yaml
   # pnpm-workspace.yaml
   packages:
     - "apps/*"
     - "libs/*"
     - "modules/*"       # pnpm links dependencies across submodules seamlessly
   ```
   Internal apps in `apps/*` can consume libraries inside `modules/*` directly through workspace symlinking without publishing to npm.

2. **Nx Build Graph & Task Execution:**
   Nx automatically detects packages in `modules/*`. Commands like `nx run-many -t test` and `nx affected` operate uniformly across both inlined packages and submodules.

### Operational Workflow
1. **Tracking Upstream Branches:**
   Configure `.gitmodules` to track `main` or `master` branches:
   ```ini
   [submodule "modules/my-public-gem"]
       path = modules/my-public-gem
       url = git@github.com:empeje/my-public-gem.git
       branch = main
   ```
2. **Updating Submodules:**
   ```bash
   git submodule update --remote --merge
   ```
3. **Cloning & CI:**
   - Local: `git clone --recurse-submodules <repo-url>`
   - CI (`.github/workflows/monorepo-ci.yml`):
     ```yaml
     - uses: actions/checkout@v4
       with:
         submodules: recursive
     ```

### Comparison Matrix: Inlined vs. Git Submodule

| Criterion | Inlined (`apps/*`, `libs/*`) | Git Submodule (`modules/*`) |
|---|---|---|
| **Best suited for** | Private, tightly-coupled, or archived code | Active standalone open-source repos, published gems/npm pkgs |
| **Commit history** | Unified single commit across all projects | Two-step (commit in submodule, then lock SHA in parent) |
| **GitHub presence** | Lives exclusively inside this monorepo | Retains standalone GitHub repo, stars, issues, releases |
| **CI complexity** | Simple standard checkout | Requires `submodules: recursive` (and PAT if private) |

