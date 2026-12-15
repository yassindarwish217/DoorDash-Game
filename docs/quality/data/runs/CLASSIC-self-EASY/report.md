# Balance run · CLASSIC-self-EASY

MATRIX design, BOTH roster, 64 blocks (seeds 5000000–5000063), strategy EASY on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/4/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=3, extraSteps=0, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
CLASSIC-self-EASY | 4096 | 97.29 | 100.00 | 78 | 135 | 263 |  66.1  42.6  40.6  50.7 | 47.4 | 49.9 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 769 | 18.8 |
| 100 | 3210 | 78.4 |
| 150 | 3985 | 97.3 |
| 200 | 4086 | 99.8 |
| 300 | 4096 | 100.0 |
| 500 | 4096 | 100.0 |
| 1000 | 4096 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 83.5 | 78 | 135 | 263 | 78 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1536 | 1016 | 0 | 0.661 | 0.661 | 256 |
| Dynamo | 1536 | 654 | 0 | 0.426 | 0.426 | 256 |
| MultiTasker | 1536 | 624 | 0 | 0.406 | 0.406 | 256 |
| Schemer | 1536 | 778 | 0 | 0.507 | 0.507 | 256 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 512 | 252 | 0.492 |
| Cragvolt (Dynamo, SCARER, start 300) | 512 | 196 | 0.383 |
| Flintzip (Dasher, LAUGHER, start 50) | 512 | 328 | 0.641 |
| Flintzip (Dasher, SCARER, start 50) | 512 | 307 | 0.600 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 512 | 216 | 0.422 |
| Mothimble (MultiTasker, SCARER, start 100) | 512 | 199 | 0.389 |
| Popcoil (Dynamo, LAUGHER, start 100) | 512 | 259 | 0.506 |
| Popcoil (Dynamo, SCARER, start 100) | 512 | 203 | 0.396 |
| Rusebud (Schemer, LAUGHER, start 70) | 512 | 269 | 0.525 |
| Rusebud (Schemer, SCARER, start 70) | 512 | 255 | 0.498 |
| Skimfin (Dasher, LAUGHER, start 100) | 512 | 325 | 0.635 |
| Skimfin (Dasher, SCARER, start 100) | 512 | 312 | 0.609 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 512 | 245 | 0.479 |
| Tinkettle (MultiTasker, SCARER, start 50) | 512 | 220 | 0.430 |
| Vesperix (Schemer, LAUGHER, start 20) | 512 | 262 | 0.512 |
| Vesperix (Schemer, SCARER, start 20) | 512 | 248 | 0.484 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1940 | 0.474 | 0.474 |
| LAUGHER | 2156 | 0.526 | 0.526 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 2042 | 2054 | 0.499 | 0.499 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 2048 | 1088 | 477 | 483 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 60 | 68 | 0 | 66 | 0.469 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 63 | 65 | 0 | 73 | 0.492 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 77 | 51 | 0 | 67 | 0.602 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 80 | 48 | 0 | 64 | 0.625 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 94 | 34 | 0 | 60 | 0.734 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 86 | 42 | 0 | 64 | 0.672 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 81 | 47 | 0 | 59 | 0.633 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 78 | 50 | 0 | 76 | 0.609 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 35 | 93 | 0 | 69 | 0.273 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 39 | 89 | 0 | 59 | 0.305 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 58 | 70 | 0 | 58 | 0.453 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 46 | 82 | 0 | 48 | 0.359 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 63 | 65 | 0 | 63 | 0.492 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 58 | 70 | 0 | 66 | 0.453 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 47 | 81 | 0 | 67 | 0.367 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 53 | 75 | 0 | 59 | 0.414 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 40 | 88 | 0 | 68 | 0.313 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 37 | 91 | 0 | 63 | 0.289 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 60 | 68 | 0 | 72 | 0.469 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 60 | 68 | 0 | 62 | 0.469 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 67 | 61 | 0 | 65 | 0.523 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 56 | 72 | 0 | 64 | 0.438 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 53 | 75 | 0 | 71 | 0.414 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 46 | 82 | 0 | 68 | 0.359 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 49 | 79 | 0 | 55 | 0.383 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 48 | 80 | 0 | 64 | 0.375 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 65 | 63 | 0 | 61 | 0.508 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 67 | 61 | 0 | 61 | 0.523 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 72 | 56 | 0 | 66 | 0.563 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 67 | 61 | 0 | 71 | 0.523 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 69 | 59 | 0 | 57 | 0.539 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 66 | 62 | 0 | 56 | 0.516 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 4096 | 311.8 | 300.4 | 323.2 |
| turn20 | 4096 | 474.7 | 463.6 | 485.8 |
| turn30 | 4096 | 557.5 | 558.7 | 556.4 |
| turn40 | 4081 | 637.7 | 670.5 | 604.8 |
| turn50 | 3904 | 738.0 | 812.8 | 663.2 |
| turn60 | 3391 | 797.1 | 906.1 | 688.1 |
| turn80 | 1964 | 830.4 | 990.8 | 670.0 |
| turn100 | 930 | 823.9 | 1000.0 | 647.9 |
| turn125 | 322 | 734.5 | 915.8 | 553.3 |
| turn150 | 115 | 672.4 | 851.7 | 493.1 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 2048 | 75.0 | 916.1 | 325.8 | 291.4 | 1225.8 | 8.2 | 34.4 | 124.9 | 8.9 | 3.4 | 0.833 | 0.720 | 3.8 | 2.5 | 23.1 | 10.1 | 1.069 | 0.0 | 0.0 | 0.669 |
| Dynamo | 2048 | 200.0 | 1750.0 | 544.1 | 753.3 | 742.7 | 5.0 | 56.3 | 202.1 | 11.4 | 5.6 | 2.2 | 1.048 | 0.0 | 4.1 | 30.8 | 12.2 | 0.765 | 0.0 | 0.177 | 0.821 |
| MultiTasker | 2048 | 75.0 | 3139.2 | 538.9 | 1269.6 | 312.5 | 2.1 | 55.6 | 360.6 | 11.3 | 5.5 | 3.6 | 1.116 | 8.6 | 4.1 | 32.5 | 11.9 | 0.451 | 0.0 | 0.165 | 0.892 |
| Schemer | 2048 | 45.0 | 1485.5 | 540.5 | 809.5 | 683.8 | 4.6 | 703.6 | 183.5 | 11.2 | 5.6 | 2.3 | 0.983 | 0.0 | 3.9 | 30.7 | 12.0 | 0.775 | 0.0 | 0.155 | 0.767 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 4078 | 0.517 |
| energyTrailerWonFromTurn40 | 4066 | 0.449 |
| energyTrailerWonFromTurn60 | 3383 | 0.354 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 2642 | 0.0 | -26.1 | 0.372 |
| Mind Scramble | 4124 | 0.0 | 0.0 | 0.465 |
| Position Swap | 4700 | 0.0 | 21.7 | 0.607 |
| Sludge Alert | 3696 | 0.0 | 26.6 | 0.576 |
| Small Snatcher | 3958 | 89.4 | 0.0 | 0.472 |
| Sneaky Thief | 2658 | 174.1 | 0.0 | 0.477 |
| Super Shield | 5577 | 0.0 | 0.0 | 0.455 |
| Total Confusion | 2560 | 0.0 | 0.0 | 0.434 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 111
- longestFinished: 263
- matchesWithThreeOrMoreUnderfundedFinishVisits: 422
