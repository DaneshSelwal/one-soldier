# Verification

Run `./scripts/check.sh --android` on JDK 17 with Android SDK Platform 35. Both tests throw on failure and return a nonzero exit code. The Android step compiles all Java extensions against android.jar.

| Test | Expected result |
| --- | --- |
| RunScoreTest | Empty waves score zero. Seven aircraft followed by two waves stay at 700. A fresh run starts at zero. |
| VitalityTest | Surplus health absorbs damage, overlapping smoke respects the cooldown, and rescue cannot revive a finished run. |

## Integrated Android checks

Use a local emulator or a test device with a permitted host build. Record the version, dimensions, theme and result.

- Open each main button and verify its action and hit area. Check labels at small and large densities.
- Start a run on every theme. Inspect steep slopes, trenches, trees and building edges. Confirm movement still follows the visible terrain.
- Switch to Random, start consecutive runs and check the background and aircraft change together.
- Rescue at full health, take damage and check the reserve. Pause during smoke and verify timers stop.
- Complete a wave, switch difficulty and restart. Check that wave completion preserves the total and that bests stay separate.

CI cannot verify the host callbacks, rendering, device input, audio or saved preferences. Keep raw device captures and logs outside Git. Review emulator screenshots for private information before adding selected images to the versioned documentation gallery.
