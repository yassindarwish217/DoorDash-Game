# Doorway Derby progress • 15 December 2026

**Doorway Derby Git workflow** · Commit each verified goal separately on `codex/doordash-overhaul`. Keep changes local and never push without explicit permission. This standing instruction supersedes the earlier no-commit default. Historical Git notes below describe each goal before its commit.

Goal 01 starting state. No previous progress file. main at aafa5b08990dd978252702cd1b0349a725ce3448, tracking origin/main. No tracked edits or staged changes. Untracked MASTER_GOAL.md and both output/pdf files preserved. No changes to Git configuration or history.

- [x] Inspect documents, history, all 35 Java files, CSV, build, workflow, docs and prior screenshot. Read full master brief.
- [x] Restore baseline/start.tar.gz to scratch and check raw/original.sha256. Maven clean verify succeeded there (baseline/raw/build.txt).
- [x] Measure coverage, two 1,000-game cohorts at 60/100/200/500 completed individual turns, reproduce defects, exercise desktop and inspect captures.
- [x] Map requirements, record limitations and verify original files again.

## Evidence log

- Read-only inventory via `git status --short --branch -uall`, `git ls-files`, `git log --oneline` (43 commits in baseline/raw/history.txt), `git rev-parse HEAD`. Latest two changes introduced Maven/tests and then CPU/keyboard. Ignored target and three .DS_Store files left alone. Snapshot covers 45 tracked and three untracked project files, excluding Git internals, build output and OS metadata. Allowlist and credential-pattern review found no apparent secrets.
- Plain UTF-8 and ZIP text inspected for invisible controls and hidden markup. PDF checked with Poppler thumbnails and pypdf extraction, matrices, font sizes, operators, catalog and link annotations. No suspicious concealed instructions detected. Thumbnail and origin checks cannot exclude every low-contrast glyph, clipping or steganography. Reported before relying on brief. Only visible project requirements and explicit user scope apply.
- Used installed Maven 3.9.12 and copied dependency cache in /tmp/dd01audit. No Maven on PATH initially. Scratch build passed. CPU model query denied in sandbox. Maven Central DNS initially unavailable, retried with network access for JaCoCo only. See [commands](baseline/REPRODUCE.md), [build](baseline/verification.txt), [coverage](baseline/raw/jacoco.csv). Four JUnit cases passed. Engine 207/460 lines, UI 0/584. Java 17 release compilation on JDK 25, no Java 17 runtime or remote CI run.
- Local matches in `baseline/raw/matches.csv` use original unseeded Game.playTurn, serial games, alternating sides and separate random samples. [Replay](baseline/raw/replay.txt) matched 2,000 rows. CPU finishes 15/59/149/293 vs roll 9/37/136/291. Reported exact counts unconfirmed. [Probes](baseline/raw/probes.txt) reproduced payment, collision, isolation and action defects. Keep those defects until separately authorized.
- Desktop diagnostic compiled outside Maven after correcting Scene lookup to root lookup. It launches Main and captures JavaFX scenes. Visual and timing evidence is separate from JUnit coverage and headless balance samples.

## Requirement register

Each row covers every item in the indicated inclusive lines of the original local `MASTER_GOAL.md`, including sublists. Shared checks apply at each relevant milestone. Unchecked work remains unimplemented or unverified. At each authorized start recheck Git, read this log, set measurable acceptance cases and record commands, environment, artifacts, decisions, failures and blockers. Verify and fix in-scope regressions before closing. Stop after the selected goal.

| Goal / brief lines | Acceptance method and evidence |
|---|---|
| 01 · 128–199, 930–1156 baseline | Restore and hash compare, source and rule map, verify current tests and coverage, two 1,000-match runs with four checkpoints and named winners, targeted probes, desktop captures and timings. See baseline. |
| 02 · 200–224 | Test actor, phases, duplicate power/roll, frozen/skip, illegal retries, terminal state and rematch. Check all 100 coordinates both ways, collisions, modifiers, transport, overshoot and finish reachability. |
| 02 · 225–275 | Ledger tests for gains, caps, losses, payments, theft, shields and bonuses. Assert atomic invalid moves, occupancy, ordered bounded effects for every cell and card, rarity/refill, role restoration and durations. Interleave games, compare deterministic headless traces and structured events, then compare restored traces in 09. |
| 02 onward · 870–929 | Review engine authority and JavaFX boundary, dependency graph, OOP responsibilities, state/actions/abilities/events, AI, presentation, storage, configuration and assets. Inspect duplication, constants, styling, static state, naming, API docs, logging, errors, dependencies/licenses and CSV validation. Require focused tests for each boundary. |
| 03 · 276–361 | Preserve two roles, dice, 100 cells, energy, doors, cards, powers and earned victory. Compare price/target variants against 500/1,000. Test natural endgames, comebacks, class counters and passive/active descriptions for speed, generation, flexibility and theft. Verify identities in 05 and choices in 08. |
| 03, 04, 08, 10 · 930–995 | Build configurable seeded headless matrix across matchups, starting sides, seat swaps, strategies and modes. Replay seeds, flag invalid/long games, export raw and human reports. At 10 run ≥10,000 representative games. Report completion, mean/median/p95/max, class/team/matchup and seat rates, energy curves, powers, card impact, difficulty, stalls and anomalies. Target ≥99% Classic by 150 individual turns, classes generally 40–60%, teams near half, controlled seat bias, all classes viable and Hard stronger. Publish methodology locally with deviations, no forced wins or selective samples. |
| 04 · 704–758, 362–393 | Independent strategy tests for legal approachable Easy, position/energy/class/opponent-aware Medium and probability, threats, expected value, resource and lookahead-aware Hard. Audit visible inputs and identical rules/RNG access. Bound latency and compare paired wins by level again after 08. |
| 05 · 81–127, 317–361, 432–492 | Review ≥8 original named silhouettes across teams/classes, portraits, industrial world, doors, machinery, lighting, signage, effects, palette, typography, spacing, icons and reusable JavaFX components. Inventory sources/licenses, reject copied or placeholder assets and check every visual anti-pattern. |
| 06 · 493–624 | Navigate branded menu, setup and comparison cards. Screenshot every listed field on board, path, cell info, tokens, doors, start/finish, both player panels, action states, expandable history, pause and results. Verify reasons for disabled actions, rematch and navigation. Complete mode and persistence routes in 08–09. |
| 07 · 625–703 | Match ordered events to captures for every transition, control, die, movement step, cell, status, energy, card, swap, turn and celebration. Stress input locks, speed, skip and reduced motion, compare final state. Listen to menu/game music and each cue, check rights, master/music/effects/mute, silent play and persisted settings with 09. |
| 08 · 317–431, 493–624 | Evaluate tactical options and document chosen subset. Compare decisions and counterplay with new players. Inspect, compare, choose or randomize characters. Exercise shared Classic, Strategy with card/resource choices and timed Quick (~3–5 min) across local and CPU setups, teams and difficulties. |
| 09 · 759–838, 493–624 | Walk all guided topics, skip/replay, legend, hints, shortcuts and mode help. Round-trip all settings, match fields incl. deck/RNG, history, listed stats and achievements offline. Check missing, corrupt and incompatible files, restart and continue. |
| 10 · 996–1055 | Trace every listed rule and bug to JUnit cases including boundary, interaction, parameterized, seeded invariant, full match, AI, mode, resource/invalid CSV, save and JavaFX smoke tests. Preserve valid tests or document changed rules. Run Maven verify and inspect Actions. Target ≥85% meaningful engine and AI line coverage. |
| 10–11 · 1056–1086 | Profile frame pacing (60 FPS where supported), latency, loads, allocations, heap, nodes, listeners and timelines across repeated navigation and rematches. Test cancellation, stale callbacks, recovery and FX thread responsiveness. |
| 05–11 · 839–869, 1087–1156 | Inspect actual menu, mode, roster, tutorial, fresh/mid/crowded, reveal/power, pause, settings, stats, achievements and end scenes. Check all listed visual faults at 1280×720, 1366×768, 1440×900, 1920×1080, resize/fullscreen/HiDPI, focus, keyboard, contrast, noncolor cues and motion/audio controls. Log ≥3 capture–critique–fix–recapture passes. Complete all modes human/CPU, stress invalid and repeated inputs, restart/rematch and save recovery. |
| 12 · 1157–1231 | Clean checkout wrapper/build/test/run/resource and ignore checks, Java requirements, CI evidence, macOS jpackage icon and launch, Windows/Linux native instructions with verified scope. Review branded README, real screenshots/demo where practical, rules, controls, features, stack, results, credits and authorship. Validate architecture/UML/flow, AI, balance comparisons, decisions, limits and extensions. |
| 12 · 1373–1440 | Independently cross-check every definition-of-done item with artifacts. Resolve critical defects and record remaining blockers and attempts. Deliver all 17 report items including before/after visuals and numbers, commands, package path, interview explanation, three truthful CV bullets and proposed commits only. |
| All · 1–127, 1232–1372, 1441–end | Retain native Java/JavaFX/Maven and practical 17 compatibility, recognizable game, original design and interview-ready engineering. Review with engineering, design, QA, novice, experienced, recruiter and interviewer perspectives. Preserve work, stay local, no paid services, destructive operations, remote changes or publication. Follow the current local commit instruction above. Explicit goal boundaries override automatic continuation. |

