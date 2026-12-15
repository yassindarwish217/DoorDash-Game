# Balance run · CLASSIC-self-HARD

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), strategy HARD on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/4/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=3, extraSteps=0, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
CLASSIC-self-HARD | 1024 | 99.90 | 100.00 | 64 | 101 | 151 |  49.0  47.1  46.9  57.0 | 50.3 | 49.5 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 397 | 38.8 |
| 100 | 970 | 94.7 |
| 150 | 1023 | 99.9 |
| 200 | 1024 | 100.0 |
| 300 | 1024 | 100.0 |
| 500 | 1024 | 100.0 |
| 1000 | 1024 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 67.5 | 64 | 101 | 151 | 64 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 384 | 188 | 0 | 0.490 | 0.490 | 64 |
| Dynamo | 384 | 181 | 0 | 0.471 | 0.471 | 64 |
| MultiTasker | 384 | 180 | 0 | 0.469 | 0.469 | 64 |
| Schemer | 384 | 219 | 0 | 0.570 | 0.570 | 64 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 128 | 56 | 0.438 |
| Cragvolt (Dynamo, SCARER, start 300) | 128 | 65 | 0.508 |
| Flintzip (Dasher, LAUGHER, start 50) | 128 | 67 | 0.523 |
| Flintzip (Dasher, SCARER, start 50) | 128 | 55 | 0.430 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 128 | 60 | 0.469 |
| Mothimble (MultiTasker, SCARER, start 100) | 128 | 59 | 0.461 |
| Popcoil (Dynamo, LAUGHER, start 100) | 128 | 57 | 0.445 |
| Popcoil (Dynamo, SCARER, start 100) | 128 | 67 | 0.523 |
| Rusebud (Schemer, LAUGHER, start 70) | 128 | 62 | 0.484 |
| Rusebud (Schemer, SCARER, start 70) | 128 | 72 | 0.563 |
| Skimfin (Dasher, LAUGHER, start 100) | 128 | 74 | 0.578 |
| Skimfin (Dasher, SCARER, start 100) | 128 | 56 | 0.438 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 128 | 62 | 0.484 |
| Tinkettle (MultiTasker, SCARER, start 50) | 128 | 63 | 0.492 |
| Vesperix (Schemer, LAUGHER, start 20) | 128 | 71 | 0.555 |
| Vesperix (Schemer, SCARER, start 20) | 128 | 78 | 0.609 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 515 | 0.503 | 0.503 |
| LAUGHER | 509 | 0.497 | 0.497 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 507 | 517 | 0.495 | 0.495 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 512 | 259 | 124 | 129 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 14 | 18 | 0 | 18 | 0.438 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 20 | 0.438 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 16 | 16 | 0 | 14 | 0.500 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 16 | 0.438 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 15 | 17 | 0 | 17 | 0.469 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 18 | 0.438 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 11 | 21 | 0 | 17 | 0.344 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 13 | 19 | 0 | 17 | 0.406 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 17 | 15 | 0 | 17 | 0.531 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 13 | 19 | 0 | 17 | 0.406 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 18 | 14 | 0 | 16 | 0.563 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 18 | 14 | 0 | 12 | 0.563 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 17 | 15 | 0 | 17 | 0.531 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 12 | 0.438 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 15 | 17 | 0 | 17 | 0.469 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 20 | 12 | 0 | 16 | 0.625 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 13 | 19 | 0 | 13 | 0.406 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 10 | 22 | 0 | 20 | 0.313 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 21 | 11 | 0 | 13 | 0.656 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 16 | 16 | 0 | 16 | 0.500 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 17 | 15 | 0 | 15 | 0.531 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 18 | 14 | 0 | 10 | 0.563 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 12 | 20 | 0 | 18 | 0.375 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 15 | 17 | 0 | 13 | 0.469 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 17 | 15 | 0 | 19 | 0.531 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 17 | 15 | 0 | 17 | 0.531 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 17 | 15 | 0 | 17 | 0.531 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 23 | 9 | 0 | 17 | 0.719 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 19 | 13 | 0 | 15 | 0.594 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 20 | 12 | 0 | 16 | 0.625 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 19 | 13 | 0 | 13 | 0.594 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 18 | 14 | 0 | 14 | 0.563 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 1024 | 240.2 | 247.2 | 233.3 |
| turn20 | 1024 | 357.1 | 382.2 | 332.1 |
| turn30 | 1024 | 527.0 | 586.7 | 467.3 |
| turn40 | 1019 | 750.9 | 868.8 | 632.9 |
| turn50 | 896 | 956.0 | 1129.4 | 782.7 |
| turn60 | 652 | 1097.7 | 1315.6 | 879.8 |
| turn80 | 211 | 1193.9 | 1492.7 | 895.0 |
| turn100 | 58 | 1171.3 | 1540.6 | 802.0 |
| turn125 | 4 | 1317.6 | 1604.0 | 1031.3 |
| turn150 | 1 | 919.0 | 1656.0 | 182.0 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 512 | 75.0 | 651.3 | 207.6 | 391.0 | 1444.3 | 9.6 | 27.2 | 147.7 | 6.4 | 2.3 | 1.117 | 0.920 | 4.9 | 2.7 | 17.4 | 7.6 | 1.328 | 0.0 | 0.0 | 0.813 |
| Dynamo | 512 | 200.0 | 1319.2 | 402.0 | 594.7 | 760.0 | 5.1 | 51.7 | 190.3 | 8.6 | 4.0 | 1.7 | 1.420 | 0.0 | 4.4 | 24.2 | 9.9 | 0.932 | 0.0 | 0.063 | 0.764 |
| MultiTasker | 512 | 75.0 | 2127.0 | 420.0 | 650.1 | 444.7 | 3.0 | 41.8 | 158.2 | 7.7 | 4.6 | 1.9 | 0.826 | 5.1 | 4.0 | 24.2 | 7.4 | 0.633 | 0.0 | 0.098 | 0.727 |
| Schemer | 512 | 45.0 | 1166.9 | 357.6 | 687.7 | 739.7 | 4.9 | 736.1 | 161.4 | 8.8 | 3.7 | 2.0 | 1.396 | 0.0 | 4.5 | 24.1 | 10.1 | 0.896 | 0.0 | 0.064 | 0.805 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 1011 | 0.452 |
| energyTrailerWonFromTurn40 | 1018 | 0.328 |
| energyTrailerWonFromTurn60 | 650 | 0.217 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 705 | 0.0 | -25.2 | 0.296 |
| Mind Scramble | 1197 | 0.0 | 0.0 | 0.422 |
| Position Swap | 1432 | 0.0 | 26.7 | 0.558 |
| Sludge Alert | 938 | 0.0 | 28.3 | 0.550 |
| Small Snatcher | 660 | 86.2 | 0.0 | 0.380 |
| Sneaky Thief | 745 | 160.8 | 0.0 | 0.462 |
| Super Shield | 1568 | 0.0 | 0.0 | 0.388 |
| Total Confusion | 706 | 0.0 | 0.0 | 0.344 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 1
- longestFinished: 151
- matchesWithThreeOrMoreUnderfundedFinishVisits: 246
