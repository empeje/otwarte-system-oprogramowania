# Otwarte System Oprogramowania (Open Software System)

> A personal polyglot monorepo and software workspace maintained by [@empeje](https://github.com/empeje).

---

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

### 3. Install & Run
```bash
# Install workspace dependencies
pnpm install

# Test affected packages
pnpm test

# Build affected packages
pnpm build

# Pull latest commits for all git submodules
pnpm submodule:update
```

## License
ISC © [Abdurrachman Mappuji](https://github.com/empeje)