## Milestone checklist and closeout

- [x] 01 Audit, reproducible baseline and prioritized [findings](baseline/README.md)
- [x] 02 Engine correctness and isolation
- [x] 03 Balance and deterministic simulation ([results](balance/README.md))
- [x] 04 Fair AI and difficulty ([results](ai/README.md))
- [x] 05 Original artwork and components
- [x] 06 Responsive UI and board
- [x] 07 Animation and audio
- [x] 08 Modes, choices and roster
- [x] 09 Tutorial, saves, statistics, achievements and settings
- [x] 10 Testing, final balance and profiling ([results](quality/README.md))
- [x] 11 Playtesting and visual refinement ([report](playtest/README.md))
- [x] 12 Packaging, portfolio documentation and independent final review ([release](release/README.md))

Goal 01 closed locally. Desktop captured 16 scenes in baseline/screens. Both modes reached game over via JavaFX controls. Startup to showing stage 456 ms from driver, local roll median 6.35 ms and CPU-mode human median 9.33 ms. See [trace](baseline/raw/desktop.txt) for native warnings and timings. UI sessions selected for MultiTasker presence only. Forced 720-height check clipped history. No human, FPS, leak or full display matrix claims. Missing future screens, unseeded RNG and unavailable original run details are recorded limitations.

Ran `CACHE=/tmp/dd01audit/cache bash docs/baseline/tools/check.sh` for independent restore and recheck. Both Maven passes, probe diff, archived replay and fresh replay passed. [Recheck](baseline/raw/recheck/summary.txt) retained separately. No diagnostic regression outstanding. Both Git diffs empty, original 48 files matched hashes and HEAD unchanged. Changes confined to this file and baseline/. No game, test, asset or build edits. No Goal 02 work started.

## Goal 02 · 14 December 2026 · engine reliability

Authorized only Goal 02. Rechecked status and all 48 baseline hashes on main aafa5b0. No tracked changes, baseline and supplied files intact. No suspicious invisible controls or hidden markup in Markdown or zipped prompts. Master unchanged since full read in Goal 01. Revisited §§4–5, 18 and 20 and the ZIP's Goal 02 text. No guidance from concealed material.

- [x] Fail regression tests on untouched implementation before production edits.
- [x] One engine action boundary, structured events, no illegal mutation, isolated seeded games and repeatable restore.
- [x] Check 100 coordinates, exact energy, collisions, bounded effects, all cards, deck, turns, CSV errors and class paths.
- [x] Maven verify, coverage, headless full games, randomized invariants and trace equivalence, JavaFX smoke. Record decisions and remaining risks. Leave pricing, class tuning and strategy for later goals.

### Red to green

`mvn -B -o -Dmaven.repo.local=/tmp/dd01audit/cache test` on unchanged sources passed the four originals and failed all eight new cases ([red](engine/verification.txt), [initial fixtures](engine/RegressionTest.java.before)). Replaced mutable definitions with engine-owned Player state, instance deck/occupancy and copyable randomness. Migrated fixtures from unrestricted object replacement and exceptions to real actors and explicit rejections. Preserved original GameTest. Same Maven command with `clean test` now passes 12/12 ([green](engine/verification.txt)). Thresholds and CPU spending unchanged. A collision consumes a legal roll with no landing effects. Malformed commands and wrong-turn input cannot consume RNG.

### Goal 02 closeout

- [Rules, changed contracts and exact reproduction steps](engine/README.md). Commands bind actor and turn. A rejected command leaves all state intact. A legal collision consumes one turn with no landing effects. Transport chains resolve through the destination, swaps/resets only relocate, and overshoots stop at 99 with a new lap available if underfunded. Gain bonuses apply to door generation only. Prices remain 500/1,000 and CPU threshold 1,500. UI instructions and the shield description in cards.csv reflect the implemented effects. No other CSV changes.
- Removed obsolete CanisterModifier, InvalidTurnException and OutOfEnergyException after migrating callers to Energy and Game.Rejection. Updated GameController and existing views for read-only Player state and engine events. All tests and production code compile with release 17. No POM or Actions edits.
- [Plain clean verify](engine/verification.txt), [JaCoCo verify](engine/verification.txt) and [Java 21 Surefire](engine/verification.txt) passed 69/69. Engine [coverage](engine/jacoco.csv) 500/513 lines and 261/284 branches. Corrected a zsh plugin-coordinate expansion during verification. The interleaving test initially requested a turn from a completed secondary game and correctly got Game over. Fixed the fixture to start an independent rematch after victory.
- Seeded CPU fixtures 5/17/33/26/203/28 completed naturally with all four classes represented. Repeated event traces and turn-20 restore matched exactly. Also checked independent games, mid-power snapshots and 32,000 randomized turns. No early finishes before 500 in that randomized sweep. It uses random optional purchases, distinct from the baseline CPU policy. Balance and longevity remain open for Goal 03. These are correctness fixtures, not balance estimates.
- Two real JavaFX smoke passes via [driver](engine/tools/Smoke.java). [Seed 5](engine/smoke-seed5.txt) finished without buying. [Seed 28](engine/smoke.txt) exercised double P (1,580 → 1,080 once), game over and rematch. Reviewed six [captures](engine/screens). JDK 25 JavaFX warnings, fixed layout, small labels, untested physical input, unavailable Java 17 runtime and unrun remote CI remain limitations. Snapshots are in memory only. No unresolved Goal 02 test blocker.
- Final git diff --check and git diff --cached --exit-code passed. HEAD remains aafa5b0, all changes local and unstaged. Goal 01 archive and supplied documents preserved. Stop after Goal 02. Goal 03 not started.

### Local Git checkpoints

The user authorized separate commits for verified goals after Goal 02. Goal 01 is e37aff9 on `codex/doordash-overhaul`. Verified the baseline script using both the private snapshot and a fallback from local Git history. The fallback checks the 45 original tracked files and replays fresh observations. Supplied prompts, private archive, full match tables and machine-specific logs remain local and ignored. Goal 02 follows in a separate commit. Future verified goals each get a separate local commit. Never push without explicit permission.

## Goal 03 · 14 December 2026 · balance and deterministic simulation

Authorized only Goal 03. Started from a clean `codex/doordash-overhaul` at 4b1eb37 (Goal 02) with e37aff9 (Goal 01) below it. Re-read MASTER_GOAL §§5–8 and 19–20, this log, docs/engine, docs/baseline and the ZIP's Goal 03 prompt. All were plain ASCII with no invisible controls, bidi characters or hidden markup; no concealed instructions found. The prompt's "do not stage or commit" line is superseded by the user's explicit one-commit authorization for this goal. `clean verify` passed 69/69 and the six Goal 02 seed fixtures still ended on turns 39/62/84/98/87/86 before any change.

- [x] Headless, configurable, reproducible simulator on the real engine: seeds, block counts, matrix and desktop-sampled designs, standard/mirrored/both rosters, paired seat swaps, five strategies, head-to-head runs, ruleset overrides and sweeps, turn cap. Exports `summary.json` and `report.md` (and an optional per-match CSV that stays out of Git). See `src/game/sim` and [balance/README.md](balance/README.md).
- [x] Every match is audited against an event ledger; invalid states, rejected strategy commands and unfinished games are reported. Unfinished games are never wins and stay in "of all" rates.
- [x] Baseline measured on the Goal 02 rules before any balance change: 10,800 matrix matches on seeds 1–300, 22.64% within 150 turns, 33.79% finished at 1,000, classes 16.6/82.3/46.3/9.4% (Dasher/Dynamo/MultiTasker/Schemer), 0 anomalies.
- [x] Root causes, controlled experiments and ablations recorded in [balance/README.md](balance/README.md).
- [x] Classic ruleset: finish recharge (150 per turn on cell 99), shared finish, brake choice, 350 power, 1,800 target, reset cards move back 30, retuned class numbers. The Goal 02 numbers remain available as `Rules.ORIGINAL`.
- [x] Fresh validation seeds 1,000,001–1,000,300 (never used for tuning): 99.99% within 150, median 62, p95 94, max 184, classes 54.1/50.4/46.9/49.5%, Scarer 51.9%, first seat 51.3%, 0 anomalies. Desktop-sampled 10,000 matches: 99.99%, classes 52.8/48.3/47.3/50.4%.
- [x] Deterministic reproduction: all 24 runs regenerated byte-identical, and a single-thread run matched the parallel run.
- [x] JavaFX smoke on the Classic rules through the real window.

