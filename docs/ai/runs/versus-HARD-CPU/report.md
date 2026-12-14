# Balance run · versus-HARD-CPU

SAMPLED design, STANDARD roster, 500 blocks (seeds 1000001–1000500), HARD against CPU on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (HARD seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2000 | 2000 | 1223 | 0.612 | 0.590 | 0.633 |
| team SCARER | 1000 | 1000 | 596 | 0.596 | 0.565 | 0.626 |
| class MultiTasker | 494 | 494 | 278 | 0.563 | 0.519 | 0.606 |
| moving first | 1000 | 1000 | 628 | 0.628 | 0.598 | 0.657 |
| moving second | 1000 | 1000 | 595 | 0.595 | 0.564 | 0.625 |
| team LAUGHER | 1000 | 1000 | 627 | 0.627 | 0.597 | 0.656 |
| class Dynamo | 508 | 508 | 293 | 0.577 | 0.533 | 0.619 |
| class Dasher | 494 | 494 | 341 | 0.690 | 0.648 | 0.729 |
| class Schemer | 504 | 504 | 311 | 0.617 | 0.574 | 0.658 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 389 | 445 | 166 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
versus-HARD-CPU | 2000 | 99.90 | 100.00 | 61 | 96 | 158 |  53.8  45.1  51.2  48.8 | 48.4 | 51.7 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 991 | 49.6 |
| 100 | 1924 | 96.2 |
| 150 | 1998 | 99.9 |
| 200 | 2000 | 100.0 |
| 300 | 2000 | 100.0 |
| 500 | 2000 | 100.0 |
| 1000 | 2000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 64.0 | 61 | 96 | 158 | 61 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 532 | 0 | 0.538 | 0.538 | 0 |
| Dynamo | 712 | 321 | 0 | 0.451 | 0.451 | 152 |
| MultiTasker | 724 | 371 | 0 | 0.512 | 0.512 | 132 |
| Schemer | 1008 | 492 | 0 | 0.488 | 0.488 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 516 | 265 | 0.514 |
| Fungus (Dasher, LAUGHER, start 50) | 584 | 316 | 0.541 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 492 | 242 | 0.492 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 520 | 239 | 0.460 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 404 | 216 | 0.535 |
| Randall Boggs (Schemer, SCARER, start 20) | 516 | 250 | 0.484 |
| Roz (MultiTasker, SCARER, start 100) | 472 | 238 | 0.504 |
| Yeti (Dynamo, LAUGHER, start 100) | 496 | 234 | 0.472 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 969 | 0.485 | 0.485 |
| LAUGHER | 1031 | 0.516 | 0.516 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1033 | 967 | 0.517 | 0.517 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1000 | 555 | 239 | 206 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 101 | 135 | 0 | 125 | 0.428 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 152 | 72 | 80 | 0 | 70 | 0.474 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 66 | 66 | 0 | 66 | 0.500 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 112 | 124 | 0 | 126 | 0.475 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 104 | 59 | 45 | 0 | 53 | 0.567 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 67 | 65 | 0 | 69 | 0.508 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 516 | 243 | 273 | 0 | 271 | 0.471 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 240 | 131 | 109 | 0 | 125 | 0.546 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 252 | 118 | 134 | 0 | 128 | 0.468 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2000 | 303.2 | 298.9 | 307.6 |
| turn20 | 1999 | 492.8 | 491.5 | 494.1 |
| turn30 | 1997 | 711.1 | 745.0 | 677.2 |
| turn40 | 1966 | 963.6 | 1060.1 | 867.0 |
| turn50 | 1649 | 1153.3 | 1316.2 | 990.4 |
| turn60 | 1071 | 1237.9 | 1441.7 | 1034.0 |
| turn80 | 327 | 1288.9 | 1576.4 | 1001.4 |
| turn100 | 81 | 1237.6 | 1599.4 | 875.8 |
| turn125 | 6 | 1496.3 | 1612.7 | 1380.0 |
| turn150 | 2 | 1095.0 | 1522.5 | 667.5 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 70.4 | 706.1 | 109.9 | 533.5 | 1560.4 | 10.4 | 28.7 | 227.0 | 7.2 | 1.252 | 1.5 | 0.719 | 6.1 | 2.2 | 15.6 | 7.2 | 1.311 | 0.0 | 0.0 | 0.895 |
| Dynamo | 1016 | 202.4 | 1518.4 | 358.4 | 718.3 | 621.6 | 4.1 | 49.8 | 190.9 | 9.8 | 3.6 | 2.1 | 1.196 | 0.0 | 3.8 | 23.5 | 10.1 | 0.786 | 0.0 | 0.130 | 0.930 |
| MultiTasker | 988 | 73.9 | 2584.5 | 355.8 | 650.4 | 188.6 | 1.257 | 47.1 | 179.5 | 9.3 | 3.7 | 1.9 | 0.961 | 5.2 | 3.8 | 23.4 | 8.4 | 0.333 | 0.0 | 0.130 | 0.686 |
| Schemer | 1008 | 44.4 | 1258.0 | 313.2 | 592.0 | 541.5 | 3.6 | 629.5 | 86.8 | 9.1 | 3.3 | 1.7 | 1.156 | 0.0 | 3.5 | 21.8 | 9.3 | 0.731 | 0.0 | 0.128 | 0.736 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 1988 | 0.509 |
| energyTrailerWonFromTurn40 | 1964 | 0.372 |
| energyTrailerWonFromTurn60 | 1071 | 0.283 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 1673 | 0.0 | 25.9 | 0.564 |
| Contamination Code | 1104 | 0.0 | -26.3 | 0.314 |
| Mind Scramble | 1690 | 0.0 | 0.0 | 0.400 |
| Position Swap | 2267 | 0.0 | 26.0 | 0.627 |
| Small Snatcher | 1595 | 87.6 | 0.0 | 0.431 |
| Sneaky Thief | 1191 | 173.8 | 0.0 | 0.476 |
| Super Shield | 2737 | 0.0 | 0.0 | 0.446 |
| Total Confusion | 1032 | 0.0 | 0.0 | 0.414 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 2
- longestFinished: 158
- matchesWithThreeOrMoreUnderfundedFinishVisits: 328
