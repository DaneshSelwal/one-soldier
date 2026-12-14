# One Soldier

[![Extension checks](https://github.com/DaneshSelwal/one-soldier/actions/workflows/checks.yml/badge.svg)](https://github.com/DaneshSelwal/one-soldier/actions/workflows/checks.yml)

**Android · v4.72.0 · Build 257**  ·  [Screenshots](#screenshots)  ·  [Changelog](CHANGELOG.md)  ·  [Credits](CREDITS.md)

[![Moonlight gameplay with a jet above purple hills and a highlighted ridge](docs/screenshots/4.71.0/moonlight.png)](docs/screenshots/4.71.0/moonlight.png)

*Moonlight · A bright ridge marks the playable ground against the distant hills.*

One Soldier is Danesh Selwal’s personal Android modification of [Air Attack (Ad) by Four Pixels Games](https://play.google.com/store/apps/details?id=dk.logisoft.airattack).

## Screenshots

Select any screenshot to open the full 2400 × 1080 capture from the Android emulator.

| Lava | Snow |
| :---: | :---: |
| [![Lava terrain against a glowing volcano and orange sky](docs/screenshots/4.71.0/lava.png)](docs/screenshots/4.71.0/lava.png) | [![Snow terrain with a helicopter over icy mountain peaks](docs/screenshots/4.71.0/snow.png)](docs/screenshots/4.71.0/snow.png) |
| **Moon** | **Desert** |
| [![Moon terrain with a spacecraft and Earth above the horizon](docs/screenshots/4.71.0/moon.png)](docs/screenshots/4.71.0/moon.png) | [![Desert gameplay above sandstone cliffs and sunlit dunes](docs/screenshots/4.71.0/desert.png)](docs/screenshots/4.71.0/desert.png) |

<details>
<summary><strong>Home menu and theme selector</strong></summary>

[![Home screen with the theme selector and Play, Controls, Settings and Close buttons](docs/screenshots/4.72.0/menu.png)](docs/screenshots/4.72.0/menu.png)

</details>

## Controls and survival tips

Open **Controls** from the main menu. Each page shows where to touch or swipe. Select a thumbnail to see the full gesture.

| [Move](docs/screenshots/4.72.0/move.png) | [Jump](docs/screenshots/4.72.0/jump.png) |
| :---: | :---: |
| [![Hold beside the soldier](docs/screenshots/4.72.0/move.png)](docs/screenshots/4.72.0/move.png) | [![Swipe up to jump](docs/screenshots/4.72.0/jump.png)](docs/screenshots/4.72.0/jump.png) |
| **Fire** | **Dig** |
| [![Tap ahead of an aircraft](docs/screenshots/4.72.0/fire.png)](docs/screenshots/4.72.0/fire.png) | [![Hold the soldier and drag through the ground](docs/screenshots/4.72.0/dig.png)](docs/screenshots/4.72.0/dig.png) |

[![Survival tips for scoring, pilot rescues and smoke](docs/screenshots/4.72.0/tips.png)](docs/screenshots/4.72.0/tips.png)

## What changes in the game

- Earn 100 points per aircraft. Personal bests are stored locally by difficulty. Waves award zero points.
- Start at 100 health. Rescuing a soldier adds 20, including any reserve above 100.
- Choose Moon, Lava, Snow, Desert or Moonlight. Random rotates the theme between runs.
- A brighter terrain edge separates the playable surface from distant scenery. The four main buttons have distinct icons and text labels.

## Verify a checkout

This repository contains the Java extensions, tests, documentation and selected screenshots. Building a playable APK requires the separate local host project. Host code, standalone game assets and signing material are excluded.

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