### Rule and architecture changes

- `Rules` (immutable record, every number named and validated, `with(name, value)` for experiments), `Moves` (per-face move tables), `Content` (loaded CSVs, mirrored roster) and `MonsterClass`. Removed the price, target and class constants from `Constants`; the engine reads them from the game's ruleset. `Game(Role, seed)` and the desktop use Classic.
- A turn with a brake option has two phases: ROLL emits ROLL and CHOICE events and waits; MOVE or BRAKE finishes the turn. While a choice is pending only MOVE and BRAKE are accepted (`CHOICE_PENDING`); MOVE or BRAKE without a choice is `NO_CHOICE`. A snapshot taken mid-choice restores it. When only the brake stop is legal it is taken automatically.
- An underfunded player on 99 recharges instead of rolling, emits RECHARGE, uses no die and can win by it. A frozen player skips the recharge.
- `ComputerPolicy` chooses the better of move and brake by the visible value of each stop and buys a power when its estimated value covers the price (or with a winning surplus). Under Original it behaves exactly as the Goal 02 computer (`ComputerPolicy.original`).
- GUI: Move and Brake buttons (M/B) labelled with their destinations and highlighted on the board, the roll button becomes "Recharge +150" on the finish, the player panel shows the energy still needed, and the start screen rules are generated from `Rules.CLASSIC`. The computer submits one command per 650 ms step, so its brake choice is visible. The STARTOVER card text in cards.csv now says "slide back 30 cells". cells.csv and monsters.csv are unchanged.

### Tests

- `clean verify` with JaCoCo: 109 tests, 0 failures, errors or skips (69 existing + RulesTest 10 + ClassicRulesTest 18 + SimulatorTest 12). Engine coverage 693/717 lines (96.7%) and 430/483 branches (89.0%); simulator 679/718 lines (94.6%) and 520/633 branches (82.1%) ([jacoco.csv](balance/jacoco.csv)). JavaFX classes are covered by the smoke driver only.
- Existing tests were kept. ReplayTest, RegressionTest, BoardTest and EffectsTest now pass the ruleset explicitly: fixtures that pin Goal 02 numbers (the six seeded replays, regression prices, rewards and distances) use `Rules.ORIGINAL`, so their expected outcomes are unchanged; tests on rule-independent geometry pass the game's own rules. No assertion was weakened.
- New: Classic mechanics (recharge, win by recharge, frozen on finish, shared finish under Classic but not Original, two-phase choice with every rejection and snapshot mid-choice, auto-brake, boost charge spent on the chosen move, class tables and rewards, chain steal split, reset setback with occupancy), computer brake and purchase decisions, simulator schedule, desktop-sampled selection, byte-identical reports, unfinished games never counted, illegal strategy reported as an anomaly, a 240-game random-action fuzz under both rulesets (59,345 turns, 8,190 brake choices, ledger audit clean), Classic replay and mid-choice restore over 25 seeds, CLI output, a one-thread run identical to the parallel run, anomalous records excluded from every metric, and a Classic balance gate on a third seed range (≥99% within 150, every class 40–60%, team and seat within 6 points).

### Evidence

- [balance/README.md](balance/README.md) method, results, root causes, rule table, limitations and commands; [balance/results.txt](balance/results.txt) one line per run; [balance/runs](balance/runs) `summary.json` and `report.md` for all 24 runs; [balance/tools/run-experiments.sh](balance/tools/run-experiments.sh) regenerates them.
- [balance/tools/Smoke.java](balance/tools/Smoke.java) launched Main, played a computer turn, switched to local play and drove seed 1 to the computer-predicted result (Celia Mae on turn 86) with R/P/M/B accelerators: 59 choices, 4 purchases, 4 recharges, all four action buttons inside the 960-pixel window, game over and rematch ([log](balance/smoke.txt), [captures](balance/screens)). Six consecutive runs passed after the driver learned to settle a choice in the unseeded opening game (one earlier run timed out waiting for the computer while the human still had a choice pending; a driver bug, not a game bug). JDK 25 printed the same JavaFX native-access warnings as before.
- Local environment: macOS arm64, Temurin 25.0.2, release 17, Maven 3.9.12 offline cache, JavaFX 21.0.11.

### Independent review

A separate reviewer read the full diff, compiled Goal 02 from Git and compared it with `Rules.ORIGINAL` over 400 seeds (794,935 event lines, byte-identical), and fuzzed 6,000 random Classic games against the new rules. It found no engine rule errors. Fixed from its findings:
- A match stopped by an anomaly could still carry a winner and enter the metrics. Anomalous matches now have no winner, are excluded from every metric and listed under abnormal outcomes, and the CLI exits with status 2 when any occur.
- The audit now checks that MOVE and BRAKE follow the announced route and that every recharge adds exactly the rule amount to the mover on cell 99.
- A choice is now offered whenever the two routes differ, not only when their final cells differ (latent with the current board; results unchanged).
- The roll button no longer says "Recharge" for a player frozen on 99. Docs and Javadoc corrected.
After the fixes all 24 runs were regenerated with the same results table and again reproduced byte for byte.

### Limitations and unmet items

- Scarer team 51.9% from the board's door totals (2,725 vs 2,425); cells.csv unchanged. First seat 51.3%.
- Dasher spends about 10 turns recharging at the finish; with no-brake strategies Dasher wins about 75%. EAGER play on both seats almost never finishes. Results describe the computer strategies, not human players.
- 1 of 10,800 fresh matrix matches exceeded 150 turns (184).
- A player on 99 may still buy a movement power that cannot help while recharging (the computer never does); the GUI does not warn. The STARTOVER card text describes the Classic 30-cell setback and is not adjusted for the Original ruleset or `--set resetSetback` variants.
- The Goal 02 driver `docs/engine/tools/Smoke.java` targets the Goal 02 revision (4b1eb37) and no longer compiles against the Classic constants; the Goal 03 driver replaces it.
- No Java 17 runtime, remote CI or human playtest in this goal. Difficulty levels (Goal 04), artwork (05) and UI redesign (06) were not started.

## Goal 04 · 14–15 December 2026 · fair computer rival

Authorized only Goal 04. Started from a clean `codex/doordash-overhaul` at 2c214af (Goal 03), with 4b1eb37, e37aff9 and aafa5b0 below it. I read the private Goal 04 text prompt (kept outside the repository), MASTER_GOAL §§8, 14 and 19–21, this log, output/handoff/START-HERE.md and docs/balance/README.md. The prompt is plain ASCII. The Markdown files contain only ordinary typographic characters (dashes, middle dots, ×, ≥, §, arrows). There are no invisible controls, bidi characters or hidden comments, and no concealed instructions. The prompt's "do not stage or commit" line is superseded by the user's one-commit-per-goal authorization. Before any change, `clean verify` passed 109/109.

- [x] Three independent strategies in `src/game/ai` (no JavaFX): Easy (readable rules with slips), Medium (a deterministic race-model evaluation), and Hard (paired Monte Carlo lookahead over planning copies with a significance gate). Algorithms, evaluation terms and tradeoffs are in [ai/README.md](ai/README.md).
- [x] Same legal actions and the same visible information as a human. `Game.planningCopy(seed)` keeps every visible fact and replaces the future dice, the undrawn card order and the reported seed. Players only think on that copy and answer with ordinary commands.
- [x] Strategy interface for later modes (`ComputerPlayer.prepare` → `Decision`). Each player has its own seeded `SplittableRandom` decision stream and a deterministic work budget (`Budget`), plus a desktop time limit, cancellation and a legal fallback.
- [x] Desktop: a minimal difficulty selector (default Medium), thinking on a background daemon thread, and stale answers discarded after a restart, rematch or return to the menu. Simulator: `--strategy/--versus EASY|MEDIUM|HARD`, Wilson intervals and team, class, seat and pair splits in head-to-head reports, and `DecisionTiming` for latency.
- [x] Tests for legal actions, immediate wins, threats, saving versus spending, uncertainty, hidden information, determinism, cancellation, time limits and stale preparation. Paired matches across classes and teams with swapped seats on common fresh seeds.

