# Balance run · ablate-recharge-sweep finishRecharge=100

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=finishRecharge=100, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=100, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
ablate-recharge-sweep finishRecharge=100 | 3600 | 93.67 | 100.00 | 66 | 187 | 393 |  32.4  54.3  56.6  53.0 | 51.7 | 52.5 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 1300 | 36.1 |
| 100 | 3219 | 89.4 |
| 150 | 3372 | 93.7 |
| 200 | 3435 | 95.4 |
| 300 | 3585 | 99.6 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 77.6 | 66 | 187 | 393 | 66 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 389 | 0 | 0.324 | 0.324 | 0 |
| Dynamo | 1600 | 869 | 0 | 0.543 | 0.543 | 400 |
| MultiTasker | 1600 | 906 | 0 | 0.566 | 0.566 | 400 |
| Schemer | 1200 | 636 | 0 | 0.530 | 0.530 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 304 | 0.507 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 323 | 0.538 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 103 | 0.330 |
| Fungus (Dasher, SCARER, start 50) | 312 | 110 | 0.353 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 163 | 0.554 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 166 | 0.565 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 346 | 0.577 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 362 | 0.603 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 83 | 0.288 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 93 | 0.323 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 138 | 0.451 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 169 | 0.552 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 333 | 0.555 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 346 | 0.577 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 267 | 0.445 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 294 | 0.490 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1863 | 0.518 | 0.518 |
| LAUGHER | 1737 | 0.483 | 0.483 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1889 | 1711 | 0.525 | 0.525 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 925 | 482 | 393 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 61 | 139 | 0 | 105 | 0.305 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 64 | 136 | 0 | 100 | 0.320 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 78 | 122 | 0 | 108 | 0.390 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 139 | 61 | 0 | 101 | 0.695 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 97 | 103 | 0 | 105 | 0.485 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 119 | 81 | 0 | 103 | 0.595 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 96 | 104 | 0 | 108 | 0.480 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 104 | 96 | 0 | 112 | 0.520 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 101 | 99 | 0 | 109 | 0.505 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 138 | 62 | 0 | 104 | 0.690 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 96 | 104 | 0 | 106 | 0.480 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 100 | 100 | 0 | 108 | 0.500 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 107 | 93 | 0 | 111 | 0.535 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 108 | 92 | 0 | 96 | 0.540 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 120 | 80 | 0 | 100 | 0.600 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 137 | 63 | 0 | 111 | 0.685 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 114 | 86 | 0 | 98 | 0.570 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 84 | 116 | 0 | 104 | 0.420 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 424.8 | 450.8 | 398.8 |
| turn20 | 3600 | 710.4 | 777.4 | 643.5 |
| turn30 | 3590 | 977.6 | 1076.0 | 879.2 |
| turn40 | 3547 | 1211.2 | 1325.7 | 1096.7 |
| turn50 | 3163 | 1373.1 | 1498.5 | 1247.6 |
| turn60 | 2386 | 1474.2 | 1613.6 | 1334.9 |
| turn80 | 930 | 1485.1 | 1680.1 | 1290.1 |
| turn100 | 396 | 1421.5 | 1690.7 | 1152.3 |
| turn125 | 254 | 1347.8 | 1684.2 | 1011.5 |
| turn150 | 230 | 1306.7 | 1688.4 | 924.9 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 766.5 | 113.8 | 747.0 | 2086.9 | 20.9 | 24.9 | 855.5 | 7.5 | 1.332 | 2.1 | 0.556 | 7.4 | 1.6 | 15.0 | 7.2 | 1.362 | 0.0 | 0.0 | 0.835 |
| Dynamo | 2400 | 200.0 | 1741.4 | 346.8 | 416.6 | 588.5 | 5.9 | 55.1 | 428.7 | 11.3 | 3.4 | 1.190 | 1.081 | 0.0 | 3.7 | 24.3 | 10.8 | 0.630 | 0.0 | 0.187 | 0.831 |
| MultiTasker | 2400 | 75.0 | 3120.6 | 321.9 | 827.6 | 144.8 | 1.448 | 51.3 | 300.2 | 11.2 | 3.2 | 2.4 | 1.076 | 6.0 | 3.7 | 24.4 | 10.1 | 0.140 | 0.0 | 0.175 | 0.515 |
| Schemer | 1200 | 44.5 | 1454.3 | 315.1 | 4507.7 | 1824.2 | 18.2 | 2976.5 | 78.5 | 10.9 | 3.2 | 12.9 | 1.061 | 0.0 | 3.7 | 23.8 | 10.4 | 0.759 | 0.0 | 0.165 | 0.913 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3597 | 0.400 |
| energyTrailerWonFromTurn40 | 3544 | 0.380 |
| energyTrailerWonFromTurn60 | 2383 | 0.324 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3211 | 0.0 | 24.9 | 0.583 |
| Contamination Code | 1913 | 0.0 | -26.0 | 0.358 |
| Mind Scramble | 2941 | 0.0 | 0.0 | 0.468 |
| Position Swap | 4046 | 0.0 | 24.0 | 0.630 |
| Small Snatcher | 3156 | 92.2 | 0.0 | 0.472 |
| Sneaky Thief | 2269 | 182.2 | 0.0 | 0.484 |
| Super Shield | 4734 | 0.0 | 0.0 | 0.475 |
| Total Confusion | 2046 | 0.0 | 0.0 | 0.443 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 228
- longestFinished: 393
- matchesWithThreeOrMoreUnderfundedFinishVisits: 444
