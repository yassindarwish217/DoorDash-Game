# Goal 04 · A fair computer rival

Goal 04 replaces the single Goal 03 computer with three opponents, Easy, Medium and Hard, in the new `game.ai` package. They play by exactly the same rules as a person: they see only what a person sees, they submit the same commands through `Game.submit`, and the engine checks their input like any other. The package has no JavaFX imports. The simulator and the desktop game use the same classes.

## Headline (fresh seeds 1,000,001 onward, never used for tuning)

Paired head-to-heads use the desktop monster selection. Each strategy plays both teams and both seats on the same seeds. Rates are of decisive matches, with Wilson 95% intervals. Every match finished, and no run had an anomaly.

| Match-up | Matches | Winner's rate | 95% interval |
|---|---:|---:|---:|
| Medium vs Easy | 2,000 | Medium **74.0%** | 72.0–75.8 |
| Hard vs Medium | 2,000 | Hard **55.7%** | 53.5–57.9 |
| Hard vs Easy | 2,000 | Hard **80.1%** | 78.2–81.7 |
| Hard vs Medium, class matrix, both rosters | 3,600 | Hard **56.6%** | 55.0–58.2 |
| Easy vs Goal 03 CPU | 2,000 | Easy 28.2% | 26.3–30.2 |
| Medium vs Goal 03 CPU | 2,000 | Medium 57.5% | 55.3–59.7 |
| Hard vs Goal 03 CPU | 2,000 | Hard 61.2% | 59.0–63.3 |

The order is strict and significant: Easy < Goal 03 CPU < Medium < Hard. In the class matrix, Hard beats Medium playing each team (Scarer 56.1%, Laugher 57.1%), from each seat (first 56.2%, second 57.0%) and as each class: Dasher 68.3%, Dynamo 53.8%, MultiTasker 55.4% and Schemer 52.8%. Schemer's interval (48.8–56.8) still includes 50%. Across the 1,800 seat-swap pairs, Hard won both games 578 times and Medium won both 341 times.

Decision time, on one thread on this Mac ([timing.txt](timing.txt)): Easy and Medium take microseconds. Hard averages 12.5 ms, with p95 41.8 ms, p99 53.0 ms and a maximum of 81 ms over 6,117 decisions. 4,526 of those were real two-option searches. The desktop's 1.5-second limit was never reached.

## Fairness

- **Planning copy.** `Game.planningCopy(seed)` copies everything a player can see: positions, energy, statuses, used doors, the pending choice, the turn, and which cards are still undrawn. A person can know that last one by counting the public draws since the last refill. The copy replaces the two hidden parts, the future dice and the order of the undrawn cards. They are drawn only from the planning seed, which is also salted, and `getSeed()` on the copy returns that seed. The undrawn cards are sorted into a fixed order before they are reshuffled, so the real order cannot leak into the copy.
- **Thinking on the copy only.** `ComputerPlayer.prepare(game)` takes that copy at once, using the player's own seeded `SplittableRandom` stream. The search never holds a reference to the live game. A test runs every level on more than 60 positions taken from real matches. Each position is compared with a second game that has the same visible state but different dice, deck order and seed. The decision is identical every time (`changingOnlyHiddenInformationNeverChangesADecision`). Another test confirms that thinking consumes no live dice or cards. `PlanningCopyTest` checks that the copy keeps every visible fact, replaces the hidden ones, and never writes back to the live game.
- **No bonuses or shortcuts.** A computer answer is an ordinary command. The simulator's audit ledger rejects any illegal action as an anomaly, and there were none in the 24,600 audited Goal 04 matches.
- **Separate stream.** In the simulator, each seat's decision seed is a salted mix of the match seed and the seat. On the desktop it is an independent random number.

## How each level decides

The only decisions in Classic are **buy the power or roll** before a roll, and **move or brake** after a roll with two different legal stops.

**Easy** (`EasyPlayer`) follows rules a beginner can understand:
- It stops wherever the energy changes most in its favour right now. Its own team's fresh door is good, the other team's door is bad, and a tie means the full move.
- One choice in four is random.
- It buys its power only with a clear surplus (enough left to win after paying), plus a 10% impulse buy on the way. It never impulse-buys while recharging on the finish.
- It never looks at the rival or ahead, so it misses threats.