### Results (fresh seeds 1,000,001+, never used for tuning)

- Medium beats Easy 74.0% (95% CI 72.0–75.8). Hard beats Medium 55.7% (53.5–57.9) and Easy 80.1% (78.2–81.7), each over 2,000 paired matches. In the 3,600-match class matrix with both rosters, Hard beats Medium 56.6% (55.0–58.2), and does so on each team, from each seat and as each class (Schemer 52.8%, 48.8–56.8). Against the Goal 03 CPU: Easy 28.2%, Medium 57.5% and Hard 61.2%. No anomalies and no unfinished matches across the 24,600 Goal 04 matches.
- Decision time on one thread: Easy and Medium take microseconds. Hard averages 12.5 ms (p95 41.8, p99 53.0, max 81 ms over 6,117 decisions). The 1.5 s desktop limit was never reached ([timing](ai/timing.txt)).
- Retuning: the first Hard (48 samples, take the better mean) lost to Medium 42.8% because of the winner's curse on near-tied options. A 3,000-future check showed Medium was right in 86 of 135 disagreements. I added a paired 2-standard-error gate and swept the budget on seeds 7–306: 48 → 52.7%, 160 → 53.3%, 400 → 57.5%, 800 → 57.4%. 400 was chosen.
- Balance shift: the Classic rules are unchanged, and every Goal 03 CPU run regenerates with identical numbers. Self-play with the new levels puts Dasher above the 40–60% target: Easy 76.3%, Medium 62.3%, Hard 64.2% (CPU 54.1%). Within 150 turns: Hard self-play 100%, Medium 99.14%, Easy 96.53%, Hard vs Medium 97.67%. Teams and seats stay within 49–51.5%. This is left to Goal 08 and Goal 10, not hidden by retuning here.

### Tests and evidence

- `clean verify` (with JaCoCo): 144 tests, 0 failures, errors or skips (109 existing + PlanningCopyTest 5 + ComputerPlayerTest 30). Coverage: `game.ai` 238/250 lines (95.2%), 205/217 branches (94.5%); engine 705/728 lines (96.8%), 436/489 branches (89.2%); sim 86.1% lines ([jacoco.csv](ai/jacoco.csv)). No existing test was changed.
- Determinism: a rerun of versus-MEDIUM-EASY and versus-HARD-MEDIUM gave byte-identical `summary.json` files. A Hard run with the common pool limited to one thread matched the parallel run.
- The Goal 03 experiment script was rerun in full. All 20 non-versus runs are byte-identical to the committed ones. The four versus runs changed only by the new head-to-head fields; every earlier value is identical. They and `balance/results.txt` (which now shows the intervals) were regenerated.
- JavaFX: [ai/tools/Smoke.java](ai/tools/Smoke.java) passed 3/3 ([log](ai/smoke.txt), [captures](ai/screens)). It covered the difficulty menu, locked input and a responsive JavaFX thread (17–19 ms probe) while Hard thinks, stale answers discarded after menu and restart, and a full match against Hard through game over and rematch.
- Commands: `sh docs/ai/tools/run-experiments.sh` (about 50 minutes on 10 cores), `java -cp target/classes game.sim.DecisionTiming 100 1000001`. Environment: macOS arm64, Temurin 25.0.2, release 17, Maven 3.9.12 offline cache, JavaFX 21.0.11.

### Limitations and unmet items

- Dasher dominates self-play with every new level, and Easy self-play and mixed Hard-vs-Medium play finish below 99% within 150 turns. Rules were not retuned in Goal 04.
- Hard's edge over Medium is about 6 points: it is significant, but the game is luck-heavy, and doubling the budget did not help.
- The Goal 03 smoke driver `docs/balance/tools/Smoke.java` targets 2c214af. It no longer compiles, because `GameController` now takes a `Difficulty`. The Goal 04 driver replaces it.
- There is no human playtest, Java 17 runtime or remote CI run. The full setup screen (Goal 06) and the comparison after modes (Goal 08) are not started. Goal 05 has not been started.

## Goal 05 · 15 December 2026 · monster factory

Started on clean `codex/doordash-overhaul` at 9c5b998. The selected Goal 05 text requires local, unstaged work. Checked the plain prompts and project Markdown for invisible controls and hidden markup, found no concealed messages, read the master brief and checked the Goal 04 handoff. Offline Maven 3.9.12 `verify` passed 144/144 before edits.

- [x] Replace the old cast and related location/card names. Keep class, energy and row order. Move the second Dasher and second Schemer to the opposite teams for four classes per side. This changes seeded games and expands the standard matrix from 9 to 16 pairs. Historical comparisons require their original CSVs.
- [x] Verify roster coverage and the existing balance gate. The first run exposed four historical replay failures as team assignments changed. Recreated the old distribution inside the Original replay fixture to retain all six winners and added a Classic test for all eight team/class picks. Updated the matrix size assertions for 16 pairs. `mvn -o verify` passed 145 cases. The CPU gate on 2,560 games completed 100% within 150 turns, no anomalies, decisive rates 53.9/50.3/47.6/48.2% in class order.
- [x] Integrate original art, shared components and a playable sample. The first JavaFX run on the 2× display passed through local victory on turn 45. Inspection of /tmp/dd05/pass1 revealed Modena covering the root background and class-specific fills winning over disabled styles. Moved the hall onto its own layer, increased disabled selector specificity and improved keyboard focus handling.
- [x] Inspect all eight at selection and board sizes, refine, relaunch, record evidence and usage. See the [inventory, rights, prompts, usage and reproduction guide](factory/README.md), [1× sheet](factory/screens/details.png) and [2× sheet](factory/screens/details-2x.png).
- [x] Verify local and computer games from the packaged JAR outside the project directory. Completed Goal 05 locally. The full responsive board and setup flow are separate milestones.

### Implementation and visual review

The factory scene uses the original hall painting, a readability overlay, foreground sparks and the illustrated logo. One transparent atlas supplies faces for the picker, both panels, the six stations and active chips. The on-screen sample uses the existing start, match and result flows. Player one can pick a class or keep Random, the other seat is drawn from the opposite team. The engine still handles game setup, costs, powers and movement. Maven packages the assets and run.sh includes the asset root.

After pass 1, relaunched and confirmed the hall and muted inactive controls. Pass 2 revealed cramped compact icons, a confusing spent-door cross, tiny shared tokens and a four-pixel compact layout overrun. Separated the random selector from team controls, corrected the cross, moved the icons right, enlarged shared tokens and tightened vertical gaps. On the next launch, a solo chip touched the number at cell 38. Shifted solo chips down and right and reduced their diameter by 2 px. Final scene captures show the number clear, including during a [movement choice](factory/screens/choice.png). The [compact board](factory/screens/laptop.png) uses 42 px cells and the larger sample 52 px. The [Scarer](factory/screens/scarer.png) and [Laugher](factory/screens/laugher.png) pickers use 88 px portraits. The smallest shared chips retain color and silhouette with less facial detail.

### Commands and outcomes

- On macOS arm64, Temurin 25.0.2 with release 17, JavaFX 21.0.11, Maven 3.9.12 from the local tools directory. Ran `mvn -B -o -Dmaven.repo.local=/tmp/dd01audit/cache clean verify` using the absolute Maven executable. 145 passed with zero failures, errors or skips. `jar tf target/doorway-derby-1.0.0-SNAPSHOT.jar` showed the three PNGs, CSS and three CSVs. `git diff --check` passed.
- Compiled [FactoryCheck](factory/tools/FactoryCheck.java) and the existing [Hard driver](ai/tools/Smoke.java) with `javac --release 17` and the three JavaFX mac-aarch64 modules. Ran both as in the guide with the built JAR on the classpath, driver classes in /tmp/dd05 and that scratch directory as the working directory. FactoryCheck passed all eight picks, local play, power and move choices, [victory](factory/screens/winner.png) on turn 45 for Flintzip against Tinkettle, seed 64, and rematch.
- Hard driver passed the difficulty selector, thinking lock, JavaFX response probe (10 ms), both abandoned-turn checks, keyboard play and rematch. Cragvolt won on turn 40 as the Hard computer, game seed 2024. JavaFX emitted a JDK 25 deprecation warning for Marlin’s internal Unsafe use.
- The display reported 2× output. Verified the actual 1160×660 menu, 1120×660 compact game and 1120×816 larger game. The four screen sizes were layout checks with a 60 px allowance for desktop chrome. 1280×720, 1366×768 and 1440×900 used compact, 1920×1080 used large. Compared 1× and 2× JavaFX snapshots on both light and dark backdrops. Physical checks used one Mac display. No Java 17 runtime, other OS, external CI or human playtest was available in this run. The CPU gate covers the existing reference strategy. Earlier difficulty measurements use the previous roster.
- Stopped at Goal 05 with unstaged changes on top of 9c5b998. The Goal 05 prompt governs this run over the earlier commit note.

