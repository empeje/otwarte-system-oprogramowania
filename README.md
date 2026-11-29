# Otwarte System Oprogramowania (Open Software System)

> A personal polyglot monorepo and software workspace maintained by [@empeje](https://github.com/empeje).

## Active Focus Projects

| Project | Location | Type | Links / Description |
|---|---|---|---|
| **Custom GPTs** | [`apps/my-custom-gpts`](./apps/my-custom-gpts) | Next.js App | [Live Site](https://my-custom-gpts.vercel.app/) · Curated registry and documentation engine for specialized GPT prompts. |
| **Journey to Personal Software** | [`content/journey-to-personal-software`](./content/journey-to-personal-software) | Book Draft | [Live Course (LiaScript)](https://liascript.github.io/course/?https://raw.githubusercontent.com/empeje/otwarte-system-oprogramowania/master/content/journey-to-personal-software/README.md#1) · Free book exploring digital craftsmanship and personal software. |

### Incubator & Linked Submodules
- **[empeje.github.io](./modules/empeje.github.io)**: Personal portfolio and incubator homepage hosted on GitHub Pages ([Live Site](https://empeje.github.io)).
- **[Buccaneer System Design Camp](./modules/buccaneer-system-design-camp)**: System design curriculum, mental models ("The Code"), and hands-on labs ([GitHub](https://github.com/empeje/buccaneer-system-design-camp)).

*(For the complete repository architecture, candidate reusable libraries, and archived coursework, see [MONOREPO_AUDIT.md](./MONOREPO_AUDIT.md).)*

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
