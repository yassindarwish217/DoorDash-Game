# Balance run · self-MEDIUM

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy MEDIUM on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
self-MEDIUM | 3600 | 99.14 | 100.00 | 71 | 118 | 200 |  62.3  45.9  47.1  47.1 | 48.7 | 50.2 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 968 | 26.9 |
| 100 | 3178 | 88.3 |
| 150 | 3569 | 99.1 |
| 200 | 3600 | 100.0 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 75.1 | 71 | 118 | 200 | 71 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 747 | 0 | 0.623 | 0.623 | 0 |
| Dynamo | 1600 | 735 | 0 | 0.459 | 0.459 | 400 |
| MultiTasker | 1600 | 753 | 0 | 0.471 | 0.471 | 400 |
| Schemer | 1200 | 565 | 0 | 0.471 | 0.471 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 317 | 0.528 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 294 | 0.490 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 209 | 0.670 |
| Fungus (Dasher, SCARER, start 50) | 312 | 202 | 0.647 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 146 | 0.497 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 129 | 0.439 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 287 | 0.478 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 270 | 0.450 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 176 | 0.611 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 160 | 0.556 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 152 | 0.497 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 138 | 0.451 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 270 | 0.450 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 272 | 0.453 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 289 | 0.482 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 289 | 0.482 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1754 | 0.487 | 0.487 |
| LAUGHER | 1846 | 0.513 | 0.513 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1806 | 1794 | 0.502 | 0.502 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 936 | 435 | 429 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 106 | 94 | 0 | 100 | 0.530 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 138 | 62 | 0 | 94 | 0.690 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 118 | 82 | 0 | 106 | 0.590 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 78 | 122 | 0 | 92 | 0.390 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 107 | 93 | 0 | 103 | 0.535 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 94 | 106 | 0 | 104 | 0.470 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 89 | 111 | 0 | 101 | 0.445 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 98 | 102 | 0 | 102 | 0.490 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 93 | 107 | 0 | 111 | 0.465 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 69 | 131 | 0 | 87 | 0.345 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 100 | 100 | 0 | 96 | 0.500 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 112 | 88 | 0 | 98 | 0.560 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 103 | 97 | 0 | 103 | 0.515 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 91 | 109 | 0 | 99 | 0.455 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 91 | 109 | 0 | 105 | 0.455 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 68 | 132 | 0 | 108 | 0.340 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 105 | 95 | 0 | 93 | 0.525 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 94 | 106 | 0 | 104 | 0.470 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 229.2 | 232.1 | 226.3 |
| turn20 | 3600 | 344.6 | 356.0 | 333.1 |
| turn30 | 3599 | 505.2 | 553.7 | 456.6 |
| turn40 | 3583 | 727.3 | 838.1 | 616.6 |
| turn50 | 3337 | 929.7 | 1104.4 | 755.0 |
| turn60 | 2701 | 1047.9 | 1289.4 | 806.3 |
| turn80 | 1250 | 1130.4 | 1490.7 | 770.2 |
| turn100 | 451 | 1121.0 | 1578.1 | 664.0 |
| turn125 | 118 | 1080.9 | 1587.8 | 574.0 |
| turn150 | 32 | 1007.7 | 1615.7 | 399.8 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 659.6 | 171.8 | 376.0 | 1606.1 | 10.7 | 36.3 | 198.1 | 6.4 | 1.9 | 1.074 | 0.953 | 5.5 | 2.6 | 16.4 | 7.5 | 1.433 | 0.0 | 0.0 | 1.262 |
| Dynamo | 2400 | 200.0 | 1346.0 | 438.4 | 1017.0 | 1149.1 | 7.7 | 58.6 | 208.7 | 8.7 | 4.4 | 2.9 | 1.490 | 0.0 | 4.5 | 24.6 | 9.6 | 1.175 | 0.0 | 0.148 | 1.6 |
| MultiTasker | 2400 | 75.0 | 2222.4 | 439.9 | 734.7 | 555.4 | 3.7 | 55.3 | 187.0 | 8.0 | 4.8 | 2.1 | 0.886 | 5.2 | 4.3 | 24.7 | 7.3 | 0.718 | 0.0 | 0.150 | 1.458 |
| Schemer | 1200 | 44.5 | 1118.7 | 369.8 | 1099.0 | 880.9 | 5.9 | 974.0 | 89.5 | 8.4 | 3.9 | 3.1 | 1.411 | 0.0 | 4.3 | 23.3 | 9.4 | 1.035 | 0.0 | 0.130 | 1.308 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3562 | 0.482 |
| energyTrailerWonFromTurn40 | 3577 | 0.338 |
| energyTrailerWonFromTurn60 | 2697 | 0.208 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3775 | 0.0 | 26.8 | 0.525 |
| Contamination Code | 2330 | 0.0 | -26.9 | 0.338 |
| Mind Scramble | 3511 | 0.0 | 0.0 | 0.394 |
| Position Swap | 4903 | 0.0 | 27.3 | 0.583 |
| Small Snatcher | 3776 | 84.6 | 0.0 | 0.413 |
| Sneaky Thief | 2696 | 168.2 | 0.0 | 0.440 |
| Super Shield | 5776 | 0.0 | 0.0 | 0.410 |
| Total Confusion | 2480 | 0.0 | 0.0 | 0.399 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 31
- longestFinished: 200
- matchesWithThreeOrMoreUnderfundedFinishVisits: 1047
