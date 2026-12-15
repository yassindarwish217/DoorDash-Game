# Balance run · CLASSIC-self-MEDIUM

MATRIX design, BOTH roster, 64 blocks (seeds 5000000–5000063), strategy MEDIUM on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/4/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=3, extraSteps=0, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
CLASSIC-self-MEDIUM | 4096 | 99.73 | 100.00 | 68 | 109 | 193 |  54.2  49.7  42.3  53.8 | 50.3 | 49.9 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 1380 | 33.7 |
| 100 | 3756 | 91.7 |
| 150 | 4085 | 99.7 |
| 200 | 4096 | 100.0 |
| 300 | 4096 | 100.0 |
| 500 | 4096 | 100.0 |
| 1000 | 4096 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 71.1 | 68 | 109 | 193 | 68 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1536 | 832 | 0 | 0.542 | 0.542 | 256 |
| Dynamo | 1536 | 763 | 0 | 0.497 | 0.497 | 256 |
| MultiTasker | 1536 | 650 | 0 | 0.423 | 0.423 | 256 |
| Schemer | 1536 | 827 | 0 | 0.538 | 0.538 | 256 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 512 | 256 | 0.500 |
| Cragvolt (Dynamo, SCARER, start 300) | 512 | 265 | 0.518 |
| Flintzip (Dasher, LAUGHER, start 50) | 512 | 273 | 0.533 |
| Flintzip (Dasher, SCARER, start 50) | 512 | 274 | 0.535 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 512 | 216 | 0.422 |
| Mothimble (MultiTasker, SCARER, start 100) | 512 | 238 | 0.465 |
| Popcoil (Dynamo, LAUGHER, start 100) | 512 | 244 | 0.477 |
| Popcoil (Dynamo, SCARER, start 100) | 512 | 254 | 0.496 |
| Rusebud (Schemer, LAUGHER, start 70) | 512 | 251 | 0.490 |
| Rusebud (Schemer, SCARER, start 70) | 512 | 274 | 0.535 |
| Skimfin (Dasher, LAUGHER, start 100) | 512 | 280 | 0.547 |
| Skimfin (Dasher, SCARER, start 100) | 512 | 261 | 0.510 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 512 | 227 | 0.443 |
| Tinkettle (MultiTasker, SCARER, start 50) | 512 | 225 | 0.439 |
| Vesperix (Schemer, LAUGHER, start 20) | 512 | 289 | 0.564 |
| Vesperix (Schemer, SCARER, start 20) | 512 | 269 | 0.525 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 2060 | 0.503 | 0.503 |
| LAUGHER | 2036 | 0.497 | 0.497 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 2042 | 2054 | 0.499 | 0.499 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 2048 | 1048 | 497 | 503 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 66 | 62 | 0 | 62 | 0.516 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 60 | 68 | 0 | 62 | 0.469 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 59 | 69 | 0 | 67 | 0.461 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 77 | 51 | 0 | 69 | 0.602 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 77 | 51 | 0 | 55 | 0.602 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 68 | 60 | 0 | 54 | 0.531 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 59 | 69 | 0 | 63 | 0.461 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 69 | 59 | 0 | 59 | 0.539 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 64 | 64 | 0 | 68 | 0.500 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 56 | 72 | 0 | 66 | 0.438 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 58 | 70 | 0 | 60 | 0.453 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 61 | 67 | 0 | 51 | 0.477 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 78 | 50 | 0 | 66 | 0.609 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 79 | 49 | 0 | 59 | 0.617 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 54 | 74 | 0 | 62 | 0.422 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 69 | 59 | 0 | 63 | 0.539 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 49 | 79 | 0 | 67 | 0.383 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 57 | 71 | 0 | 69 | 0.445 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 61 | 67 | 0 | 57 | 0.477 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 53 | 75 | 0 | 65 | 0.414 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 64 | 64 | 0 | 50 | 0.500 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 67 | 61 | 0 | 57 | 0.523 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 51 | 77 | 0 | 65 | 0.398 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 61 | 67 | 0 | 63 | 0.477 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 60 | 68 | 0 | 68 | 0.469 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 59 | 69 | 0 | 77 | 0.461 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 78 | 50 | 0 | 78 | 0.609 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 77 | 51 | 0 | 67 | 0.602 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 77 | 51 | 0 | 69 | 0.602 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 71 | 57 | 0 | 65 | 0.555 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 59 | 69 | 0 | 71 | 0.461 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 62 | 66 | 0 | 68 | 0.484 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 4096 | 230.2 | 236.1 | 224.3 |
| turn20 | 4096 | 345.5 | 370.8 | 320.3 |
| turn30 | 4096 | 504.1 | 568.0 | 440.2 |
| turn40 | 4074 | 735.9 | 856.3 | 615.5 |
| turn50 | 3646 | 954.2 | 1137.5 | 771.0 |
| turn60 | 2799 | 1080.8 | 1334.0 | 827.6 |
| turn80 | 1157 | 1156.5 | 1540.6 | 772.4 |
| turn100 | 359 | 1127.0 | 1600.2 | 653.7 |
| turn125 | 84 | 1067.9 | 1635.2 | 500.6 |
| turn150 | 13 | 1057.3 | 1671.4 | 443.3 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 2048 | 75.0 | 646.3 | 190.1 | 396.7 | 1509.3 | 10.1 | 32.8 | 139.9 | 6.3 | 2.2 | 1.133 | 0.975 | 5.0 | 2.4 | 16.4 | 7.1 | 1.320 | 0.0 | 0.0 | 0.895 |
| Dynamo | 2048 | 200.0 | 1322.9 | 402.1 | 995.8 | 1191.7 | 7.9 | 58.2 | 243.6 | 8.6 | 4.0 | 2.8 | 1.385 | 0.0 | 4.4 | 24.2 | 9.6 | 1.179 | 0.0 | 0.106 | 1.198 |
| MultiTasker | 2048 | 75.0 | 2149.1 | 410.7 | 674.9 | 533.2 | 3.6 | 54.6 | 209.8 | 7.8 | 4.5 | 1.9 | 0.801 | 4.9 | 4.2 | 24.6 | 7.3 | 0.709 | 0.0 | 0.105 | 0.997 |
| Schemer | 2048 | 45.0 | 1132.7 | 358.8 | 982.0 | 972.2 | 6.5 | 881.3 | 169.9 | 8.5 | 3.8 | 2.8 | 1.310 | 0.0 | 4.3 | 23.6 | 9.5 | 1.064 | 0.0 | 0.104 | 1.112 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 4050 | 0.442 |
| energyTrailerWonFromTurn40 | 4069 | 0.323 |
| energyTrailerWonFromTurn60 | 2798 | 0.206 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 2696 | 0.0 | -25.7 | 0.335 |
| Mind Scramble | 4323 | 0.0 | 0.0 | 0.400 |
| Position Swap | 5028 | 0.0 | 28.2 | 0.569 |
| Sludge Alert | 3821 | 0.0 | 27.6 | 0.556 |
| Small Snatcher | 4250 | 84.4 | 0.0 | 0.416 |
| Sneaky Thief | 2782 | 165.7 | 0.0 | 0.442 |
| Super Shield | 5858 | 0.0 | 0.0 | 0.409 |
| Total Confusion | 2638 | 0.0 | 0.0 | 0.382 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 11
- longestFinished: 193
- matchesWithThreeOrMoreUnderfundedFinishVisits: 1208
