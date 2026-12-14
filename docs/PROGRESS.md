# DoorDasH progress • 14 December 2026

**DoorDasH Git workflow** · Commit each verified goal separately on `codex/doordash-overhaul`. Keep changes local and never push without explicit permission. This standing instruction supersedes the earlier no-commit default. Historical Git notes below describe each goal before its commit.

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
- [ ] 02 Engine correctness and isolation
- [ ] 03 Balance and deterministic simulation
- [ ] 04 Fair AI and difficulty
- [ ] 05 Original artwork and components
- [ ] 06 Responsive UI and board
- [ ] 07 Animation and audio
- [ ] 08 Modes, choices and roster
- [ ] 09 Tutorial, saves, statistics, achievements and settings
- [ ] 10 Testing, final balance and profiling
- [ ] 11 Playtesting and visual refinement
- [ ] 12 Packaging, portfolio documentation and independent final review

Goal 01 closed locally. Desktop captured 16 scenes in baseline/screens. Both modes reached game over via JavaFX controls. Startup to showing stage 456 ms from driver, local roll median 6.35 ms and CPU-mode human median 9.33 ms. See [trace](baseline/raw/desktop.txt) for native warnings and timings. UI sessions selected for MultiTasker presence only. Forced 720-height check clipped history. No human, FPS, leak or full display matrix claims. Missing future screens, unseeded RNG and unavailable original run details are recorded limitations.

Ran `CACHE=/tmp/dd01audit/cache bash docs/baseline/tools/check.sh` for independent restore and recheck. Both Maven passes, probe diff, archived replay and fresh replay passed. [Recheck](baseline/raw/recheck/summary.txt) retained separately. No diagnostic regression outstanding. Both Git diffs empty, original 48 files matched hashes and HEAD unchanged. Changes confined to this file and baseline/. No game, test, asset or build edits. No Goal 02 work started.
