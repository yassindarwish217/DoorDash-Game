# Goal 03 · Balance and deterministic simulation

Goal 03 adds a headless balance simulator, measures the Goal 02 game with it, and introduces the **Classic** ruleset. Classic fixes the endless matches and the class imbalance and keeps the concept: two teams, a 100-cell race, dice, doors, cards, powers and a finish that needs enough energy. The Goal 02 numbers survive unchanged as the **Original** ruleset, so every comparison below uses the same engine and seeds.

## Headline (fresh validation seeds 1,000,001–1,000,300, CPU on both seats)

| | Original (Goal 02) | Classic |
|---|---:|---:|
| Matches (matrix, both rosters) | 10,800 | 10,800 |
| Finished within 150 individual turns | **22.61%** | **99.99%** |
| Finished at all (cap 1,000) | 34.27% | 100.00% |
| Median length, all matches | >1,000 | 62 |
| p95 / max length, finished | 296 / 681 | 94 / 184 |
| Decisive win rate: Dasher / Dynamo / MultiTasker / Schemer | 15.0 / 82.7 / 45.9 / 8.5% | 54.1 / 50.4 / 46.9 / 49.5% |
| Scarer team (decisive) | 50.1% | 51.9% |
| First seat (decisive) | 50.9% | 51.3% |
| Energy trailer at turn 40 who still wins | 33.7% | 44.4% |
| Invariant violations | 0 | 0 |

The desktop selection (sampled design, 10,000 matches, standard roster) gives the same picture: 18.65% → 99.99% within 150, Dasher 6.4 → 52.8%, Dynamo 86.8 → 48.3%, MultiTasker 62.1 → 47.3%, Schemer 16.5 → 50.4%. The training seeds 1–300 give 99.97% with classes 51.2/50.0/47.9/51.6%, so the fresh seeds confirm the training result instead of only repeating it. Full tables per run are in [runs/](runs) and the console summary in [results.txt](results.txt).

## Definitions

- **Individual turn**: one completed turn of one player: a ROLL, plus MOVE or BRAKE when a choice is offered, including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn. Match length is the number of the winning turn.
- **Unfinished**: a match that reaches the cap (1,000 turns) has no winner. It is never counted as a win. "Of all" rates keep it in the denominator; "decisive" rates use finished matches only and are reported next to the completion rate so the two can be read together. Mean, p95 and max use finished matches; the median over all matches treats unfinished as longer than the cap.
- **Class rates** exclude mirror matches. **Pairs** are the same seed and monsters with the seats swapped.

## Method

- The simulator (`src/game/sim`) plays matches only through the public engine (`Game.submit` with ordinary commands), so it cannot bend a rule. `MatchRunner` rebuilds every balance and position from the emitted events and compares that ledger with the live state after each command. It also checks transfer conservation, exact payments, the shared-finish rule, win consistency, that a power never ends a turn, that a pending choice is consistent and that each roll hands over exactly one turn. It checks that MOVE and BRAKE follow the route the choice announced and that each recharge adds exactly the rule amount on cell 99. Any disagreement or rejected command ends the match as an anomaly: it gets no winner, is excluded from every metric, is listed under abnormal outcomes, and makes the command-line tool exit with status 2. All runs below had zero anomalies.
- **Designs**. MATRIX plays every scarer-laugher class pairing the roster allows, each from both seats, on one seed per block. SAMPLED picks monsters exactly like the desktop game. **Rosters**. STANDARD is monsters.csv. MIRRORED moves every monster to the other team, because monsters.csv never puts a Dasher on the Scarer team or a Schemer on the Laugher team; BOTH runs the two side by side so every class is measured on both teams.
- The match list depends only on the configuration, never on results, so nothing can be selected after the fact. Every seed is a block number plus a base; the first seed and last seed are written into each `summary.json`.
- Seeds 1–300 were the only seeds used while designing Classic. Seeds 1,000,001 onward were run only after the ruleset was fixed. `SimulatorTest.classicBalanceGate` uses a third range (5,000,001+).
- Output is deterministic: all 24 runs were rerun and compared byte for byte, and a run with the common pool limited to one thread produced the same `summary.json` as the parallel run.
- **Strategies**. `CPU` is the desktop computer opponent. `ORIGINAL_CPU` is the Goal 02 computer (buys only with a winning surplus, always moves the full distance). `ROLL_ONLY` never buys and never brakes. `NO_BRAKE` is CPU without the brake decision. `EAGER` buys every legal power. `--versus` runs one strategy against another on both teams and both seats.

## Root causes found in the Goal 02 game

1. **No endgame.** A player who reaches cell 99 underfunded must lap again, but every door it passes was already used. Mean energy plateaus near 500 per player around turn 80 and then falls as damaging cells and theft continue (see the Original energy table). About two thirds of matches never finish. Price and target sweeps alone could not fix this: cheaper targets only moved the stall.
2. **Dasher steps over doors.** ×2 movement lands only on even distances, so it rarely stops on the doors it needs and arrives at 99 underfunded (Dasher averages 23.9 underfunded finish visits per appearance under Original). Its power, a third speed table, made this worse.
3. **Dynamo ×2 and MultiTasker +200** dominate an economy that is otherwise close to net zero. MultiTasker's half-speed table (0/1/1/2/2/3) made it slow but its income kept it competitive; Schemer's 10-energy theft was negligible.
4. **Powers were a pure energy sink.** At 500 per use with a 1,000 target, buying a power almost always lost the race, so the CPU's 1,500 threshold rarely triggered and EAGER play never finished at all.
5. **Reset cards** sent a token to cell 0 and produced most of the very long finished matches.
6. **Board door values favour Scarers** (2,725 vs 2,425 total door energy). This is a property of cells.csv, not the engine.