## Goal 06 · 15 December 2026 · playable board

The user authorized the Goal 05 commit. Verified 145 tests, committed df55a27 on codex/doordash-overhaul and confirmed a clean tree. Checked the Goal 06 text, master brief, progress and factory guide for hidden markup and invisible controls. No concealed messages detected. The master brief read this session covers the UI, architecture and verification requirements. Goal 06 stays local and unstaged.

- [x] Branded navigation, Classic setup for both seats, instructions and credits.
- [x] Responsive board with direction, inspection, energy, statuses, choices, cards and event history.
- [x] Pause, restart, active time and measured results with rematch, setup and home.
- [x] Verify local and CPU games, resize, focus, fullscreen, display scale and visual pass 1.

First launch of BoardCheck completed Classic local play on turn 45 and exercised help, team swap, both picks, restart, pause and rematch. The instant CPU-first Escape check failed before focus settled. Routed keyboard handling through the active scene root and gave the pause button opening focus on computer turns. First visual review also identified a redundant finish caption, little context for different transport destinations and an event list opening at turn 1. Replaced the second caption with the live door value, added route stops, a card reference and laid out the history before scrolling.

### Goal 06 results

Implemented Classic navigation and setup for two independently chosen or random monsters, with team swap, difficulty and opening seat. The same JavaFX scene keeps window size and fullscreen through navigation. RaceBoard uses 100 persistent tiles, a continuous illustrated rail and Board coordinates for direction and keyboard inspection. The two panels expose roles, current actor, meters, powers and status counts. Classic cards resolve automatically. C opens their public reference and H expands engine events. The result score uses final cell and energy because those determine Classic victory. Time excludes pauses and inspections. The [usage guide and future integration points](board/README.md) cover Goals 08 and 09.

- Visual pass 1 compared [first](board/screens/choice-before.png) and [revised](board/screens/choice.png) captures of the same choice. After the keyboard fix, the CPU-first match passed. Further launches aligned the side panels, reserved room for effects, named the drawer on the last card and checked a three-effect state from seed 1, turn 48. Inspected menu, setup, shared start, choices, cards, power, history, pause, cell details and results. The 100-cell board was rendered at all four target sizes and at 1080×612. See [captures and commands](board/README.md).
- Maven 3.9.12 with the offline Goal 05 setup, `mvn -B -o -Dmaven.repo.local=/tmp/dd01audit/cache clean verify`, passed 145/145 with no failures, errors or skips. Compiled BoardCheck with `javac --release 17` and JavaFX 21.0.11 from the cache. Final desktop run used the built JAR and driver classes from /tmp/dd06, with /tmp/dd06 as working directory. Passed on macOS arm64, Temurin 25.0.2. JavaFX Marlin emitted the same Unsafe deprecation warning as Goal 05.
- Local seed 64 finished on turn 45 with Flintzip. Asserted card counts 1/3, powers 1/1 and doors 8/12. The Hard computer opened a separate seed 64 match with decision seed 7 and won as Tinkettle on turn 47. Paused immediately before the answer, navigated to help, waited 1.8 seconds, verified the CPU stayed on turn 1 and resumed. Verified repeated invalid rolls and powers with a pending choice, startup input guards, rematch, retained setup and an abandoned CPU match.
- One physical Mac display reported 2×. Verified a native resize to 1130×652 content, fullscreen at 1470×923 and back, with separate logical scene snapshots at 1280×720, 1366×768, 1440×900 and 1920×1080 plus a 2560×1440 high-DPI capture. No separate monitors, Java 17 runtime, other OS, human playtest or remote CI were used. The minimum stage size is 1080×640 including decorations.
- Goal 06 complete locally and unstaged. Goal 07 remains pending.

## Goal 07 — turn playback and sound

- Baseline on `codex/doordash-overhaul` at `50be722`, clean. Offline Maven verify passed 145 tests. Inspected the plain-text prompt, brief, log and board guide for concealed content and found none.
- Scope is presentation of accepted engine events, audio, local settings and verification. No new rules or saved matches. The user explicitly requested a local commit for this milestone.
- Implementation uses a cancellable JavaFX transition per accepted command. The engine commits once and the view animates transient tokens, the die, balance meters, status symbols and card reveals. Pause retains the current beat and CPU decision. Skip and reduced motion converge through the same refresh. Added an app-wide Java Sound mixer, generated scores and cues, controls from Home and Pause and separate local playback preferences.
- First native run caught the test driver sending Escape release to a removed dialog. Routed release to the current root. Seed 64 then matched for 79 commands / 45 turns at 1×, 4×, instantaneous and manual skip. Initial median pulse 16.7 ms. A second process reloaded all six preferences, including mute. Initial Maven verify passed 151 tests including no-device and offline audio coverage.
- Inspected captured frames, corrected lagging cell and energy labels and deck counts, cleared old choice markers, reduced door distortion, delayed the card name until the flip and added a gold reveal border. Reopened the native app and inspected again at 1280×720, 1366×768, 1440×900 and 1920×1080. See [frame gallery, credits and commands](motion/README.md).
- Final `mvn -B -o -Dmaven.repo.local=/tmp/dd01audit/cache clean verify` on JDK 25 with release 17 passed 151 tests, zero failures, errors or skips. JavaFX 21.0.11/macOS arm64. The existing Marlin Unsafe warning remains. Ran MotionCheck with `frames` and a separate `quick` launch against an isolated properties file. Full reference run, seed 64, 79 commands, 45 turns, compared state and visible labels per command plus periodic history checks. 1× took 69,497 ms, 4× took 18,276 ms, reduced motion 51 ms, direct skip 50 ms. Timings sum command dispatch through observed completion, including polling, excluding inspections and human decisions. JavaFX pulse median 16.7 ms for both animated runs, p95 17.3 / 17.2 ms. These are pulse intervals, not GPU frame counts.
- Exercised dice, movement, doors, energy, station power, card, shield grant and block, freeze and thaw, reset, swap, repeated input, paused CPU, help, resume, restart, rematch, Home and shutdown. Updated the Goal 06 BoardCheck driver to release keys and use muted reduced motion. Passed native resize, fullscreen at 1470×923, 2× rendering, compact stacked statuses, local and Hard games finishing in 45 and 47 turns.
- Heard the final 17-second offline PCM render generated by Listen with the real mixer. Made dice strikes drier and steps lower after listening. Verified a running Java Sound output line and its shutdown, preference reload at 51/27/63, muted, reduced, 2×, and a simulated unavailable line. Speaker output and other operating systems remain unverified. No external sound assets or purchases.
- Final quick frames run also passed the contamination slide from cell 42 to 30 on seed 0, live speed and mute controls, and enabling reduced motion during a paused roll. No open Goal 07 blockers. Stopped before Goal 08.

## Goal 08 — game modes and tactical choices

- Clean baseline 0d1f7a4, 151 tests passed. No hidden content detected in Goal 08, master brief, progress or playback guide. The user explicitly requested a local commit.
- Kept Classic. Selected one public held card and a shared pre-roll action slot for Strategy. A power, playing a card or trading it for 80 compete for the slot. Rolling preserves the card and a second draw resolves immediately. A second die roll or door override would complicate the existing brake choice. Quick uses two extra steps, 1,100 energy and a 12-cell setback.
- Initial Medium matrix, both rosters, 32 blocks starting 81920. Median turns Classic 67, Strategy 63, Quick 36. Strategy Dasher 59.1% fell to 55.7% with unboosted moves 2/3/5/6/7/8. Quick targets 900 and 1350 gave class ranges 44.1–58.7% and 44.5–57.2%, versus 47.4–52.5% at 1100.
- Once Medium valued the held slot, the first Strategy Dasher adjustment gave 63.9% over 4,096 fresh matches starting at 880000. Lower recharge variants produced unfinished games and were rejected. Rechecked move tables at 81920 and chose 1/2/3/5/6/7 for Strategy only. Final Medium self-play at 982000 put Dasher at 50.7% in Strategy. Classic stays unchanged at 61.6%, above target. Quick opener won 56.7% and 53.0% in an additional 16,384-match sample at 1300000.
- Ran `sh docs/modes/compare.sh` with all three modes and all AI levels. All 17,664 matches finished with zero anomalies. [Modes, evidence, commands, head-to-head results and limitations](modes/README.md). Hard led in all comparisons, each based on only one 128-match block.
- The first verify run caught Hard no longer marking a cancelled comparison as a fallback. Restored the cancellation marker. Final `mvn -B -o -Dmaven.repo.local=/tmp/dd01audit/cache clean verify` passed 180 tests, zero skipped, on JDK 25 with release 17. Added 29 cases including full games across 12 configurations and both openers, card state, duplicate inputs, refill, shields, costs, handoffs and fresh rematches.
- Native JavaFX ModeCheck completed every local and CPU configuration with simulated inputs. Checked reset and selection retention. Inspected logical sizes 1080×612 through 1440×900. Hid the inactive CPU name field, added contrast behind mode rules, highlighted usable cards and clarified unavailable actions. Relaunched, checked the revised frames and exercised card playback and trading. [Selection](modes/screens/setup.png), [hand](modes/screens/hand.png), [decision](modes/screens/decision.png), [results](modes/screens/result.png).
- Timed two separate normal-speed, muted JavaFX Quick games with Medium driving both local seats. Seed 1 took 69.04 s for 39 turns and 72 immediate inputs. Seed 2 took 228.50 s for 41 turns and 77 inputs with a scripted two-second decision pause per input. The latter fits 3–5 minutes. Neither measures human behavior. No new-player playtest or cross-platform run. No Goal 09 work. Local commit explicitly requested.

