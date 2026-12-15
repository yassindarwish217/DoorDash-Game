# Balance run · strategy-ORIGINAL_CPU

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy ORIGINAL_CPU on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
strategy-ORIGINAL_CPU | 3600 | 98.83 | 100.00 | 75 | 126 | 237 |  75.5  45.3  40.9  43.0 | 49.4 | 49.8 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 745 | 20.7 |
| 100 | 3025 | 84.0 |
| 150 | 3558 | 98.8 |
| 200 | 3595 | 99.9 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 79.3 | 75 | 126 | 237 | 75 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 906 | 0 | 0.755 | 0.755 | 0 |
| Dynamo | 1600 | 724 | 0 | 0.453 | 0.453 | 400 |
| MultiTasker | 1600 | 654 | 0 | 0.409 | 0.409 | 400 |
| Schemer | 1200 | 516 | 0 | 0.430 | 0.430 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 292 | 0.487 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 296 | 0.493 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 239 | 0.766 |
| Fungus (Dasher, SCARER, start 50) | 312 | 240 | 0.769 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 132 | 0.449 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 133 | 0.452 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 269 | 0.448 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 259 | 0.432 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 214 | 0.743 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 213 | 0.740 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 128 | 0.418 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 123 | 0.402 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 236 | 0.393 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 230 | 0.383 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 310 | 0.517 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 286 | 0.477 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1780 | 0.494 | 0.494 |
| LAUGHER | 1820 | 0.506 | 0.506 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1794 | 1806 | 0.498 | 0.498 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 944 | 425 | 431 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 140 | 60 | 0 | 96 | 0.700 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 157 | 43 | 0 | 93 | 0.785 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 156 | 44 | 0 | 98 | 0.780 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 56 | 144 | 0 | 96 | 0.280 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 93 | 107 | 0 | 91 | 0.465 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 96 | 104 | 0 | 98 | 0.480 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 104 | 96 | 0 | 110 | 0.520 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 107 | 93 | 0 | 105 | 0.535 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 89 | 111 | 0 | 103 | 0.445 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 49 | 151 | 0 | 95 | 0.245 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 98 | 102 | 0 | 106 | 0.490 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 90 | 110 | 0 | 106 | 0.450 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 103 | 97 | 0 | 109 | 0.515 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 91 | 109 | 0 | 101 | 0.455 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 95 | 105 | 0 | 97 | 0.475 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 42 | 158 | 0 | 100 | 0.210 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 104 | 96 | 0 | 100 | 0.520 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 110 | 90 | 0 | 90 | 0.550 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 226.7 | 214.5 | 239.0 |
| turn20 | 3600 | 319.9 | 307.5 | 332.2 |
| turn30 | 3600 | 388.3 | 382.7 | 393.8 |
| turn40 | 3586 | 473.1 | 502.9 | 443.3 |
| turn50 | 3423 | 583.1 | 673.7 | 492.5 |
| turn60 | 2930 | 678.1 | 821.8 | 534.4 |
| turn80 | 1470 | 764.4 | 920.3 | 608.6 |
| turn100 | 607 | 819.1 | 977.2 | 661.0 |
| turn125 | 188 | 834.7 | 1032.1 | 637.3 |
| turn150 | 44 | 937.7 | 1047.6 | 827.8 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 530.4 | 418.0 | 0.0 | 1515.1 | 10.1 | 28.7 | 88.4 | 5.2 | 4.7 | 0.0 | 0.636 | 2.0 | 2.1 | 20.0 | 0.0 | 1.193 | 0.0 | 0.0 | 0.290 |
| Dynamo | 2400 | 200.0 | 1065.2 | 765.9 | 0.0 | 903.6 | 6.0 | 44.5 | 178.6 | 6.9 | 7.9 | 0.0 | 1.012 | 0.0 | 3.5 | 26.7 | 0.0 | 0.848 | 0.0 | 0.151 | 0.330 |
| MultiTasker | 2400 | 75.0 | 1914.2 | 790.9 | 28.7 | 481.8 | 3.2 | 51.4 | 370.8 | 6.9 | 8.1 | 0.082 | 1.127 | 2.3 | 3.9 | 29.7 | 0.0 | 0.590 | 0.0 | 0.141 | 0.374 |
| Schemer | 1200 | 44.5 | 894.5 | 665.0 | 0.292 | 823.6 | 5.5 | 229.9 | 126.9 | 6.7 | 7.2 | 0.001 | 1.071 | 0.0 | 3.5 | 26.2 | 0.0 | 0.763 | 0.0 | 0.150 | 0.325 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3474 | 0.527 |
| energyTrailerWonFromTurn40 | 3516 | 0.461 |
| energyTrailerWonFromTurn60 | 2894 | 0.324 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3239 | 0.0 | 25.4 | 0.579 |
| Contamination Code | 1952 | 0.0 | -27.3 | 0.366 |
| Mind Scramble | 2927 | 0.0 | 0.0 | 0.438 |
| Position Swap | 4032 | 0.0 | 22.6 | 0.607 |
| Small Snatcher | 3234 | 80.4 | 0.0 | 0.446 |
| Sneaky Thief | 2266 | 161.3 | 0.0 | 0.462 |
| Super Shield | 4699 | 0.0 | 0.0 | 0.438 |
| Total Confusion | 2032 | 0.0 | 0.0 | 0.411 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 42
- longestFinished: 237
- matchesWithThreeOrMoreUnderfundedFinishVisits: 492