**Medium** (`MediumPlayer` + `Evaluation`) is a deterministic one-turn evaluation with a race model measured in turns:
- *Turns to win*: own turns to reach 99 at the class's average speed (counting any speed charges left), plus the recharge turns for the energy still missing on arrival.
- *Energy on arrival*: current energy, plus every unused own-team door ahead weighted by the chance of stopping on it. That chance is about 1.6 ÷ average move, because the brake offers two stops. Expected sock penalties are subtracted, and the door on 99 uses the class's real reward.
- *Advantage*: the rival's turns to win minus mine, minus 8 turns times the chance that the rival wins on its very next turn. That chance is exact: it counts the die faces that reach 99 with enough energy, or a recharge that completes.
- *Move or brake*: Medium resolves each route's tile in the model. That covers socks on the way, door rewards and penalties, allied stations (a free power), enemy stations (losing the energy difference) and card cells. A card cell is valued at the rarity-weighted average of all seven cards. Medium also counts the doors each route leaves for later, and denying the rival a door. It picks the larger advantage and takes an immediate win at once.
- *Power*: Medium projects the power's effect: speed charges for Dasher and MultiTasker, a freeze for Dynamo, and theft from the rival (blocked by a shield) and the stations for Schemer. It buys only if the advantage after paying beats rolling by 0.25 turns, counting its own chance to win this turn. That rule covers saving against spending, class strengths and threats.

**Hard** (`HardPlayer`) uses sampled lookahead (determinized Monte Carlo) over the real engine:
- For the two legal options it plays up to 400 sampled futures each, to the end of the match or for 120 individual turns.
- Each future draws its own dice and card order from Hard's stream. Both options share every future (common random numbers), so the comparison measures the decision rather than the luck.
- Inside a future both monsters play Medium. The rival's class, threats and counterplay (freezes, theft, cards, door denial) therefore act through the real rules over many turns.
- A finished future scores 1 or 0. An unfinished one scores a logistic of the race model's advantage.
- Hard starts from Medium's choice. It switches only if the paired mean difference is positive and at least 2 standard errors. It takes a winning move at once.
- It stops at the time limit or on cancellation. If fewer than 8 futures finished, it uses Medium's choice.

### Tradeoffs and tuning (training seeds only)

- The first Hard switched whenever the other option looked better in 48 samples. It **lost** to Medium (42.8% over 400 matches). The cause was the winner's curse: most options are near ties, and picking whichever looked better in a small sample usually picked noise. A check with 3,000 futures per option confirmed that Medium was right in 86 of the 135 disagreements. The paired 2-standard-error gate fixed this.
- Budget sweep (Hard vs Medium, 1,200 matches each on seeds 7–306): 48 samples gave 52.7%, 160 gave 53.3%, 160 with a 1-error gate gave 54.8%, 400 gave 57.5% and 800 gave 57.4%. The standard budget is 400: twice that adds nothing and doubles the cost.
- Medium is deterministic and cheap, so it serves as both Hard's prior and its playout policy. A stronger playout policy would make Hard stronger, but slower.
- The desktop uses the same work budget, plus a 1.5 s wall-clock limit. Below that limit the desktop decision is deterministic for a given seed. If the limit were ever hit, the answer would depend on machine speed (it falls back to the Medium choice). The measured maximum is 81 ms.

## Responsiveness in the desktop game

- `GameController` prepares the decision on the JavaFX thread (an instant copy).
- It computes the decision on one daemon worker thread and applies it back on the JavaFX thread as a normal command. It does this only if the same decision is still pending, the controller's scene is still on screen, and the controller has not been closed. The command is bound to the actor and turn captured when it was prepared.
- A computer step still waits at least 650 ms, so each roll and choice can be followed.
- Restart, rematch and return to the menu cancel the pending decision and stop the delay.
- If the search fails, the fallback is a legal action: MOVE while a choice is pending, otherwise ROLL.
- The start screen has a minimal difficulty selector (default Medium), and the status line names the level ("Computer (Hard) is thinking…"). The full setup screen is left to Goal 06.

