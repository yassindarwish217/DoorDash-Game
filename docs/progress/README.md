# Goal 09 · Teach, save and track play

Everything here runs offline. Files live in `~/.doorwayderby` unless `-Ddoorwayderby.home=<dir>` points elsewhere. Every check below used an isolated directory, so the real profile was never touched.

## What a player gets

- **Guided match.** A short scripted race (Cragvolt vs Skimfin, seed 383, Quick rules with a 700 energy target) teaches movement, teams, energy, special cells, abilities, cards, statuses, strategy and winning by doing. Each step accepts only the action being taught and nudges otherwise. It is offered on first launch, can be skipped from Home or from the match, and replayed from How to play. Its progress (`NEW`, `STARTED`, `SKIPPED`, `DONE` plus lessons seen) is stored with preferences and never counts toward statistics.
- **Help everywhere.** Board legend (`L` or the header button), card list (`C`), history (`H`), per-mode rules from setup, shortcut list in How to play, hover hints when hints are on and a dismissible first-match tip band. Short windows (under 700 px) drop the tip band and fold the coach to one line, keeping the full lesson in its tooltip.
- **Save and Continue.** The match autosaves after each turn, from Pause → Save match, and when leaving through Home or Quit. Home shows Continue with the saved match's mode, names and turn, or explains why it is unavailable (none saved, damaged, newer version). Setup warns before a new match replaces a save.
- **Statistics.** Matches played and won, win rate, favourite monster, per-class and per-mode records, fastest victory, highest energy, powers, cards, doors and the last 30 results. Counted from the first seat (you against the computer, Player 1 in local play).
- **Achievements.** Sixteen, from First shift to Night-shift veteran, shown on results (up to three, then “+N more”) and on their own screen with unlock dates.
- **Settings.** Audio, animation and accessibility (pace, reduced motion, larger text), display (open in fullscreen) and learning (hints, guided match status and replay).

## Files and recovery

| File | Holds |
|---|---|
| `match.save` | the setup, seed, every accepted action, computer decision count, elapsed time and the full engine state snapshot |
| `profile.stats` | totals, tallies, history, achievements and the ids of every counted match |
| `playback.properties` | preferences, version 2 |

Each data file starts with its format name and version and ends with a SHA-256 checksum. Writes go to a temporary file, are flushed to disk and atomically moved into place; the previous copy becomes `.bak`.

- **Resume is replay, then proof.** A save is restored by replaying its actions from the seed through the normal engine, then comparing every field of the snapshot (positions, energy, statuses, held card, deck order, discards, doors, stations, both random streams). Any refused action or mismatch refuses the save rather than resuming something different.
- **Damage never silently destroys a usable save.** A damaged main file falls back to `.bak`. Unusable files are moved aside as `.damaged-<time>`; a file from a newer version is kept as `.v<N>-<time>` and left alone. Finished matches are renamed `.finished`, so Continue cannot bring back a match that already counted.
- **No double counting.** Each match gets an id; the profile refuses an id it has already counted.
- **Preferences** reset to defaults with a notice when unreadable; unknown keys are carried forward for newer versions.

## Evidence

- `mvn -B -o -Dmaven.repo.local=/tmp/dd01audit/cache clean verify`: 290 tests, 0 failures. New: ContinuityTest 90, StorageTest 8, ProfileTest 5, TutorialTest 3, SettingsTest now 6.
- ContinuityTest saves and restores Classic, Strategy and Quick against Easy, Medium and Hard at the opening, a pending move-or-brake choice, confusion, boost, frozen, shielded, a held card, a used pre-roll action, a third of the deck drawn and late race, plus Original rules after a deck refill. Each restore must match the live state field for field and then play on identically to the uninterrupted match.
- `FX=<javafx jars> sh docs/progress/check.sh` runs three separate launches on one isolated profile and damages every file before the third: 40 checks pass (guided match, nudge, skip, replay, save, relaunch restore, autosave, results, single counting, achievements, damaged save, reset preferences, recovered statistics).
- Earlier drivers still pass with an isolated home: BoardCheck, ModeCheck and MotionCheck.

Screens: [home with Continue](screens/home-continue.png), [guided start](screens/tutorial-start.png), [guided finish](screens/tutorial-done.png), [results](screens/results.png), [statistics](screens/statistics.png), [achievements](screens/achievements.png), [settings](screens/settings.png).

## Limits

- Hard uses a 1.5 s thinking budget in the app, so a resumed Hard match may pick differently from the match that was never interrupted. Save files stay exact; only future Hard choices may differ.
- One save slot. A new match replaces the save after one backup rotation, with a warning in setup.
- No human playtest of the guided match, one Mac display, JDK 25 compiling for release 17, no other operating system.
- Larger text scales labels and small buttons, not every control.
