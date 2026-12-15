# Balance run · STRATEGY-self-HARD

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), strategy HARD on both seats, cap 1000 individual turns.

Rules: `{name=STRATEGY, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=1/2/3/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=0, cardTrade=80}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
STRATEGY-self-HARD | 1024 | 100.00 | 100.00 | 61 | 87 | 133 |  43.5  52.6  49.0  54.9 | 46.6 | 51.9 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 506 | 49.4 |
| 100 | 1012 | 98.8 |
| 150 | 1024 | 100.0 |
| 200 | 1024 | 100.0 |
| 300 | 1024 | 100.0 |
| 500 | 1024 | 100.0 |
| 1000 | 1024 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 62.1 | 61 | 87 | 133 | 61 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 384 | 167 | 0 | 0.435 | 0.435 | 64 |
| Dynamo | 384 | 202 | 0 | 0.526 | 0.526 | 64 |
| MultiTasker | 384 | 188 | 0 | 0.490 | 0.490 | 64 |
| Schemer | 384 | 211 | 0 | 0.549 | 0.549 | 64 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 128 | 76 | 0.594 |
| Cragvolt (Dynamo, SCARER, start 300) | 128 | 68 | 0.531 |
| Flintzip (Dasher, LAUGHER, start 50) | 128 | 61 | 0.477 |
| Flintzip (Dasher, SCARER, start 50) | 128 | 46 | 0.359 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 128 | 61 | 0.477 |
| Mothimble (MultiTasker, SCARER, start 100) | 128 | 57 | 0.445 |
| Popcoil (Dynamo, LAUGHER, start 100) | 128 | 67 | 0.523 |
| Popcoil (Dynamo, SCARER, start 100) | 128 | 55 | 0.430 |
| Rusebud (Schemer, LAUGHER, start 70) | 128 | 77 | 0.602 |
| Rusebud (Schemer, SCARER, start 70) | 128 | 62 | 0.484 |
| Skimfin (Dasher, LAUGHER, start 100) | 128 | 66 | 0.516 |
| Skimfin (Dasher, SCARER, start 100) | 128 | 58 | 0.453 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 128 | 67 | 0.523 |
| Tinkettle (MultiTasker, SCARER, start 50) | 128 | 67 | 0.523 |
| Vesperix (Schemer, LAUGHER, start 20) | 128 | 72 | 0.563 |
| Vesperix (Schemer, SCARER, start 20) | 128 | 64 | 0.500 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 477 | 0.466 | 0.466 |
| LAUGHER | 547 | 0.534 | 0.534 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 531 | 493 | 0.519 | 0.519 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 512 | 271 | 130 | 111 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 15 | 17 | 0 | 13 | 0.469 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 13 | 19 | 0 | 17 | 0.406 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 8 | 24 | 0 | 18 | 0.250 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 12 | 20 | 0 | 18 | 0.375 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 20 | 12 | 0 | 14 | 0.625 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 14 | 0.438 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 15 | 17 | 0 | 17 | 0.469 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 7 | 25 | 0 | 19 | 0.219 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 18 | 14 | 0 | 18 | 0.563 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 19 | 13 | 0 | 15 | 0.594 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 12 | 20 | 0 | 14 | 0.375 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 18 | 14 | 0 | 18 | 0.563 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 15 | 17 | 0 | 17 | 0.469 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 18 | 14 | 0 | 18 | 0.563 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 10 | 22 | 0 | 18 | 0.313 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 13 | 19 | 0 | 13 | 0.406 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 14 | 18 | 0 | 16 | 0.438 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 16 | 0.438 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 18 | 14 | 0 | 20 | 0.563 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 16 | 0.438 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 19 | 13 | 0 | 19 | 0.594 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 15 | 17 | 0 | 19 | 0.469 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 16 | 16 | 0 | 16 | 0.500 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 16 | 0.438 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 20 | 12 | 0 | 16 | 0.625 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 16 | 16 | 0 | 16 | 0.500 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 14 | 18 | 0 | 18 | 0.438 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 17 | 15 | 0 | 17 | 0.531 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 13 | 19 | 0 | 17 | 0.406 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 12 | 0.438 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 15 | 17 | 0 | 17 | 0.469 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 17 | 15 | 0 | 19 | 0.531 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 1024 | 252.6 | 262.1 | 243.2 |
| turn20 | 1024 | 392.0 | 419.8 | 364.2 |
| turn30 | 1024 | 584.4 | 661.6 | 507.2 |
| turn40 | 999 | 830.9 | 962.9 | 698.9 |
| turn50 | 835 | 1056.5 | 1236.5 | 876.5 |
| turn60 | 543 | 1188.4 | 1426.9 | 949.9 |
| turn80 | 121 | 1217.9 | 1665.4 | 770.3 |
| turn100 | 14 | 1094.5 | 1568.9 | 620.1 |
| turn125 | 1 | 1185.5 | 1610.0 | 761.0 |
| turn150 | 0 | – | – | – |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 512 | 75.0 | 671.9 | 225.2 | 327.4 | 1354.4 | 9.0 | 29.1 | 139.2 | 5.7 | 2.5 | 0.936 | 0.906 | 5.8 | 2.6 | 14.5 | 6.1 | 1.303 | 0.0 | 0.023 | 0.660 |
| Dynamo | 512 | 200.0 | 1400.8 | 379.8 | 558.5 | 727.1 | 4.8 | 40.5 | 195.9 | 8.4 | 3.8 | 1.6 | 1.234 | 0.0 | 3.8 | 22.2 | 9.1 | 0.906 | 0.0 | 0.090 | 0.725 |
| MultiTasker | 512 | 75.0 | 2181.5 | 412.0 | 627.5 | 385.8 | 2.6 | 38.7 | 155.5 | 7.5 | 4.4 | 1.8 | 0.748 | 4.8 | 3.6 | 22.2 | 6.5 | 0.604 | 0.0 | 0.076 | 0.621 |
| Schemer | 512 | 45.0 | 1221.5 | 334.1 | 802.5 | 759.1 | 5.1 | 754.8 | 161.7 | 8.5 | 3.5 | 2.3 | 1.207 | 0.0 | 3.7 | 21.7 | 8.8 | 0.898 | 0.0 | 0.076 | 0.787 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 1014 | 0.459 |
| energyTrailerWonFromTurn40 | 998 | 0.317 |
| energyTrailerWonFromTurn60 | 542 | 0.197 |

## Cards (swing on resolution, including trades)

|  | resolutionsIncludingTrades | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 623 | 59.7 | -7.5 | 0.403 |
| Mind Scramble | 1059 | 74.4 | 0.0 | 0.442 |
| Position Swap | 1270 | 12.6 | 36.6 | 0.638 |
| Sludge Alert | 827 | 5.4 | 27.3 | 0.567 |
| Small Snatcher | 512 | 96.2 | 0.0 | 0.355 |
| Sneaky Thief | 626 | 180.6 | 0.0 | 0.454 |
| Super Shield | 1345 | 9.5 | 0.0 | 0.405 |
| Total Confusion | 601 | 69.0 | 0.0 | 0.399 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 0
- longestFinished: 133
- matchesWithThreeOrMoreUnderfundedFinishVisits: 251
