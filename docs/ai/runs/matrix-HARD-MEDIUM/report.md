# Balance run · matrix-HARD-MEDIUM

MATRIX design, BOTH roster, 50 blocks (seeds 1000001–1000050), HARD against MEDIUM on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (HARD seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 3600 | 3600 | 2037 | 0.566 | 0.550 | 0.582 |
| team SCARER | 1800 | 1800 | 1010 | 0.561 | 0.538 | 0.584 |
| class Dynamo | 1200 | 1200 | 645 | 0.538 | 0.509 | 0.566 |
| moving first | 1800 | 1800 | 1011 | 0.562 | 0.539 | 0.584 |
| moving second | 1800 | 1800 | 1026 | 0.570 | 0.547 | 0.593 |
| team LAUGHER | 1800 | 1800 | 1027 | 0.571 | 0.548 | 0.593 |
| class Dasher | 600 | 600 | 410 | 0.683 | 0.645 | 0.719 |
| class MultiTasker | 1200 | 1200 | 665 | 0.554 | 0.526 | 0.582 |
| class Schemer | 600 | 600 | 317 | 0.528 | 0.488 | 0.568 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 578 | 881 | 341 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
matrix-HARD-MEDIUM | 3600 | 97.67 | 100.00 | 70 | 126 | 300 |  64.1  45.5  46.2  47.0 | 49.5 | 49.6 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 1072 | 29.8 |
| 100 | 3113 | 86.5 |
| 150 | 3516 | 97.7 |
| 200 | 3583 | 99.5 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 76.2 | 70 | 126 | 300 | 70 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 769 | 0 | 0.641 | 0.641 | 0 |
| Dynamo | 1600 | 728 | 0 | 0.455 | 0.455 | 400 |
| MultiTasker | 1600 | 739 | 0 | 0.462 | 0.462 | 400 |
| Schemer | 1200 | 564 | 0 | 0.470 | 0.470 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 332 | 0.553 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 293 | 0.488 |
| Fungus (Dasher, LAUGHER, start 50) | 288 | 198 | 0.688 |
| Fungus (Dasher, SCARER, start 50) | 288 | 198 | 0.688 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 312 | 151 | 0.484 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 312 | 146 | 0.468 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 259 | 0.432 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 262 | 0.437 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 312 | 188 | 0.603 |
| Mike Wazowski (Dasher, SCARER, start 100) | 312 | 185 | 0.593 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 288 | 141 | 0.490 |
| Randall Boggs (Schemer, SCARER, start 20) | 288 | 126 | 0.438 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 257 | 0.428 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 257 | 0.428 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 291 | 0.485 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 316 | 0.527 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1783 | 0.495 | 0.495 |
| LAUGHER | 1817 | 0.505 | 0.505 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1785 | 1815 | 0.496 | 0.496 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 919 | 433 | 448 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 120 | 80 | 0 | 106 | 0.600 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 140 | 60 | 0 | 104 | 0.700 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 123 | 77 | 0 | 103 | 0.615 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 79 | 121 | 0 | 87 | 0.395 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 116 | 84 | 0 | 98 | 0.580 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 106 | 94 | 0 | 102 | 0.530 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 107 | 93 | 0 | 111 | 0.535 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 77 | 123 | 0 | 105 | 0.385 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 93 | 107 | 0 | 117 | 0.465 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 64 | 136 | 0 | 90 | 0.320 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 105 | 95 | 0 | 81 | 0.525 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 100 | 100 | 0 | 100 | 0.500 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 96 | 104 | 0 | 86 | 0.480 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 93 | 107 | 0 | 97 | 0.465 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 92 | 108 | 0 | 98 | 0.460 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 71 | 129 | 0 | 111 | 0.355 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 103 | 97 | 0 | 93 | 0.515 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 98 | 102 | 0 | 96 | 0.490 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 235.9 | 236.9 | 234.9 |
| turn20 | 3600 | 356.7 | 370.2 | 343.2 |
| turn30 | 3598 | 520.9 | 565.6 | 476.2 |
| turn40 | 3579 | 749.1 | 855.4 | 642.8 |
| turn50 | 3293 | 949.2 | 1120.0 | 778.3 |
| turn60 | 2609 | 1065.5 | 1289.9 | 841.1 |
| turn80 | 1225 | 1157.7 | 1487.4 | 828.1 |
| turn100 | 511 | 1107.1 | 1529.9 | 684.3 |
| turn125 | 189 | 1058.2 | 1469.3 | 647.0 |
| turn150 | 87 | 1032.0 | 1455.4 | 608.6 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 76.0 | 641.0 | 169.1 | 372.2 | 1630.1 | 10.9 | 35.4 | 199.3 | 6.3 | 1.9 | 1.063 | 0.987 | 5.4 | 2.5 | 16.2 | 7.4 | 1.435 | 0.0 | 0.0 | 1.268 |
| Dynamo | 2400 | 200.0 | 1345.3 | 449.9 | 1067.8 | 1206.1 | 8.0 | 59.7 | 199.9 | 8.7 | 4.5 | 3.1 | 1.5 | 0.0 | 4.5 | 25.0 | 9.8 | 1.132 | 0.0 | 0.118 | 1.5 |
| MultiTasker | 2400 | 75.0 | 2224.2 | 453.8 | 820.6 | 622.7 | 4.2 | 57.8 | 184.0 | 8.0 | 4.9 | 2.3 | 0.886 | 5.5 | 4.6 | 25.3 | 7.6 | 0.767 | 0.0 | 0.117 | 1.7 |
| Schemer | 1200 | 46.0 | 1109.3 | 381.4 | 1039.2 | 853.5 | 5.7 | 944.8 | 93.8 | 8.4 | 4.0 | 3.0 | 1.436 | 0.0 | 4.3 | 23.3 | 9.5 | 1.032 | 0.0 | 0.116 | 1.428 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3564 | 0.474 |
| energyTrailerWonFromTurn40 | 3566 | 0.330 |
| energyTrailerWonFromTurn60 | 2605 | 0.228 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3364 | 0.0 | 27.7 | 0.508 |
| Contamination Code | 2322 | 0.0 | -26.5 | 0.334 |
| Mind Scramble | 3608 | 0.0 | 0.0 | 0.404 |
| Position Swap | 5135 | 0.0 | 27.8 | 0.562 |
| Small Snatcher | 4035 | 84.6 | 0.0 | 0.395 |
| Sneaky Thief | 2584 | 172.2 | 0.0 | 0.440 |
| Super Shield | 6423 | 0.0 | 0.0 | 0.399 |
| Total Confusion | 2488 | 0.0 | 0.0 | 0.395 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 84
- longestFinished: 300
- matchesWithThreeOrMoreUnderfundedFinishVisits: 1103
