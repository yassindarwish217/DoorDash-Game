# Balance run · ablate-recharge-sweep finishRecharge=150

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=finishRecharge=150, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
ablate-recharge-sweep finishRecharge=150 | 3600 | 99.97 | 100.00 | 62 | 94 | 184 |  55.3  50.4  47.2  48.0 | 51.8 | 52.0 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 1645 | 45.7 |
| 100 | 3500 | 97.2 |
| 150 | 3599 | 100.0 |
| 200 | 3600 | 100.0 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 64.4 | 62 | 94 | 184 | 62 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 663 | 0 | 0.553 | 0.553 | 0 |
| Dynamo | 1600 | 806 | 0 | 0.504 | 0.504 | 400 |
| MultiTasker | 1600 | 755 | 0 | 0.472 | 0.472 | 400 |
| Schemer | 1200 | 576 | 0 | 0.480 | 0.480 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 289 | 0.482 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 309 | 0.515 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 177 | 0.567 |
| Fungus (Dasher, SCARER, start 50) | 312 | 189 | 0.606 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 148 | 0.503 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 146 | 0.497 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 298 | 0.497 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 325 | 0.542 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 150 | 0.521 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 147 | 0.510 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 130 | 0.425 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 152 | 0.497 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 270 | 0.450 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 287 | 0.478 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 274 | 0.457 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 309 | 0.515 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1864 | 0.518 | 0.518 |
| LAUGHER | 1736 | 0.482 | 0.482 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1872 | 1728 | 0.520 | 0.520 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 912 | 480 | 408 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 108 | 92 | 0 | 94 | 0.540 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 112 | 88 | 0 | 108 | 0.560 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 116 | 84 | 0 | 106 | 0.580 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 96 | 104 | 0 | 102 | 0.480 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 104 | 96 | 0 | 104 | 0.520 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 118 | 82 | 0 | 96 | 0.590 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 110 | 90 | 0 | 110 | 0.550 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 111 | 89 | 0 | 111 | 0.555 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 95 | 105 | 0 | 107 | 0.475 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 87 | 113 | 0 | 105 | 0.435 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 90 | 110 | 0 | 104 | 0.450 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 91 | 109 | 0 | 103 | 0.455 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 108 | 92 | 0 | 110 | 0.540 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 109 | 91 | 0 | 97 | 0.545 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 111 | 89 | 0 | 103 | 0.555 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 90 | 110 | 0 | 116 | 0.450 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 117 | 83 | 0 | 93 | 0.585 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 91 | 109 | 0 | 103 | 0.455 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 424.8 | 424.4 | 425.2 |
| turn20 | 3600 | 710.7 | 718.1 | 703.2 |
| turn30 | 3589 | 987.1 | 1008.1 | 966.1 |
| turn40 | 3513 | 1242.1 | 1290.3 | 1193.9 |
| turn50 | 2994 | 1401.6 | 1494.7 | 1308.5 |
| turn60 | 2051 | 1483.0 | 1607.0 | 1359.1 |
| turn80 | 588 | 1533.4 | 1691.3 | 1375.6 |
| turn100 | 114 | 1505.5 | 1707.4 | 1303.5 |
| turn125 | 17 | 1274.6 | 1723.4 | 825.9 |
| turn150 | 1 | 1228.5 | 1485.0 | 972.0 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 759.2 | 113.6 | 738.2 | 1575.9 | 10.5 | 24.6 | 151.8 | 7.4 | 1.325 | 2.1 | 0.550 | 7.2 | 1.6 | 14.8 | 7.1 | 1.281 | 0.0 | 0.0 | 1.176 |
| Dynamo | 2400 | 200.0 | 1721.6 | 342.7 | 510.0 | 356.9 | 2.4 | 53.9 | 134.2 | 11.1 | 3.4 | 1.457 | 1.061 | 0.0 | 3.7 | 23.9 | 10.7 | 0.593 | 0.0 | 0.186 | 0.867 |
| MultiTasker | 2400 | 75.0 | 3058.8 | 315.0 | 779.9 | 44.6 | 0.298 | 49.4 | 192.6 | 11.0 | 3.2 | 2.2 | 1.046 | 5.7 | 3.6 | 23.8 | 9.9 | 0.127 | 0.0 | 0.175 | 0.505 |
| Schemer | 1200 | 44.5 | 1407.2 | 302.9 | 372.2 | 353.5 | 2.4 | 475.1 | 74.3 | 10.6 | 3.1 | 1.063 | 0.982 | 0.0 | 3.4 | 22.6 | 10.0 | 0.601 | 0.0 | 0.165 | 1.015 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3597 | 0.487 |
| energyTrailerWonFromTurn40 | 3510 | 0.448 |
| energyTrailerWonFromTurn60 | 2049 | 0.355 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3140 | 0.0 | 24.8 | 0.575 |
| Contamination Code | 1856 | 0.0 | -25.9 | 0.338 |
| Mind Scramble | 2848 | 0.0 | 0.0 | 0.447 |
| Position Swap | 3892 | 0.0 | 23.5 | 0.639 |
| Small Snatcher | 3046 | 92.3 | 0.0 | 0.445 |
| Sneaky Thief | 2195 | 181.8 | 0.0 | 0.459 |
| Super Shield | 4587 | 0.0 | 0.0 | 0.456 |
| Total Confusion | 1982 | 0.0 | 0.0 | 0.424 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 1
- longestFinished: 184
- matchesWithThreeOrMoreUnderfundedFinishVisits: 330