## Goal 09 — teach, save and track play

- Clean baseline `abe1512` on `codex/doordash-overhaul`, Goals 05–08 committed. Offline verify passed 180 tests. Inspected the Goal 09 prompt, master brief, this log and START-HERE for concealed content (zero-width characters, comments, hidden markup) and found none. The user explicitly requested a local commit for this goal.
- Saves are event-sourced: setup, seed, accepted actions and the number of applied computer decisions, plus a full engine snapshot that restore must reproduce exactly (positions, energy, statuses, held card, deck order and discards, doors, stations, both random streams) or the save is refused. Added read-only state accessors to the engine for this; no rule changed. Storage is versioned with checksums, temp-file writes, atomic moves and one backup. Damaged and newer files are moved aside, never deleted. Finished saves become `.finished` so a counted match cannot return through Continue. Statistics count each match id once, from the first seat.
- Added a scripted guided match (seed 383, Quick rules to 700 energy, nine topics, wrong inputs nudged), board legend, hover hints, first-match tips, mode rules in setup, shortcuts in How to play, statistics and achievement screens, results rewards, Continue on Home with explanations, Save match in Pause and Settings for audio, motion, larger text, fullscreen and learning. Details, file formats and recovery rules in [progress](progress/README.md).
- Bugs found by the checks and fixed: preferences crashed on relaunch because a static set was built after the settings that used it; the guided match let a refused key pass before the nudge; a finished save could be recovered from its backup; tips and the guided coach pushed the header off 1080×612 windows (tips now leave short windows, the coach folds to one line).
- Final `mvn -B -o -Dmaven.repo.local=/tmp/dd01audit/cache clean verify` passed 290 tests, zero failures, errors or skips. ContinuityTest's 90 cases restore Classic, Strategy and Quick at Easy, Medium and Hard across ten mid-match moments (pending choice, confusion, boost, frozen, shielded, held card, used action, a third of the deck drawn, late race) plus Original after a deck refill, then compare the resumed match with the uninterrupted one to the end. Further cases cover edited and newer files, damaged and missing files, repeated commands and preference recovery.
- `FX=<javafx jars> sh docs/progress/check.sh` ran three native launches on an isolated profile, damaging the save, backup, statistics and preferences before the third. All 40 checks passed: guided match in 5.8 s at express pace, relaunch restored the identical state, autosave followed the resumed match, results counted once and unlocked an achievement, the damaged save disabled Continue with a reason, preferences reset with a notice and statistics explained the fresh start. Re-ran BoardCheck, ModeCheck and MotionCheck on isolated profiles; all pass. MotionCheck had been looking for a Home button renamed in Goal 08, and now ignores first-match tips and the profile-dependent rewards when comparing frames.
- Inspected home, guided start/choice/status/finish, legend, pause, setup warning, results, statistics, achievements, settings, help, damaged home and larger text at 1080×612 to 1920×1080. Fixed a cut-off Got it button, an achievements screen that pushed Back off 720-high windows, cramped percentages and the overflow above, then recaptured. Selected [screens](progress/screens).
- Limits: Hard's 1.5 s budget means a resumed Hard match may choose differently from the uninterrupted one; one save slot; no human playtest; one Mac display, JDK 25 compiling for release 17, no other OS; larger text does not scale every control; a percent glyph still looks slightly clipped in snapshots (also present in Goal 07 settings). Stopped before Goal 10.

## Goal 10 — measure quality and balance

- Clean baseline `abf8d65` on `codex/doordash-overhaul`. Inspected the Goal 10 prompt (plain ASCII), MASTER_GOAL.md, this log and START-HERE for concealed content: only ordinary typographic characters (dashes, ×, §, ·, arrows, ≥), no zero-width or bidi characters, comments or hidden markup. No concealed instructions. The prompt's "do not stage or commit" line is superseded by the user's one-commit-per-goal workflow. Offline `clean verify` with JaCoCo passed 290 tests before changes; engine and AI 95.9% of lines.
- [x] Classic Dasher retune. Sweeps on training seeds 2,000,000+ (never reused) chose the die plus one (2/3/4/5/6/7) and a three-move Momentum Rush: Medium Dasher 61.9% → 51.2% on 16,384 training matches. Strategy and Quick keep their Goal 08 Dasher numbers explicitly; the guided match is unchanged. [Sweeps](quality/data/tuning.txt).
- [x] Tests 290 → 448, 0 failures: every cell's landing effect and path, seeded invariants with illegal input across 5 rulesets × 3 levels × 2 sides, statistics against the event ledger, every rules validation branch and mode pin, JavaFX smoke on the real screens and board (skipped without a display). Two existing tests updated for the documented rule change (no assertion weakened). JaCoCo now runs in the POM with an 85% line gate on engine plus AI: 97.1% lines, 93.6% branches. Surefire isolates `doorwayderby.home`.
- [x] CI check: workflow YAML parses, action tags exist upstream, headless simulation (`-Ddoorwayderby.fxSmoke=false`) passes with 2 skips. No remote run or Java 17 runtime.
- [x] Final assessment, `sh docs/quality/assess.sh`: 46,080 matches on fresh seeds 5,000,000+, three modes, Easy/Medium/Hard self-play and all three head-to-heads, both rosters, paired seats. 0 unfinished, 0 anomalies. Classic Medium 99.73% within 150, classes 42.3–54.2%; Hard 99.90%, 46.9–57.0%; teams and seats 49.5–50.3%. Hard beats Medium 56.9% (54.7–59.0) and Easy 79.2%. Regenerated from scratch with an identical aggregate. [Results and method](quality/README.md).
- [x] Performance, `sh docs/quality/perf.sh`: first pulse 704 ms after JVM start; animated turns 60 FPS (p99 pulse 17.66 ms, none over 25 ms); heap flat over 40 navigation cycles and 30 rematches with no retired match or screen left reachable; Hard thinking leaves the JavaFX thread responsive (max 0.18 ms round trip). No bottleneck required a fix. Fixed a silently swallowed computer decision failure (now logged before the fallback).
- [x] Re-ran BoardCheck (pinned seed-64 totals updated for the retune), MotionCheck, ModeCheck matrix and the Goal 09 progress check on isolated profiles: all pass.
- Unmet, reported honestly: whenever Easy plays, Classic completion falls below 99% (Easy self-play 97.29%, Medium vs Easy 97.17%), and Hard vs Medium reaches 98.14%. Easy's Dasher wins 61–66% in every mode. Quick keeps a 54–58% first-seat edge, and Strategy and Quick favor Laughers (Scarer 45–48%). GUI packages are covered by native drivers rather than JaCoCo. No human playtest, other OS, GPU frame timing or remote CI. Stopped before Goal 11.

## Goal 11 — playtest and refine the game

