# Balance run · ablate-recharge-sweep finishRecharge=50

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=finishRecharge=50, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=50, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
ablate-recharge-sweep finishRecharge=50 | 3600 | 92.58 | 100.00 | 72 | 406 | 665 |  29.8  49.8  65.4  49.9 | 51.8 | 52.1 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 954 | 26.5 |
| 100 | 3093 | 85.9 |
| 150 | 3333 | 92.6 |
| 200 | 3338 | 92.7 |
| 300 | 3354 | 93.2 |
| 500 | 3534 | 98.2 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 98.8 | 72 | 406 | 665 | 72 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 358 | 0 | 0.298 | 0.298 | 0 |
| Dynamo | 1600 | 797 | 0 | 0.498 | 0.498 | 400 |
| MultiTasker | 1600 | 1046 | 0 | 0.654 | 0.654 | 400 |
| Schemer | 1200 | 599 | 0 | 0.499 | 0.499 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 342 | 0.570 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 352 | 0.587 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 89 | 0.285 |
| Fungus (Dasher, SCARER, start 50) | 312 | 94 | 0.301 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 148 | 0.503 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 158 | 0.537 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 329 | 0.548 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 350 | 0.583 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 87 | 0.302 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 88 | 0.306 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 129 | 0.422 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 164 | 0.536 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 377 | 0.628 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 375 | 0.625 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 235 | 0.392 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 283 | 0.472 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1864 | 0.518 | 0.518 |
| LAUGHER | 1736 | 0.482 | 0.482 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1874 | 1726 | 0.521 | 0.521 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 964 | 455 | 381 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 69 | 131 | 0 | 119 | 0.345 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 38 | 162 | 0 | 102 | 0.190 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 75 | 125 | 0 | 107 | 0.375 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 134 | 66 | 0 | 104 | 0.670 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 97 | 103 | 0 | 113 | 0.485 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 125 | 75 | 0 | 101 | 0.625 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 77 | 123 | 0 | 113 | 0.385 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 91 | 109 | 0 | 107 | 0.455 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 109 | 91 | 0 | 105 | 0.545 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 154 | 46 | 0 | 104 | 0.770 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 105 | 95 | 0 | 103 | 0.525 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 118 | 82 | 0 | 102 | 0.590 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 108 | 92 | 0 | 110 | 0.540 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 103 | 97 | 0 | 97 | 0.515 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 139 | 61 | 0 | 95 | 0.695 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 136 | 64 | 0 | 88 | 0.680 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 122 | 78 | 0 | 100 | 0.610 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 64 | 136 | 0 | 104 | 0.320 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 434.4 | 468.9 | 399.8 |
| turn20 | 3600 | 758.7 | 833.2 | 684.3 |
| turn30 | 3599 | 1042.3 | 1153.1 | 931.5 |
| turn40 | 3570 | 1258.5 | 1392.0 | 1124.9 |
| turn50 | 3277 | 1395.1 | 1535.5 | 1254.8 |
| turn60 | 2718 | 1484.5 | 1630.4 | 1338.5 |
| turn80 | 1257 | 1516.8 | 1696.5 | 1337.2 |
| turn100 | 521 | 1481.0 | 1708.8 | 1253.2 |
| turn125 | 309 | 1477.4 | 1713.7 | 1241.1 |
| turn150 | 268 | 1460.8 | 1708.0 | 1213.6 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 959.5 | 159.1 | 0.0 | 1637.3 | 32.7 | 34.6 | 1092.6 | 9.3 | 1.6 | 0.0 | 0.668 | 2.1 | 2.2 | 19.6 | 9.4 | 1.228 | 0.0 | 0.0 | 0.880 |
| Dynamo | 2400 | 200.0 | 1769.6 | 351.5 | 399.0 | 591.2 | 11.8 | 56.9 | 490.6 | 11.5 | 3.5 | 1.140 | 1.114 | 0.0 | 3.9 | 25.0 | 11.0 | 0.665 | 0.0 | 0.190 | 0.797 |
| MultiTasker | 2400 | 75.0 | 3190.0 | 327.5 | 884.0 | 167.6 | 3.4 | 53.7 | 332.8 | 11.5 | 3.3 | 2.5 | 1.123 | 6.4 | 3.9 | 25.2 | 10.4 | 0.151 | 0.0 | 0.179 | 0.524 |
| Schemer | 1200 | 44.5 | 1483.1 | 315.6 | 5598.3 | 2231.3 | 44.6 | 3636.2 | 85.4 | 11.1 | 3.2 | 16.0 | 1.091 | 0.0 | 3.8 | 24.5 | 10.7 | 0.794 | 0.0 | 0.168 | 0.908 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3594 | 0.371 |
| energyTrailerWonFromTurn40 | 3567 | 0.322 |
| energyTrailerWonFromTurn60 | 2712 | 0.274 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3400 | 0.0 | 25.2 | 0.550 |
| Contamination Code | 2022 | 0.0 | -26.2 | 0.391 |
| Mind Scramble | 3127 | 0.0 | 0.0 | 0.472 |
| Position Swap | 4298 | 0.0 | 23.0 | 0.575 |
| Small Snatcher | 3344 | 92.2 | 0.0 | 0.502 |
| Sneaky Thief | 2418 | 184.2 | 0.0 | 0.518 |
| Super Shield | 5021 | 0.0 | 0.0 | 0.488 |
| Total Confusion | 2171 | 0.0 | 0.0 | 0.447 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 267
- longestFinished: 665
- matchesWithThreeOrMoreUnderfundedFinishVisits: 410
