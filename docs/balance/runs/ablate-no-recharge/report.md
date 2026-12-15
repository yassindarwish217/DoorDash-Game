# Balance run · ablate-no-recharge

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=0, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
ablate-no-recharge | 3600 | 85.39 | 99.78 | 90 | 205 | 684 |  14.1  47.1  72.1  60.3 | 53.2 | 49.7 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 632 | 17.6 |
| 100 | 2072 | 57.6 |
| 150 | 3074 | 85.4 |
| 200 | 3397 | 94.4 |
| 300 | 3566 | 99.1 |
| 500 | 3589 | 99.7 |
| 1000 | 3592 | 99.8 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 103.7 | 90 | 205 | 684 | 90 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 169 | 1 | 0.141 | 0.141 | 0 |
| Dynamo | 1600 | 752 | 5 | 0.470 | 0.471 | 400 |
| MultiTasker | 1600 | 1151 | 4 | 0.719 | 0.721 | 400 |
| Schemer | 1200 | 723 | 0 | 0.603 | 0.603 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 370 | 0.620 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 353 | 0.588 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 31 | 0.100 |
| Fungus (Dasher, SCARER, start 50) | 312 | 52 | 0.167 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 168 | 0.571 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 197 | 0.670 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 320 | 0.534 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 357 | 0.601 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 29 | 0.101 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 57 | 0.198 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 156 | 0.510 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 202 | 0.660 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 413 | 0.689 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 415 | 0.692 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 193 | 0.323 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 279 | 0.467 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1912 | 0.531 | 0.532 |
| LAUGHER | 1680 | 0.467 | 0.468 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1787 | 1805 | 0.496 | 0.497 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 1089 | 347 | 356 | 8 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 48 | 152 | 0 | 98 | 0.240 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 33 | 167 | 0 | 103 | 0.165 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 28 | 172 | 0 | 98 | 0.140 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 176 | 23 | 1 | 102 | 0.884 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 108 | 91 | 1 | 98 | 0.543 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 113 | 85 | 2 | 98 | 0.571 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 63 | 136 | 1 | 92 | 0.317 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 68 | 129 | 3 | 103 | 0.345 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 108 | 92 | 0 | 96 | 0.540 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 179 | 21 | 0 | 97 | 0.895 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 123 | 77 | 0 | 93 | 0.615 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 141 | 59 | 0 | 107 | 0.705 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 90 | 110 | 0 | 108 | 0.450 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 95 | 105 | 0 | 97 | 0.475 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 140 | 60 | 0 | 102 | 0.700 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 184 | 16 | 0 | 100 | 0.920 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 151 | 49 | 0 | 93 | 0.755 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 64 | 136 | 0 | 102 | 0.320 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 434.4 | 477.8 | 390.8 |
| turn20 | 3600 | 758.7 | 845.7 | 671.8 |
| turn30 | 3600 | 1041.2 | 1166.4 | 916.8 |
| turn40 | 3581 | 1253.0 | 1398.9 | 1107.9 |
| turn50 | 3375 | 1383.8 | 1538.4 | 1229.5 |
| turn60 | 3015 | 1468.4 | 1623.9 | 1313.7 |
| turn80 | 2144 | 1559.6 | 1713.2 | 1408.1 |
| turn100 | 1562 | 1617.1 | 1769.9 | 1467.9 |
| turn125 | 938 | 1646.8 | 1814.7 | 1484.1 |
| turn150 | 540 | 1640.3 | 1822.5 | 1464.6 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 1636.3 | 216.7 | 1.8 | 0.0 | 0.0 | 101.5 | 246.3 | 15.9 | 2.2 | 0.005 | 2.3 | 8.1 | 7.9 | 53.2 | 21.0 | 2.8 | 2.7 | 0.035 | 0.979 |
| Dynamo | 2400 | 200.0 | 2235.2 | 436.1 | 144.5 | 0.0 | 0.0 | 94.2 | 231.0 | 14.5 | 4.3 | 0.413 | 2.1 | 0.0 | 7.4 | 42.9 | 16.7 | 0.912 | 0.870 | 0.269 | 0.833 |
| MultiTasker | 2400 | 75.0 | 3567.0 | 371.0 | 1139.1 | 0.0 | 0.0 | 69.8 | 246.5 | 12.8 | 3.7 | 3.3 | 1.5 | 8.6 | 5.3 | 33.2 | 12.8 | 0.196 | 0.185 | 0.214 | 0.675 |
| Schemer | 1200 | 44.5 | 1985.1 | 418.1 | 393.8 | 0.0 | 0.0 | 757.3 | 160.4 | 14.9 | 4.2 | 1.125 | 2.2 | 0.0 | 7.9 | 45.5 | 17.6 | 0.877 | 0.833 | 0.282 | 0.944 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3586 | 0.356 |
| energyTrailerWonFromTurn40 | 3568 | 0.323 |
| energyTrailerWonFromTurn60 | 3003 | 0.285 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 6152 | 0.0 | 26.0 | 0.516 |
| Contamination Code | 4091 | 0.0 | -25.6 | 0.452 |
| Mind Scramble | 6088 | 0.0 | 0.0 | 0.490 |
| Position Swap | 8231 | 0.0 | 30.1 | 0.532 |
| Small Snatcher | 6346 | 86.0 | 0.0 | 0.504 |
| Sneaky Thief | 4305 | 171.1 | 0.0 | 0.542 |
| Super Shield | 10160 | 0.0 | 0.0 | 0.493 |
| Total Confusion | 4161 | 0.0 | 0.0 | 0.462 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 8
- longerThan150: 526
- longestFinished: 684
- matchesWithThreeOrMoreUnderfundedFinishVisits: 1047
