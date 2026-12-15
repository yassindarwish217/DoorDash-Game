# Balance run · ablate-recharge-sweep finishRecharge=300

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=finishRecharge=300, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=300, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
ablate-recharge-sweep finishRecharge=300 | 3600 | 99.89 | 100.00 | 57 | 97 | 162 |  78.1  48.7  37.8  40.0 | 52.3 | 51.2 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 2048 | 56.9 |
| 100 | 3461 | 96.1 |
| 150 | 3596 | 99.9 |
| 200 | 3600 | 100.0 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 60.3 | 57 | 97 | 162 | 57 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 937 | 0 | 0.781 | 0.781 | 0 |
| Dynamo | 1600 | 779 | 0 | 0.487 | 0.487 | 400 |
| MultiTasker | 1600 | 604 | 0 | 0.378 | 0.378 | 400 |
| Schemer | 1200 | 480 | 0 | 0.400 | 0.400 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 264 | 0.440 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 295 | 0.492 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 246 | 0.788 |
| Fungus (Dasher, SCARER, start 50) | 312 | 252 | 0.808 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 121 | 0.412 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 117 | 0.398 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 257 | 0.428 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 295 | 0.492 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 217 | 0.753 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 222 | 0.771 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 105 | 0.343 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 137 | 0.448 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 214 | 0.357 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 231 | 0.385 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 293 | 0.488 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 334 | 0.557 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1883 | 0.523 | 0.523 |
| LAUGHER | 1717 | 0.477 | 0.477 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1843 | 1757 | 0.512 | 0.512 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 983 | 430 | 387 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 153 | 47 | 0 | 97 | 0.765 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 162 | 38 | 0 | 96 | 0.810 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 159 | 41 | 0 | 101 | 0.795 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 56 | 144 | 0 | 102 | 0.280 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 105 | 95 | 0 | 103 | 0.525 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 120 | 80 | 0 | 96 | 0.600 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 118 | 82 | 0 | 106 | 0.590 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 119 | 81 | 0 | 109 | 0.595 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 111 | 89 | 0 | 111 | 0.555 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 39 | 161 | 0 | 107 | 0.195 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 85 | 115 | 0 | 107 | 0.425 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 82 | 118 | 0 | 102 | 0.410 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 106 | 94 | 0 | 108 | 0.530 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 110 | 90 | 0 | 96 | 0.550 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 104 | 96 | 0 | 102 | 0.520 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 42 | 158 | 0 | 106 | 0.210 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 105 | 95 | 0 | 95 | 0.525 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 107 | 93 | 0 | 99 | 0.535 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 424.8 | 398.2 | 451.4 |
| turn20 | 3600 | 711.4 | 660.6 | 762.2 |
| turn30 | 3559 | 1009.4 | 971.8 | 1047.1 |
| turn40 | 3193 | 1268.7 | 1287.5 | 1249.8 |
| turn50 | 2448 | 1427.6 | 1484.8 | 1370.5 |
| turn60 | 1633 | 1507.8 | 1599.6 | 1416.1 |
| turn80 | 534 | 1517.1 | 1660.6 | 1373.7 |
| turn100 | 151 | 1379.6 | 1668.1 | 1091.1 |
| turn125 | 33 | 1194.4 | 1574.7 | 814.1 |
| turn150 | 4 | 1135.9 | 1594.8 | 677.0 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 744.8 | 110.4 | 662.1 | 1672.5 | 5.6 | 23.5 | 80.0 | 7.2 | 1.288 | 1.9 | 0.537 | 6.8 | 1.6 | 14.3 | 6.9 | 1.132 | 0.0 | 0.0 | 1.8 |
| Dynamo | 2400 | 200.0 | 1685.3 | 332.9 | 811.9 | 663.8 | 2.2 | 52.3 | 114.5 | 10.9 | 3.3 | 2.3 | 1.014 | 0.0 | 3.5 | 23.2 | 10.4 | 0.538 | 0.0 | 0.185 | 1.178 |
| MultiTasker | 2400 | 75.0 | 2971.7 | 304.4 | 719.7 | 48.1 | 0.160 | 47.8 | 180.2 | 10.7 | 3.1 | 2.1 | 1.009 | 5.4 | 3.5 | 22.9 | 9.6 | 0.110 | 0.0 | 0.174 | 0.572 |
| Schemer | 1200 | 44.5 | 1322.2 | 279.9 | 99.5 | 273.3 | 0.911 | 286.6 | 67.6 | 9.9 | 2.9 | 0.284 | 0.903 | 0.0 | 3.2 | 20.8 | 9.3 | 0.428 | 0.0 | 0.163 | 1.263 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3597 | 0.570 |
| energyTrailerWonFromTurn40 | 3191 | 0.479 |
| energyTrailerWonFromTurn60 | 1632 | 0.392 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3023 | 0.0 | 24.6 | 0.560 |
| Contamination Code | 1761 | 0.0 | -25.7 | 0.332 |
| Mind Scramble | 2702 | 0.0 | 0.0 | 0.442 |
| Position Swap | 3689 | 0.0 | 22.4 | 0.644 |
| Small Snatcher | 2927 | 92.1 | 0.0 | 0.430 |
| Sneaky Thief | 2107 | 181.8 | 0.0 | 0.456 |
| Super Shield | 4391 | 0.0 | 0.0 | 0.448 |
| Total Confusion | 1903 | 0.0 | 0.0 | 0.434 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 4
- longestFinished: 162
- matchesWithThreeOrMoreUnderfundedFinishVisits: 160
