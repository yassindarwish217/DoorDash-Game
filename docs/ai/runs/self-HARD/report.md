# Balance run · self-HARD

MATRIX design, BOTH roster, 50 blocks (seeds 1000001–1000050), strategy HARD on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
self-HARD | 1800 | 100.00 | 100.00 | 66 | 103 | 145 |  64.2  46.1  45.1  47.5 | 49.0 | 49.3 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 640 | 35.6 |
| 100 | 1691 | 93.9 |
| 150 | 1800 | 100.0 |
| 200 | 1800 | 100.0 |
| 300 | 1800 | 100.0 |
| 500 | 1800 | 100.0 |
| 1000 | 1800 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 69.2 | 66 | 103 | 145 | 66 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 600 | 385 | 0 | 0.642 | 0.642 | 0 |
| Dynamo | 800 | 369 | 0 | 0.461 | 0.461 | 200 |
| MultiTasker | 800 | 361 | 0 | 0.451 | 0.451 | 200 |
| Schemer | 600 | 285 | 0 | 0.475 | 0.475 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 300 | 162 | 0.540 |
| Celia Mae (MultiTasker, SCARER, start 50) | 300 | 139 | 0.463 |
| Fungus (Dasher, LAUGHER, start 50) | 144 | 97 | 0.674 |
| Fungus (Dasher, SCARER, start 50) | 144 | 101 | 0.701 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 156 | 75 | 0.481 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 156 | 79 | 0.506 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 300 | 129 | 0.430 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 300 | 140 | 0.467 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 156 | 94 | 0.603 |
| Mike Wazowski (Dasher, SCARER, start 100) | 156 | 93 | 0.596 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 144 | 75 | 0.521 |
| Randall Boggs (Schemer, SCARER, start 20) | 144 | 56 | 0.389 |
| Roz (MultiTasker, LAUGHER, start 100) | 300 | 137 | 0.457 |
| Roz (MultiTasker, SCARER, start 100) | 300 | 123 | 0.410 |
| Yeti (Dynamo, LAUGHER, start 100) | 300 | 149 | 0.497 |
| Yeti (Dynamo, SCARER, start 100) | 300 | 151 | 0.503 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 882 | 0.490 | 0.490 |
| LAUGHER | 918 | 0.510 | 0.510 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 888 | 912 | 0.493 | 0.493 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 900 | 458 | 215 | 227 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 100 | 63 | 37 | 0 | 53 | 0.630 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 100 | 69 | 31 | 0 | 51 | 0.690 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 100 | 62 | 38 | 0 | 48 | 0.620 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 100 | 43 | 57 | 0 | 43 | 0.430 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 100 | 55 | 45 | 0 | 51 | 0.550 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 100 | 55 | 45 | 0 | 47 | 0.550 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 100 | 52 | 48 | 0 | 54 | 0.520 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 100 | 42 | 58 | 0 | 52 | 0.420 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 100 | 44 | 56 | 0 | 60 | 0.440 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 100 | 30 | 70 | 0 | 52 | 0.300 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 100 | 53 | 47 | 0 | 45 | 0.530 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 100 | 47 | 53 | 0 | 49 | 0.470 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 100 | 42 | 58 | 0 | 38 | 0.420 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 100 | 46 | 54 | 0 | 48 | 0.460 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 100 | 44 | 56 | 0 | 44 | 0.440 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 100 | 36 | 64 | 0 | 54 | 0.360 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 100 | 49 | 51 | 0 | 49 | 0.490 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 100 | 50 | 50 | 0 | 50 | 0.500 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 1800 | 237.1 | 238.5 | 235.7 |
| turn20 | 1800 | 359.8 | 373.9 | 345.7 |
| turn30 | 1799 | 523.9 | 571.3 | 476.5 |
| turn40 | 1787 | 750.0 | 860.5 | 639.5 |
| turn50 | 1604 | 938.0 | 1109.6 | 766.4 |
| turn60 | 1209 | 1058.8 | 1271.6 | 845.9 |
| turn80 | 436 | 1190.5 | 1469.6 | 911.4 |
| turn100 | 122 | 1197.9 | 1571.0 | 824.8 |
| turn125 | 11 | 1323.3 | 1750.0 | 896.5 |
| turn150 | 0 | – | – | – |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 600 | 76.0 | 640.3 | 173.4 | 334.3 | 1575.0 | 10.5 | 35.7 | 202.4 | 6.3 | 1.9 | 0.955 | 1.003 | 5.5 | 2.6 | 16.4 | 7.5 | 1.422 | 0.0 | 0.0 | 1.142 |
| Dynamo | 1200 | 200.0 | 1325.7 | 442.4 | 630.0 | 777.3 | 5.2 | 55.5 | 168.1 | 8.6 | 4.4 | 1.8 | 1.423 | 0.0 | 4.2 | 23.7 | 9.5 | 0.918 | 0.0 | 0.113 | 1.056 |
| MultiTasker | 1200 | 75.0 | 2155.7 | 445.2 | 639.6 | 387.3 | 2.6 | 54.1 | 159.9 | 7.8 | 4.8 | 1.8 | 0.828 | 5.1 | 4.3 | 23.8 | 7.2 | 0.608 | 0.0 | 0.111 | 1.035 |
| Schemer | 600 | 46.0 | 1105.2 | 378.8 | 698.8 | 687.8 | 4.6 | 751.3 | 96.7 | 8.3 | 3.9 | 2.0 | 1.397 | 0.0 | 4.2 | 22.5 | 9.3 | 0.892 | 0.0 | 0.122 | 1.080 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 1780 | 0.470 |
| energyTrailerWonFromTurn40 | 1782 | 0.321 |
| energyTrailerWonFromTurn60 | 1204 | 0.238 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 1596 | 0.0 | 27.6 | 0.507 |
| Contamination Code | 1138 | 0.0 | -26.5 | 0.311 |
| Mind Scramble | 1721 | 0.0 | 0.0 | 0.395 |
| Position Swap | 2413 | 0.0 | 28.6 | 0.585 |
| Small Snatcher | 1899 | 84.0 | 0.0 | 0.400 |
| Sneaky Thief | 1235 | 171.5 | 0.0 | 0.427 |
| Super Shield | 3073 | 0.0 | 0.0 | 0.388 |
| Total Confusion | 1191 | 0.0 | 0.0 | 0.393 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 0
- longestFinished: 145
- matchesWithThreeOrMoreUnderfundedFinishVisits: 408
