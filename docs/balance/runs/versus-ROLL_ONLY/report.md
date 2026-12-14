# Balance run · versus-ROLL_ONLY

SAMPLED design, STANDARD roster, 2000 blocks (seeds 1000001–1002000), CPU against ROLL_ONLY on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (CPU seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 8000 | 8000 | 5579 | 0.697 | 0.687 | 0.707 |
| team SCARER | 4000 | 4000 | 2592 | 0.648 | 0.633 | 0.663 |
| class MultiTasker | 1974 | 1974 | 1430 | 0.724 | 0.704 | 0.744 |
| moving first | 4000 | 4000 | 2824 | 0.706 | 0.692 | 0.720 |
| moving second | 4000 | 4000 | 2755 | 0.689 | 0.674 | 0.703 |
| team LAUGHER | 4000 | 4000 | 2987 | 0.747 | 0.733 | 0.760 |
| class Dynamo | 1966 | 1966 | 1334 | 0.679 | 0.658 | 0.699 |
| class Dasher | 2026 | 2026 | 1525 | 0.753 | 0.733 | 0.771 |
| class Schemer | 2034 | 2034 | 1290 | 0.634 | 0.613 | 0.655 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 2017 | 1545 | 438 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
versus-ROLL_ONLY | 8000 | 99.89 | 100.00 | 62 | 98 | 202 |  60.3  45.5  49.1  43.7 | 45.1 | 50.9 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 3651 | 45.6 |
| 100 | 7664 | 95.8 |
| 150 | 7991 | 99.9 |
| 200 | 7999 | 100.0 |
| 300 | 8000 | 100.0 |
| 500 | 8000 | 100.0 |
| 1000 | 8000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 65.5 | 62 | 98 | 202 | 62 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 4052 | 2442 | 0 | 0.603 | 0.603 | 0 |
| Dynamo | 2956 | 1344 | 0 | 0.455 | 0.455 | 488 |
| MultiTasker | 2900 | 1424 | 0 | 0.491 | 0.491 | 524 |
| Schemer | 4068 | 1778 | 0 | 0.437 | 0.437 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 2012 | 1039 | 0.516 |
| Fungus (Dasher, LAUGHER, start 50) | 2116 | 1266 | 0.598 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 2072 | 916 | 0.442 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 1996 | 918 | 0.460 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 1936 | 1176 | 0.607 |
| Randall Boggs (Schemer, SCARER, start 20) | 1996 | 862 | 0.432 |
| Roz (MultiTasker, SCARER, start 100) | 1936 | 909 | 0.470 |
| Yeti (Dynamo, LAUGHER, start 100) | 1936 | 914 | 0.472 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 3605 | 0.451 | 0.451 |
| LAUGHER | 4395 | 0.549 | 0.549 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 4069 | 3931 | 0.509 | 0.509 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 4000 | 2455 | 807 | 738 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 1032 | 423 | 609 | 0 | 523 | 0.410 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 488 | 263 | 225 | 0 | 243 | 0.539 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 476 | 232 | 244 | 0 | 256 | 0.487 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 948 | 395 | 553 | 0 | 479 | 0.417 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 464 | 241 | 223 | 0 | 223 | 0.519 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 524 | 273 | 251 | 0 | 261 | 0.521 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 2072 | 792 | 1280 | 0 | 1078 | 0.382 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 984 | 518 | 466 | 0 | 500 | 0.526 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 1012 | 468 | 544 | 0 | 506 | 0.462 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 8000 | 292.9 | 319.8 | 266.1 |
| turn20 | 8000 | 461.9 | 518.0 | 405.8 |
| turn30 | 7997 | 621.1 | 726.9 | 515.3 |
| turn40 | 7871 | 817.6 | 1001.6 | 633.6 |
| turn50 | 6696 | 990.5 | 1219.0 | 762.0 |
| turn60 | 4593 | 1091.4 | 1338.0 | 844.9 |
| turn80 | 1491 | 1192.0 | 1465.8 | 918.2 |
| turn100 | 365 | 1208.7 | 1485.5 | 931.8 |
| turn125 | 58 | 1226.0 | 1494.4 | 957.5 |
| turn150 | 11 | 1085.9 | 1366.0 | 805.8 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 4052 | 73.9 | 651.4 | 237.8 | 344.0 | 1469.1 | 9.8 | 25.9 | 121.1 | 6.6 | 2.6 | 0.983 | 0.577 | 4.4 | 2.0 | 17.2 | 3.7 | 1.202 | 0.0 | 0.0 | 0.468 |
| Dynamo | 3932 | 201.5 | 1358.0 | 519.8 | 246.2 | 518.9 | 3.5 | 43.3 | 147.4 | 8.8 | 5.3 | 0.703 | 0.939 | 0.0 | 3.5 | 24.4 | 5.4 | 0.666 | 0.0 | 0.127 | 0.400 |
| MultiTasker | 3948 | 74.5 | 2451.9 | 498.6 | 353.2 | 157.8 | 1.052 | 45.2 | 231.2 | 8.8 | 5.1 | 1.009 | 1.027 | 3.7 | 3.6 | 25.5 | 5.4 | 0.261 | 0.0 | 0.130 | 0.344 |
| Schemer | 4068 | 45.5 | 1137.5 | 452.0 | 169.8 | 505.5 | 3.4 | 312.9 | 92.4 | 8.2 | 4.9 | 0.485 | 0.932 | 0.0 | 3.1 | 22.9 | 5.0 | 0.659 | 0.0 | 0.110 | 0.384 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 7957 | 0.423 |
| energyTrailerWonFromTurn40 | 7852 | 0.301 |
| energyTrailerWonFromTurn60 | 4585 | 0.243 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 6122 | 0.0 | 25.9 | 0.585 |
| Contamination Code | 3843 | 0.0 | -26.1 | 0.383 |
| Mind Scramble | 6090 | 0.0 | 0.0 | 0.458 |
| Position Swap | 8259 | 0.0 | 22.5 | 0.632 |
| Small Snatcher | 6208 | 85.4 | 0.0 | 0.480 |
| Sneaky Thief | 4081 | 167.6 | 0.0 | 0.489 |
| Super Shield | 10397 | 0.0 | 0.0 | 0.478 |
| Total Confusion | 4021 | 0.0 | 0.0 | 0.462 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 9
- longestFinished: 202
- matchesWithThreeOrMoreUnderfundedFinishVisits: 927