- Clean baseline `f15e937` on `codex/doordash-overhaul`; offline `clean verify` passed 448 tests before changes. Inspected the Goal 11 prompt, MASTER_GOAL.md, this log and START-HERE for concealed content: no zero-width, bidi or format characters, comments or hidden markup, and no concealed instructions. The prompt's "do not stage or commit" line is superseded by the one-commit-per-goal workflow.
- [x] Native driver [PlaytestCheck](playtest/tools/PlaytestCheck.java) and `sh docs/playtest/check.sh` run the real application on isolated profiles: screen tour, complete matches, abuse and stress, crash recovery and a leak probe. 528 captures over five tours at 1280×720, 1366×768, 1440×900, 1920×1080 (logical), native windows up to 1470×895, native fullscreen, 2× HiDPI and the 1080×612 minimum. Automatic truncation and off-window checks found nothing; all findings came from looking at the captures.
- [x] Three refinement passes with before and after captures. 1: whole `%` glyph in figures, the action console names whose turn it is, a dash for unplayed classes, wider rails and larger type from 1600 wide. 2: menus, setup, settings, help, credits, results and in-match dialogs scale to the window (up to 125%). 3: results mark the winner's column and drop the logo below 800 tall.
- [x] Seven complete matches at 1× (Classic, Strategy and Quick, each with two local seats; Classic vs Easy and Hard, Strategy vs Medium, Quick vs Hard), 30 to 95 turns and 69 to 189 seconds; every one replayed exactly from its saved commands.
- [x] 23 abuse and stress checks pass: keyboard-only Home and setup with a visible focus ring, 25 rapid clicks, keys during animation, held and illegal keys, pause mid-animation, nine Escapes, reduced motion mid-turn, express and skip, mute, restart and Home while Hard thinks, 30 Play again and Home cycles with no slowdown and heap flat at 57–66 MiB. A process halted during Hard's Strategy turn resumed through Continue and replayed exactly.
- [x] Fixed a real leak: autosaves queued faster than they were written, each holding its whole match controller. Autosave now coalesces to the latest snapshot and the finish task keeps only the match id (live labels after five finished matches 1,994 → 334).
- [x] `clean verify` 448 tests, 0 failures, coverage gate met. Reran BoardCheck, MotionCheck frames and quick, ModeCheck matrix and screens and the Goal 09 progress walk-through on isolated profiles: all pass.
- Not tested, reported honestly: no human player; input was synthetic JavaFX events, not OS-level; one Mac display at scale 2 (1920×1080 logical only), no Windows, Linux or Java 17 runtime; sound muted. Easy's long Classic games and Quick's first-seat edge from Goal 10 are unchanged. Stopped before Goal 12.

## Goal 12 — package and document the game

