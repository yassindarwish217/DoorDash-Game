# Balance run · strategy-ROLL_ONLY

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy ROLL_ONLY on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
strategy-ROLL_ONLY | 3600 | 98.83 | 100.00 | 75 | 126 | 237 |  75.6  45.2  40.8  43.1 | 49.3 | 49.8 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 740 | 20.6 |
| 100 | 3019 | 83.9 |
| 150 | 3558 | 98.8 |
| 200 | 3596 | 99.9 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 79.4 | 75 | 126 | 237 | 75 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 907 | 0 | 0.756 | 0.756 | 0 |
| Dynamo | 1600 | 723 | 0 | 0.452 | 0.452 | 400 |
| MultiTasker | 1600 | 653 | 0 | 0.408 | 0.408 | 400 |
| Schemer | 1200 | 517 | 0 | 0.431 | 0.431 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 294 | 0.490 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 290 | 0.483 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 238 | 0.763 |
| Fungus (Dasher, SCARER, start 50) | 312 | 240 | 0.769 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 132 | 0.449 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 132 | 0.449 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 269 | 0.448 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 258 | 0.430 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 214 | 0.743 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 215 | 0.747 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 130 | 0.425 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 123 | 0.402 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 238 | 0.397 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 231 | 0.385 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 310 | 0.517 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 286 | 0.477 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1775 | 0.493 | 0.493 |
| LAUGHER | 1825 | 0.507 | 0.507 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1791 | 1809 | 0.498 | 0.498 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 939 | 426 | 435 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 140 | 60 | 0 | 96 | 0.700 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 159 | 41 | 0 | 93 | 0.795 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 156 | 44 | 0 | 98 | 0.780 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 56 | 144 | 0 | 96 | 0.280 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 93 | 107 | 0 | 91 | 0.465 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 96 | 104 | 0 | 98 | 0.480 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 104 | 96 | 0 | 110 | 0.520 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 106 | 94 | 0 | 106 | 0.530 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 89 | 111 | 0 | 103 | 0.445 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 50 | 150 | 0 | 94 | 0.250 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 98 | 102 | 0 | 108 | 0.490 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 90 | 110 | 0 | 108 | 0.450 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 99 | 101 | 0 | 105 | 0.495 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 91 | 109 | 0 | 101 | 0.455 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 93 | 107 | 0 | 95 | 0.465 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 42 | 158 | 0 | 100 | 0.210 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 104 | 96 | 0 | 100 | 0.520 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 109 | 91 | 0 | 89 | 0.545 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 226.7 | 213.7 | 239.8 |
| turn20 | 3600 | 319.9 | 306.3 | 333.4 |
| turn30 | 3600 | 388.4 | 383.0 | 393.8 |
| turn40 | 3586 | 474.4 | 504.2 | 444.7 |
| turn50 | 3425 | 584.5 | 674.6 | 494.4 |
| turn60 | 2935 | 683.1 | 826.3 | 539.8 |
| turn80 | 1473 | 770.2 | 928.4 | 612.0 |
| turn100 | 613 | 825.0 | 986.9 | 663.1 |
| turn125 | 192 | 845.0 | 1058.5 | 631.4 |
| turn150 | 44 | 932.8 | 1054.2 | 811.3 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 530.9 | 418.1 | 0.0 | 1514.8 | 10.1 | 28.9 | 88.5 | 5.2 | 4.7 | 0.0 | 0.636 | 2.0 | 2.1 | 20.0 | 0.0 | 1.193 | 0.0 | 0.0 | 0.290 |
| Dynamo | 2400 | 200.0 | 1065.2 | 766.4 | 0.0 | 902.1 | 6.0 | 44.5 | 178.2 | 6.9 | 7.9 | 0.0 | 1.012 | 0.0 | 3.5 | 26.8 | 0.0 | 0.847 | 0.0 | 0.151 | 0.330 |
| MultiTasker | 2400 | 75.0 | 1918.1 | 793.0 | 0.0 | 483.3 | 3.2 | 51.5 | 382.5 | 6.9 | 8.1 | 0.0 | 1.127 | 2.2 | 3.9 | 29.9 | 0.0 | 0.588 | 0.0 | 0.143 | 0.374 |
| Schemer | 1200 | 44.5 | 894.7 | 665.4 | 0.0 | 825.6 | 5.5 | 229.6 | 127.0 | 6.7 | 7.2 | 0.0 | 1.070 | 0.0 | 3.5 | 26.3 | 0.0 | 0.767 | 0.0 | 0.150 | 0.325 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3474 | 0.528 |
| energyTrailerWonFromTurn40 | 3516 | 0.460 |
| energyTrailerWonFromTurn60 | 2899 | 0.325 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3251 | 0.0 | 25.4 | 0.576 |
| Contamination Code | 1956 | 0.0 | -27.3 | 0.368 |
| Mind Scramble | 2934 | 0.0 | 0.0 | 0.439 |
| Position Swap | 4043 | 0.0 | 22.5 | 0.609 |
| Small Snatcher | 3238 | 80.5 | 0.0 | 0.443 |
| Sneaky Thief | 2271 | 161.4 | 0.0 | 0.464 |
| Super Shield | 4713 | 0.0 | 0.0 | 0.436 |
| Total Confusion | 2040 | 0.0 | 0.0 | 0.408 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 42
- longestFinished: 237
- matchesWithThreeOrMoreUnderfundedFinishVisits: 492
