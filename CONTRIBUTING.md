# Contributing

Start a focused branch from main. Describe the player-visible behavior and record how to reproduce it. Put Java extensions under scoring and plain JVM tests under tests. Prefer testing rules independently of Android.

Run `./scripts/check.sh --android`, review `git diff --cached` and open a pull request. Document any integrated Android checks separately. The repository allowlist keeps the local host out of Git. Avoid force-adding ignored files.

For a release, update the changelog and README together. Verify the version and increasing Android build code against the local signed build. Keep APKs and signatures in the private local archive. Tag only a reviewed extension revision after its tests pass.
