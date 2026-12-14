# Balance run · versus-EASY-CPU

SAMPLED design, STANDARD roster, 500 blocks (seeds 1000001–1000500), EASY against CPU on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (EASY seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2000 | 2000 | 564 | 0.282 | 0.263 | 0.302 |
| team SCARER | 1000 | 1000 | 212 | 0.212 | 0.188 | 0.238 |
| class MultiTasker | 494 | 494 | 119 | 0.241 | 0.205 | 0.281 |
| moving first | 1000 | 1000 | 301 | 0.301 | 0.273 | 0.330 |
| moving second | 1000 | 1000 | 263 | 0.263 | 0.237 | 0.291 |
| team LAUGHER | 1000 | 1000 | 352 | 0.352 | 0.323 | 0.382 |
| class Dynamo | 508 | 508 | 100 | 0.197 | 0.165 | 0.234 |
| class Dasher | 494 | 494 | 239 | 0.484 | 0.440 | 0.528 |
| class Schemer | 504 | 504 | 106 | 0.210 | 0.177 | 0.248 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 96 | 372 | 532 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
versus-EASY-CPU | 2000 | 99.95 | 100.00 | 63 | 105 | 170 |  63.4  44.2  46.1  43.8 | 43.0 | 51.9 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 895 | 44.8 |
| 100 | 1870 | 93.5 |
| 150 | 1999 | 100.0 |
| 200 | 2000 | 100.0 |
| 300 | 2000 | 100.0 |
| 500 | 2000 | 100.0 |
| 1000 | 2000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 66.8 | 63 | 105 | 170 | 63 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 626 | 0 | 0.634 | 0.634 | 0 |
| Dynamo | 712 | 315 | 0 | 0.442 | 0.442 | 152 |
| MultiTasker | 724 | 334 | 0 | 0.461 | 0.461 | 132 |
| Schemer | 1008 | 441 | 0 | 0.438 | 0.438 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 516 | 268 | 0.519 |
| Fungus (Dasher, LAUGHER, start 50) | 584 | 348 | 0.596 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 492 | 216 | 0.439 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 520 | 221 | 0.425 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 404 | 278 | 0.688 |
| Randall Boggs (Schemer, SCARER, start 20) | 516 | 225 | 0.436 |
| Roz (MultiTasker, SCARER, start 100) | 472 | 198 | 0.419 |
| Yeti (Dynamo, LAUGHER, start 100) | 496 | 246 | 0.496 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 860 | 0.430 | 0.430 |
| LAUGHER | 1140 | 0.570 | 0.570 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1038 | 962 | 0.519 | 0.519 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1000 | 628 | 205 | 167 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 83 | 153 | 0 | 129 | 0.352 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 152 | 73 | 79 | 0 | 81 | 0.480 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 65 | 67 | 0 | 67 | 0.492 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 86 | 150 | 0 | 116 | 0.364 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 104 | 50 | 54 | 0 | 52 | 0.481 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 62 | 70 | 0 | 72 | 0.470 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 516 | 193 | 323 | 0 | 279 | 0.374 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 240 | 127 | 113 | 0 | 115 | 0.529 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 252 | 121 | 131 | 0 | 127 | 0.480 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2000 | 356.1 | 361.2 | 351.1 |
| turn20 | 1999 | 562.8 | 590.4 | 535.3 |
| turn30 | 1997 | 746.3 | 815.5 | 677.1 |
| turn40 | 1959 | 932.1 | 1082.7 | 781.5 |
| turn50 | 1693 | 1087.9 | 1309.8 | 866.1 |
| turn60 | 1167 | 1160.9 | 1413.5 | 908.3 |
| turn80 | 423 | 1224.6 | 1526.7 | 922.5 |
| turn100 | 138 | 1230.9 | 1562.4 | 899.4 |
| turn125 | 21 | 1099.8 | 1492.3 | 707.3 |
| turn150 | 1 | 1202.5 | 640.0 | 1765.0 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 70.4 | 801.0 | 150.6 | 438.2 | 1441.9 | 9.6 | 28.6 | 181.8 | 8.2 | 1.6 | 1.252 | 0.517 | 5.0 | 1.9 | 16.8 | 8.1 | 1.164 | 0.0 | 0.0 | 0.711 |
| Dynamo | 1016 | 202.4 | 1679.3 | 418.9 | 559.1 | 423.0 | 2.8 | 51.8 | 171.4 | 10.9 | 4.3 | 1.6 | 1.037 | 0.0 | 3.7 | 25.6 | 11.0 | 0.585 | 0.0 | 0.154 | 0.752 |
| MultiTasker | 988 | 73.9 | 3026.2 | 391.9 | 933.8 | 98.5 | 0.657 | 47.2 | 242.7 | 10.9 | 4.0 | 2.7 | 1.079 | 6.7 | 3.7 | 26.2 | 10.4 | 0.181 | 0.0 | 0.148 | 0.577 |
| Schemer | 1008 | 44.4 | 1424.4 | 369.4 | 546.5 | 357.7 | 2.4 | 543.2 | 101.5 | 10.3 | 3.9 | 1.6 | 0.926 | 0.0 | 3.0 | 23.7 | 9.9 | 0.543 | 0.0 | 0.141 | 0.588 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 1991 | 0.477 |
| energyTrailerWonFromTurn40 | 1957 | 0.339 |
| energyTrailerWonFromTurn60 | 1167 | 0.242 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 1588 | 0.0 | 25.2 | 0.576 |
| Contamination Code | 990 | 0.0 | -26.1 | 0.380 |
| Mind Scramble | 1558 | 0.0 | 0.0 | 0.461 |
| Position Swap | 2058 | 0.0 | 22.4 | 0.615 |
| Small Snatcher | 1480 | 91.1 | 0.0 | 0.487 |
| Sneaky Thief | 1116 | 179.5 | 0.0 | 0.497 |
| Super Shield | 2542 | 0.0 | 0.0 | 0.478 |
| Total Confusion | 966 | 0.0 | 0.0 | 0.454 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 1
- longestFinished: 170
- matchesWithThreeOrMoreUnderfundedFinishVisits: 163
