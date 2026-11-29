# External Modules (Git Submodules)

This directory is designated for external public repositories connected via **Git Submodules**.
Packages placed here retain their standalone GitHub presence (stars, issues, release tags) while being directly linked into this monorepo's `pnpm` and `nx` workspaces.

## Adding a New Submodule

To add an external repository as a submodule:

```bash
git submodule add -b main <git-repo-url> modules/<module-name>
```

Example:
```bash
git submodule add -b main git@github.com:empeje/my-public-library.git modules/my-public-library
```

## Updating Submodules

To update all submodules to their latest remote commits:

```bash
pnpm submodule:update
# or
git submodule update --remote --merge
```

## Cloning for Development

When cloning this monorepo on a new machine:

```bash
git clone --recurse-submodules <monorepo-url>
```
