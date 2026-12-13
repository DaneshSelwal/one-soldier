# One Soldier

[![Extension checks](https://github.com/DaneshSelwal/one-soldier/actions/workflows/checks.yml/badge.svg)](https://github.com/DaneshSelwal/one-soldier/actions/workflows/checks.yml)

One Soldier is a personal Android modification of [Air Attack (Ad) by Four Pixels Games](https://play.google.com/store/apps/details?id=dk.logisoft.airattack). Danesh Selwal maintains this collection of Java extensions for the game.

**Current development version · 4.71.0 · Android build 256**

This repository contains the extensions, their tests and engineering notes. The host game, integration files, artwork, fonts, APKs and signing material are excluded. A checkout can run the rules tests and compile the Android code. Building a playable app requires the separate local host project.

## What changes in the game

- Earn 100 points per aircraft. Personal bests are stored locally by difficulty. Waves award zero points.
- Start at 100 health. Rescuing a soldier adds 20, including any reserve above 100.
- Choose Moon, Lava, Snow, Desert or Moonlight. Random rotates the theme between runs.
- A brighter terrain edge separates the playable surface from distant scenery. The four main buttons have distinct icons and text labels.

## Verify a checkout

Install JDK 17 and run the rules tests from the repository root.

```sh
./scripts/check.sh
```

To compile all extensions as well, install Android SDK Platform 35 and set `ANDROID_HOME` to the SDK directory.

```sh
./scripts/check.sh --android
```

The checks compile Java 8 bytecode in a temporary directory. They require no phone, game installation or signing key. GitHub Actions runs the Android check on pushes to main and pull requests.

## Project guide

| Document | Contents |
| --- | --- |
| [Architecture](docs/architecture.md) | Host boundary, saved data, rendering and lifecycle |
| [Verification](docs/verification.md) | Automated coverage and Android test plan |
| [Changelog](CHANGELOG.md) | Version history and behavior changes |
| [Contributing](CONTRIBUTING.md) | Review and release process |
| [Credits](CREDITS.md) | Original developer, modification authorship and rights |
| [Security](SECURITY.md) | Private reports and sensitive files |