[Smoke driver](tools/Smoke.java) results ([log](smoke.txt), [captures](screens)):
- It selected Hard on the menu and checked that the selector is disabled for local play.
- It checked that input is locked during the computer's turn. A JavaFX-thread probe answered in 17–19 ms while Hard was thinking.
- It left a match to the menu, and restarted another, while a decision was pending. Both abandoned matches stayed on turn 2: the stale answers were discarded.
- It played a full match against Hard (the human seat was played through the keyboard by a Medium helper). The match reached game over and a rematch.
- The test passed three times in a row, while the experiments were using every core.

## Balance with the new opponents (Classic rules unchanged)

The Classic ruleset is untouched, and the Goal 03 runs that use the Goal 03 CPU reproduce exactly (see PROGRESS.md). Self-play with the new levels shifts class balance, as follows. Rates are decisive, with mirrors excluded, over the matrix with both rosters.

| Both seats | Matches | ≤150 turns | Median | p95 / max | Dasher | Dynamo | MultiTasker | Schemer | Scarer | First seat |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Goal 03 CPU (fresh-classic) | 10,800 | 99.99% | 62 | 94 / 184 | 54.1 | 50.4 | 46.9 | 49.5 | 51.9 | 51.3 |
| Easy | 3,600 | 96.53% | 79 | 141 / 238 | **76.3** | 43.3 | 40.1 | 45.9 | 48.5 | 51.4 |
| Medium | 3,600 | 99.14% | 71 | 118 / 200 | **62.3** | 45.9 | 47.1 | 47.1 | 48.7 | 50.2 |
| Hard | 1,800 | 100.00% | 66 | 103 / 145 | **64.2** | 46.1 | 45.1 | 47.5 | 49.0 | 49.3 |

- **Dasher is above the 40–60% target for every new level.** Goal 03 already found that Dasher gains most from simple play (about 75% under ROLL_ONLY). Easy's random and naive choices reproduce that. Medium and Hard play everyone better but still favour Dasher, at about 62–64%. Fixing this means changing the rules, which Goal 04 does not do. It is recorded for the Goal 08 tactical choices and the Goal 10 final balance.
- **Completion.** Medium and Hard self-play meet the 99% target within 150 turns. Easy self-play (96.5%) and the mixed Hard-vs-Medium runs (97.7%) do not. Weaker or mismatched play spends more turns recharging on the finish. No match reached the 1,000-turn cap, and no unfinished match was counted as a win.
- Team and seat balance stay close to 50% in all self-play runs (Scarer 48.5–49.0%, first seat 49.3–51.4%).

## Reproduce

```bash
mvn -B verify
sh docs/ai/tools/run-experiments.sh          # about 50 minutes on 10 cores; writes docs/ai/runs and results.txt
java -cp target/classes game.sim.DecisionTiming 100 1000001
java -cp target/classes game.sim.BalanceSimulator --rules CLASSIC --strategy HARD --versus MEDIUM --design sampled --roster standard --blocks 500 --seed 1000001 --turn-cap 1000
```

`--strategy` and `--versus` accept EASY, MEDIUM and HARD alongside the Goal 03 strategies. A versus run's `summary.json` and `report.md` now include rows by team, class and seat order, with Wilson intervals, and the seat-swap pair counts.

To build and run the JavaFX smoke on Apple Silicon after `mvn verify`, use the commands in `docs/engine/README.md`, with `docs/ai/tools/Smoke.java` as the driver.

## Limits

- Dasher is above 60% with every new level, and two of the mixed or weak settings finish below 99% within 150 turns. Both are reported above. The rules were not retuned in this goal.
- Hard is about 6 points better than Medium, not a crushing gap. Doorway Derby has two decisions per turn and a lot of dice luck, and doubling the budget did not help. A stronger playout policy or a learned evaluation are possible later improvements.
- Medium's race model ignores later interference from the rival (theft, cards). Hard covers it only through Medium-played futures.
- The difficulty measurements describe computer against computer, not human players. Human playtests belong to Goal 11.
- Measured on one Mac (Temurin 25, 10 cores). There was no Java 17 runtime and no remote CI run.