## Classic rules and why

Every number is a component of `Rules.CLASSIC` and can be changed from the command line with `--set name=value`. `RulesTest.classicDiffersOnlyInDocumentedRules` pins the exact list of differences from Original.

| Rule | Original | Classic | Reason |
|---|---|---|---|
| winningEnergy | 1,000 | 1,800 | Paired with the recharge so the finish is earned, not reached by accident. |
| finishRecharge | 0 | 150 per turn | An underfunded player on 99 recharges instead of rolling. This is the endgame that ends stalls; the opponent can still interfere with theft, freezes and cards. |
| shared finish | no | yes (when recharge is on) | Two players can both wait on 99; without it the second player could be blocked forever. |
| brakeChoice | no | yes | After a roll with two legal stops a player chooses the full move or one cell short. It is the shared tactical decision (doors, socks, opposing doors, cards). Mode-specific decisions stay in Goal 08. |
| powerupCost | 500 | 350 | Makes a power a real choice instead of a loss. |
| resetSetback | to start | back 30 cells | Keeps reset cards meaningful without restarting the race. |
| Dasher moves / boost | ×2, boost ×3 for 3 turns | 2/3/5/6/8/9, boost ×3 for 4 turns | Lands on odd cells too; still the fastest class. |
| Dynamo gain | ×2 | ×1.5 | Still the energy class, no longer dominant. |
| MultiTasker moves / gain | 0/1/1/2/2/3, +200 | 1/2/3/3/4/5, +175 | Normal pace, still the most flexible earner; its power restores the plain die. |
| Schemer gain / steal | +10, steals 10 | +30, steals 125 from the rival and 15 from each station | Theft now matters and makes Schemer the disruptor. Steal stays below the 150 recharge so theft cannot freeze a finish forever. |

Ablations on fresh seeds (3,600 matches each) show what each change contributes. Without the recharge only 85.4% finish within 150 and Dasher wins 14.1%. Without the brake 98.5% finish within 150 and Dasher wins 73.2%. Without the setback 99.4%, max 204. With the Original class numbers inside Classic, MultiTasker wins 7.6% and Dasher 80.1%. The recharge sweep picks 150: 100 leaves 93.7% within 150, 200 and 300 push Dasher to 66% and 78%.

## Class identities (fresh Classic, per appearance)

- **Dasher** is mobile: 7.0 boosted moves, about 10.4 recharge turns at the finish because it arrives first and short of energy.
- **Dynamo** earns: 1,722 door energy, and its freeze is bought to stop a rival who would otherwise win next turn.
- **MultiTasker** is flexible: highest door income (3,057), most powers bought (2.3), rarely needs to recharge.
- **Schemer** disrupts: 471 energy stolen per appearance against 50–75 for other classes.

## Decisions matter

- The CPU beats ROLL_ONLY 69.7%, ORIGINAL_CPU 69.8%, NO_BRAKE 70.4% and EAGER 100% of decisive matches (8,000 each, both teams and seats). The brake alone is worth about 20 points of win rate.
- When every seat plays a simpler strategy, matches still finish (ROLL_ONLY 98.8% within 150) but Dasher rises to about 75%: Dasher gains most from never braking because it does not depend on landing on doors. This is a known limitation for the strategy work in Goal 04.
- EAGER on both seats finishes only 0.5% of matches: two players who spend every surplus never reach 1,800. Classic does not prevent self-destructive play; the CPU never does this.

## Limitations and open items

- The Scarer team wins 51.9% of decisive matches in every Classic run. The cause is the board (door totals above). A trial +5 on Laugher doors brought it to about 49.5%, but cells.csv was left unchanged in Goal 03.
- First seat wins 51.3% (paired seat swaps: 1,404 pairs won by the first seat both times vs 1,265 by the second).
- Dasher's endgame is mostly waiting: about 10 recharge turns per appearance. Goal 08's tactical choices are the natural place to give it something to do there.
- One fresh matrix match of 10,800 ran past 150 turns (184). Classic meets the ≥99% target, not 100%.
- A player on 99 may still buy a movement power that cannot help while recharging; the computer never does, and the GUI does not warn yet.
- Results are for the computer strategies above, not human players. Win rates for weaker or human play may differ; difficulty levels are Goal 04.

## Reproduce

From the repository root with Maven available (add `-o -Dmaven.repo.local=<cache>` for an offline cache):

```bash
mvn -B verify
```

```bash
sh docs/balance/tools/run-experiments.sh
```

One run directly, for example the fresh Classic matrix:

```bash
java -cp target/classes game.sim.BalanceSimulator --rules CLASSIC --design matrix --roster both --blocks 300 --seed 1000001 --turn-cap 1000 --out /tmp/fresh-classic
```

Options: `--rules ORIGINAL|CLASSIC`, `--set name=value` (repeatable), `--sweep name=a,b,c`, `--design matrix|sampled`, `--roster standard|mirrored|both`, `--blocks N`, `--seed N`, `--strategy` and `--versus` (CPU, ORIGINAL_CPU, ROLL_ONLY, NO_BRAKE, EAGER), `--turn-cap N`, `--label`, `--out DIR`, `--matches` (also writes a per-match CSV, which is not kept in the repository).

The JavaFX smoke driver [tools/Smoke.java](tools/Smoke.java) plays a seeded Classic game through the real window, including a brake choice, a purchase and a finish recharge. Build it like the Goal 02 driver (see `docs/engine/README.md`) with `docs/balance/tools/Smoke.java`. Its log is [smoke.txt](smoke.txt) and its captures are in [screens/](screens).
