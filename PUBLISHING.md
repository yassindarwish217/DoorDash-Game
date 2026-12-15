# Publishing checklist

Doorway Derby is ready to publish locally, but nothing has been pushed, released or shared. These steps are for the owner.

## Decide first

1. **License.** Add a `LICENSE` file (for example MIT or Apache 2.0). Without one, default copyright applies and others may not reuse the code. Check that the license you choose is compatible with the terms under which the art in `assets/factory` was generated.
2. **Name.** Done: the game is called Doorway Derby. The GitHub repository can be renamed to match before the first push (Settings → General → Repository name); the clone URL in the README then needs the same change.

## Publish the repository

1. Review the local commits on `codex/doordash-overhaul`, then merge or open a pull request into `main` yourself.
2. Push. GitHub Actions ([build.yml](.github/workflows/build.yml)) will run the tests on Java 17 and 21 and a headless simulation. Its first remote run has not happened yet.
3. Suggested description: *A JavaFX race board game with three modes, fair Easy/Medium/Hard computer opponents, a deterministic engine, a headless balance simulator and 450 tests.*
4. Suggested topics: `java`, `javafx`, `maven`, `board-game`, `game-ai`, `monte-carlo`, `simulation`, `jpackage`.

## Optional: a downloadable release

1. On a Mac: `bash packaging/package.sh dmg` produces `target/dist/Doorway Derby-1.0.0.dmg`.
2. Build Windows and Linux packages on those systems ([release guide](docs/release/README.md)) and test them before listing them.
3. Attach the files to a GitHub release. The macOS app is unsigned, so say in the notes that first launch needs Control-click → Open, or sign and notarize it with an Apple Developer account.

Never commit `target/`, `~/.doorwayderby` profiles, `MASTER_GOAL.md` or the files under `output/`; `.gitignore` already excludes them.