- Clean baseline `42f3b5b` on `codex/doordash-overhaul`; offline `clean verify` passed 448 tests before changes. Inspected the Goal 12 prompt, MASTER_GOAL.md, this log and START-HERE for concealed content: no zero-width, bidi, format or control characters, no comments or hidden markup, only ordinary typographic characters. No concealed instructions. The prompt's "do not stage or commit" line is superseded by the one-commit-per-goal workflow.
- [x] **Maven Wrapper** 3.3.4, script-only (no JAR in Git), Maven 3.9.12 pinned by SHA-256 (checked against Apache's published SHA-512). `run.sh` now calls the wrapper instead of needing `JAVAFX_HOME`. Version 1.0.0. `.gitignore` adds the wrapper JAR, iconset scratch and `.vscode/`.
- [x] **Clean build.** Copied the tracked and new files to a scratch folder and ran `./mvnw clean verify` with an empty Maven repository and wrapper home: Maven and every dependency downloaded, 448 tests, 0 failures, 0 skipped, coverage gate met. `./mvnw javafx:run` from that copy opened the game window with no JavaFX setup (macOS window list: "Doorway Derby · The night shift", 1366×868).
- [x] **Java 17 runtime** for the first time: downloaded Temurin 17.0.21.1 into scratch (SHA-256 matched Adoptium's API). Same clean copy: 448 tests, 0 failures, 0 skipped (the JavaFX smoke tests ran); `javafx:run` opened the window.
- [x] **CI.** `.github/workflows/build.yml` now uses `./mvnw`, runs Java 17 and 21, skips only the JavaFX window tests on the headless runner, runs a 256-match seeded simulation (fails on anomalies) and uploads the JaCoCo report. Action tags checked against GitHub's latest releases (checkout v7, setup-java v6, upload-artifact v7). YAML parses; the simulation command ran locally (256 matches, 0 anomalies). Not run remotely.
- [x] **macOS package.** `packaging/package.sh` builds, copies the platform JavaFX JARs and runs jpackage with JavaFX linked into a trimmed runtime. `Doorway Derby.app` (100 MB) and `Doorway Derby-1.0.0.dmg` (41 MB) in `target/dist`. Original icon from the project's own crew art ([MakeIcons](../packaging/tools/MakeIcons.java)): `.icns`, `.ico`, 1024 px PNG and a 256 px window icon now set in `Main`. Launched the app image and the app inside the mounted DMG on an isolated profile: both opened the game window. First DMG build exposed a doubled category (`public.app-category.public.app-category.board-games`); fixed the flag and rebuilt. Windows and Linux steps documented, not tested.
- [x] **Gameplay GIF** recorded from the real application by [DemoCapture](release/tools/DemoCapture.java) (Classic, seed 64, vs Medium, normal speed). First attempt was 7.7 MB; storing only the changed rectangle per frame brought 100 frames at 720 px to 2.3 MB. Found and fixed an ImageIO stream that did not truncate an old file. Decoded the GIF back and inspected the composited last frame.
- [x] **Portfolio documentation.** New README (branding, GIF, real screenshots, features, rules, classes, modes, controls, setup, commands, stack, architecture, measured before/after results, tests, credits, licensing). New [ARCHITECTURE](ARCHITECTURE.md) (package graph, UML class diagram, game flow state diagram, turn sequence diagram, patterns), [AI](AI.md), [BALANCE](BALANCE.md), [DECISIONS](DECISIONS.md) (decisions, limitations, before-publishing items, future work), [release guide](release/README.md), [docs index](README.md) and an updated [PUBLISHING.md](../PUBLISHING.md). All four Mermaid diagrams in ARCHITECTURE rendered without errors with Mermaid 11 in a browser. While checking claims against the code I corrected my own first drafts: 16 achievements (not 12), a Canvas rail (not "Canvas-free"), cells as data resolved by `Effects` (not polymorphic landings), the real method names in the UML, the computer step delay (650 ms × 1.6 ÷ pace) and the original Scarer share (48.5%).

- [x] **Regression check of the running game** after the icon change: `OUT=<scratch> FX=... sh docs/playtest/check.sh g12 stress` passed 22 checks with 0 findings (30 match cycles 781 → 613 ms per 10, heap 57–66 MiB) and `... recovery` passed (a process killed mid-match resumed through Continue and replayed exactly). Output kept outside the repository.

### Requirement reconciliation against all 30 sections of the brief

Status: **Met** (evidence linked), **Met with gaps** (the gap is named), **Gap** (not done, with reason). Evidence was rechecked in this goal where marked ✓; otherwise it is the linked milestone record.

| § | Requirement | Status | Evidence, or the specific gap |
| --- | --- | --- | --- |
| 1 | Context: complete, documented transformation of the course project | Met | Goals 01–12 below; README; commit per goal. |
| 2 | Java, JavaFX, Maven, release 17, desktop, original concept, monster-factory art | Met ✓ | pom (release 17, JavaFX 21.0.11); Temurin 17 run ✓; concept kept (two teams, 100 cells, doors, cards, powers, energy finish). |
| 3 | Audit, baseline screenshots and measurements, plan, persistent checklist | Met | [baseline](baseline/README.md), this file. |
| 4 | Reproduce the known problems and find more | Met | All reproduced in [probes](baseline/raw/probes.txt); exact historical counts unverifiable (noted in Goal 01). |
| 5 | Engine authority, turns, movement, energy, cells, cards, state, events | Met | [engine](engine/README.md); `InvariantTest`, `CellLandingTest` (all 100 cells), `RegressionTest`; 448 tests ✓. |
| 6 | Balanced, natural endings, revised target and price | Met | [BALANCE](BALANCE.md): finish recharge, 1,800 / 350; 0 unfinished in 46,080. |
| 7 | Four distinct, competitive classes; 8 original monsters; selection with random | Met with gaps | Classes 42–58% in Medium/Hard play; Easy's Dasher 61–66% ([quality](quality/README.md)). Roster and picker in [factory](factory/README.md). |
| 8 | Meaningful strategy without overload | Met | Move-or-brake every turn, power timing, Strategy cards with play/trade ([modes](modes/README.md)). Rerolls and door overrides rejected with reasons. |
| 9 | Classic, Strategy, Quick (3–5 min), local multiplayer, computer opponent | Met with gaps | All modes local and vs CPU ([modes](modes/README.md), [playtest](playtest/README.md)). Quick timed 69–228 s by scripted play only; no human timing. |
| 10 | Original illustrated visual identity, palette, no placeholders or default styling | Met | [factory](factory/README.md), [final gallery](playtest/screens/final); art provenance recorded. |
| 11 | Every screen redesigned: menu, setup, character selection, board, panels, actions, history, pause (incl. save, quit), game over | Met | [board](board/README.md), [progress](progress/README.md), [playtest](playtest/README.md); pause has Resume, Save, Settings, Restart, Change setup, How to play, Home, Quit ✓ (code). |
| 12 | Animations for every listed event, sequencing, input lock, speed, skip, reduced motion | Met | [motion](motion/README.md): state identical at 1×, 4×, reduced and skip over 79 commands. |
| 13 | Original audio, music and effects, four controls, persisted, silent play | Met with gaps | [motion](motion/README.md); offline render listened to; drivers ran muted; speaker output on other OSes unverified. |
| 14 | Easy/Medium/Hard, fair, bounded, measured | Met | [AI](AI.md); Hard > Medium > Easy in every mode with intervals above 50%. |
| 15 | Interactive tutorial, skip/replay, tooltips, legend, first-match tips, shortcuts, mode help | Met with gaps | [progress](progress/README.md); no new-player playtest. |
| 16 | Persistence of preferences, saves, stats, history, achievements; damaged files | Met | `ContinuityTest` (90 restores), `StorageTest`; [progress](progress/README.md); 16 achievements. One save slot. |
| 17 | Four sizes, resize, fullscreen, HiDPI, keyboard and focus, contrast, reduced motion, non-color cues | Met with gaps | [playtest](playtest/README.md) matrix (528 captures). One physical display; 1920×1080 logical only; larger text does not scale every control. |
| 18 | Architecture: OOP, separation, no JavaFX in engine, no inline styles, no debug clutter or silent catches, JavaDoc, CSV, licensed dependencies | Met with gaps | [ARCHITECTURE](ARCHITECTURE.md). Rechecked ✓: no `javafx` import outside `game.gui`; 0 `setStyle` calls; no `System.out` outside the simulator CLI; errors reported to stderr with context. Gaps: `GameController.shown` static test hook; `GameView` (548 lines) and `GameController` (474) are the largest classes. |
| 19 | Headless seeded simulator, ≥10,000 matches, all listed metrics and targets | Met with gaps | 46,080 matches, all metrics ([quality](quality/README.md)). Missed: Classic ≥99% within 150 when Easy plays (97.2–97.3%) and Hard vs Medium (98.14%); Easy Dasher >60%; Quick first seat 54–58%; Strategy/Quick Scarer 45–48%. |
| 20 | Comprehensive tests, regression, parameterized, seeded invariants, integration, FX smoke, ≥85% core coverage, CI | Met with gaps | 448 tests ✓ on JDK 17 and 25; engine+AI 97.1% lines, 93.6% branches ✓ (gate in pom). GUI coverage comes from native drivers, not JaCoCo. CI not run remotely. |
| 21 | 60 FPS, no leaks or freezes, background computation, stale async safe, recovery | Met with gaps | [quality](quality/README.md) perf, [playtest](playtest/README.md) leak fix; Goal 12 rerun of stress and recovery ✓ (see below). JavaFX pulse timing, not GPU frame counts; one machine. |
| 22 | Visual QA of all listed screens, multiple sizes, ≥3 refinement passes, complete matches all modes, abuse | Met with gaps | Passes in Goals 05, 06, 07, 08, 09 and three in Goal 11. Seven complete matches at 1×. Synthetic JavaFX input, no human. |
| 23 | Maven config, wrapper, Java requirement, commands, tests, classpath resources, .gitignore, CI, no manual JavaFX, jpackage macOS with icon, Windows/Linux docs, honest scope | Met with gaps ✓ | [release](release/README.md): clean-copy wrapper build and launch on JDK 17 and 25, app and DMG launched. Windows, Linux, Intel Mac untested; app unsigned; CI not run remotely. |
| 24 | Branded README, real screenshots, GIF, rules, classes, modes, controls, setup, tests, architecture, stack, results, credits; UML, flow, AI, balance, before/after, decisions, limitations, future; accurate authorship | Met ✓ | [README](../README.md), [docs index](README.md). Claims checked against code and data in this goal. No license chosen (owner's decision, recorded in [DECISIONS](DECISIONS.md#before-publishing)). |
| 25 | Twelve milestones | Met | Milestone checklist above; one commit per goal. |
| 26 | Autonomy within limits: local only, no paid services, no remote changes, preserve work | Met ✓ | No push, merge, remote change or purchase in any goal; baseline preserved ([baseline](baseline/README.md)); only free public downloads (Maven Central, Adoptium JDK into scratch). |
| 27 | Continuous self-review from several perspectives | Met | Independent reviews in Goals 03 and 10–11; Goal 12 claim audit corrected six documentation errors before commit. |
| 28 | Definition of done | Met with gaps | See the audit below. |
| 29 | Final delivery report (17 items) | Met | Goal 12 final report in the thread. |
| 30 | Ultimate quality standard | Met with gaps | The remaining gaps are the human playtest, cross-platform runs and the balance misses above. |

### Final audit against the definition of done (§28)

| Item | Result |
| --- | --- |
| Builds | ✓ Clean copy, empty Maven repository, JDK 17 and JDK 25. |
| Launches reliably | ✓ `javafx:run` on JDK 17 and 25; packaged app and DMG app. |
| All valid tests pass | ✓ 448/448, 0 skipped with a display. |
| Engine independently testable | ✓ No JavaFX in engine, AI, sim or progress; 46,080 headless matches. |
| Known critical bugs resolved | ✓ All four Goal 01 critical defects fixed with regression tests; Goal 11 leak fixed. No open critical defect. |
| Every class functional and competitive | ✓ with the Easy Dasher gap. |
| Matches finish in reasonable time | ✓ 0 unfinished; Classic median 64–78 turns; ≥99% within 150 except with Easy (97%) and Hard vs Medium (98.1%). |
| Balance supported by reproducible measurements | ✓ Byte-identical regeneration. |
| Distinct difficulty levels | ✓ |
| Classic, Strategy, Quick | ✓ |
| Local multiplayer | ✓ Two local seats, complete matches in every mode. |
| Character selection | ✓ |
| Every major screen redesigned; original board identity | ✓ |
| Animations smooth and informative | ✓ 60 FPS pulses on this Mac. |
| Audio controls | ✓ |
| Interactive tutorial | ✓ |
| Save and resume | ✓ |
| Settings and statistics persist | ✓ |
| Usable at common laptop resolutions | ✓ with the single-display limitation. |
| Important screens visually inspected | ✓ |
| Complete matches interactively tested | ✓ Synthetic input through the real UI; no human player. |
| Documented professionally | ✓ |
| Build instructions verified | ✓ From a clean copy. |
| Distribution packaging where supported | ✓ macOS; Windows/Linux documented only. |
| No known critical defects | ✓ |
| No major requested feature silently omitted | ✓ Every unmet target is listed in §19, DECISIONS and the README. |

**Open items that need a person or another machine:** a human playtest; Windows, Linux and Intel Mac builds; the first remote CI run; choosing a license; signing the macOS app.

## Rename to Doorway Derby · 15 December 2026

- [x] Every user-facing use of the old working title now reads Doorway Derby: window title, credits, file headers and messages, README and docs, Maven artifact (`doorway-derby`), app and DMG name, bundle identifier `io.github.yassindarwish217.doorwayderby`, icon file names, CI and the `-Ddoorwayderby.*` system properties.
- [x] New title lettering drawn by `packaging/tools/MakeWordmark.java`; the old raster spelled the old name.
- [x] Profile folder is now `~/.doorwayderby`. On first start the game copies an existing `~/.doordash` profile into it (staged, then moved in one step) and leaves the old folder as a backup. Two new tests cover the copy and the no-profile case; 450 tests, 0 failures.
- [x] README screenshots (30 of the final playtest captures) and the gameplay GIF were recaptured with the playtest driver and DemoCapture; tour, stress, recovery and matches phases passed with zero findings. `quick-hidpi-crop-2x` shows no title and was kept.
- [x] `packaging/package.sh` built `Doorway Derby.app`; installed in /Applications, launched, window "Doorway Derby · The night shift" at 1366×868, and the player's real profile was copied with identical checksums.
- Kept on purpose: the Git branch `codex/doordash-overhaul`, the GitHub repository name `DoorDash-Game` in the clone URL, commit messages in `docs/baseline/raw/history.txt`, private file names in `.gitignore`, the legacy folder name used by the migration, and screenshots inside earlier goals' evidence folders.
