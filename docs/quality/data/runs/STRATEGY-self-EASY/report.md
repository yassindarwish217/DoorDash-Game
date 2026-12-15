# Balance run · STRATEGY-self-EASY

MATRIX design, BOTH roster, 64 blocks (seeds 5000000–5000063), strategy EASY on both seats, cap 1000 individual turns.

Rules: `{name=STRATEGY, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=1/2/3/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=0, cardTrade=80}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
STRATEGY-self-EASY | 4096 | 99.07 | 100.00 | 75 | 121 | 258 |  61.5  44.1  43.4  51.0 | 46.9 | 50.5 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 902 | 22.0 |
| 100 | 3459 | 84.4 |
| 150 | 4058 | 99.1 |
| 200 | 4092 | 99.9 |
| 300 | 4096 | 100.0 |
| 500 | 4096 | 100.0 |
| 1000 | 4096 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 78.3 | 75 | 121 | 258 | 75 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1536 | 945 | 0 | 0.615 | 0.615 | 256 |
| Dynamo | 1536 | 678 | 0 | 0.441 | 0.441 | 256 |
| MultiTasker | 1536 | 666 | 0 | 0.434 | 0.434 | 256 |
| Schemer | 1536 | 783 | 0 | 0.510 | 0.510 | 256 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 512 | 275 | 0.537 |
| Cragvolt (Dynamo, SCARER, start 300) | 512 | 224 | 0.438 |
| Flintzip (Dasher, LAUGHER, start 50) | 512 | 313 | 0.611 |
| Flintzip (Dasher, SCARER, start 50) | 512 | 279 | 0.545 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 512 | 254 | 0.496 |
| Mothimble (MultiTasker, SCARER, start 100) | 512 | 236 | 0.461 |
| Popcoil (Dynamo, LAUGHER, start 100) | 512 | 230 | 0.449 |
| Popcoil (Dynamo, SCARER, start 100) | 512 | 205 | 0.400 |
| Rusebud (Schemer, LAUGHER, start 70) | 512 | 271 | 0.529 |
| Rusebud (Schemer, SCARER, start 70) | 512 | 224 | 0.438 |
| Skimfin (Dasher, LAUGHER, start 100) | 512 | 325 | 0.635 |
| Skimfin (Dasher, SCARER, start 100) | 512 | 284 | 0.555 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 512 | 224 | 0.438 |
| Tinkettle (MultiTasker, SCARER, start 50) | 512 | 208 | 0.406 |
| Vesperix (Schemer, LAUGHER, start 20) | 512 | 285 | 0.557 |
| Vesperix (Schemer, SCARER, start 20) | 512 | 259 | 0.506 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1919 | 0.469 | 0.469 |
| LAUGHER | 2177 | 0.531 | 0.531 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 2067 | 2029 | 0.505 | 0.505 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 2048 | 1067 | 500 | 481 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 67 | 61 | 0 | 59 | 0.523 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 55 | 73 | 0 | 57 | 0.430 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 74 | 54 | 0 | 70 | 0.578 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 72 | 56 | 0 | 64 | 0.563 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 82 | 46 | 0 | 60 | 0.641 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 82 | 46 | 0 | 54 | 0.641 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 61 | 67 | 0 | 67 | 0.477 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 70 | 58 | 0 | 60 | 0.547 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 49 | 79 | 0 | 75 | 0.383 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 40 | 88 | 0 | 70 | 0.313 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 47 | 81 | 0 | 69 | 0.367 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 63 | 65 | 0 | 71 | 0.492 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 62 | 66 | 0 | 70 | 0.484 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 67 | 61 | 0 | 67 | 0.523 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 47 | 81 | 0 | 61 | 0.367 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 54 | 74 | 0 | 64 | 0.422 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 34 | 94 | 0 | 60 | 0.266 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 43 | 85 | 0 | 53 | 0.336 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 55 | 73 | 0 | 61 | 0.430 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 65 | 63 | 0 | 65 | 0.508 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 52 | 76 | 0 | 64 | 0.406 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 68 | 60 | 0 | 64 | 0.531 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 67 | 61 | 0 | 67 | 0.523 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 60 | 68 | 0 | 64 | 0.469 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 49 | 79 | 0 | 73 | 0.383 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 49 | 79 | 0 | 69 | 0.383 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 61 | 67 | 0 | 75 | 0.477 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 82 | 46 | 0 | 62 | 0.641 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 62 | 66 | 0 | 70 | 0.484 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 71 | 57 | 0 | 61 | 0.555 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 52 | 76 | 0 | 64 | 0.406 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 57 | 71 | 0 | 57 | 0.445 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 4096 | 320.9 | 312.8 | 329.0 |
| turn20 | 4096 | 481.6 | 473.5 | 489.6 |
| turn30 | 4096 | 578.9 | 584.9 | 572.9 |
| turn40 | 4079 | 679.7 | 716.5 | 643.0 |
| turn50 | 3846 | 781.5 | 864.6 | 698.5 |
| turn60 | 3249 | 851.0 | 967.9 | 734.1 |
| turn80 | 1648 | 878.4 | 1026.3 | 730.5 |
| turn100 | 667 | 891.9 | 1090.6 | 693.1 |
| turn125 | 163 | 815.5 | 1011.1 | 619.9 |
| turn150 | 41 | 822.7 | 975.2 | 670.3 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 2048 | 75.0 | 893.8 | 379.1 | 234.5 | 1213.3 | 8.1 | 34.0 | 128.1 | 8.1 | 4.0 | 0.670 | 0.714 | 4.1 | 2.5 | 19.9 | 8.8 | 1.083 | 0.0 | 0.109 | 0.656 |
| Dynamo | 2048 | 200.0 | 1763.3 | 529.1 | 688.5 | 697.1 | 4.6 | 50.3 | 198.2 | 10.9 | 5.4 | 2.0 | 0.975 | 0.0 | 3.7 | 28.6 | 11.5 | 0.767 | 0.0 | 0.167 | 0.755 |
| MultiTasker | 2048 | 75.0 | 3134.8 | 515.8 | 1126.4 | 264.4 | 1.8 | 52.5 | 375.0 | 11.0 | 5.2 | 3.2 | 0.996 | 7.6 | 3.8 | 29.8 | 11.4 | 0.430 | 0.0 | 0.154 | 0.759 |
| Schemer | 2048 | 45.0 | 1513.6 | 522.9 | 709.9 | 627.7 | 4.2 | 638.0 | 182.8 | 10.7 | 5.4 | 2.0 | 0.937 | 0.0 | 3.7 | 28.5 | 11.3 | 0.757 | 0.0 | 0.144 | 0.721 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 4078 | 0.507 |
| energyTrailerWonFromTurn40 | 4071 | 0.439 |
| energyTrailerWonFromTurn60 | 3239 | 0.347 |

## Cards (swing on resolution, including trades)

|  | resolutionsIncludingTrades | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 2536 | 79.2 | -0.296 | 0.478 |
| Mind Scramble | 3807 | 79.5 | 0.0 | 0.479 |
| Position Swap | 4414 | 0.0 | 23.4 | 0.639 |
| Sludge Alert | 3346 | 0.0 | 27.5 | 0.581 |
| Small Snatcher | 3556 | 89.3 | 0.0 | 0.477 |
| Sneaky Thief | 2472 | 181.2 | 0.0 | 0.467 |
| Super Shield | 5198 | 0.0 | 0.0 | 0.472 |
| Total Confusion | 2355 | 79.5 | 0.0 | 0.477 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 38
- longestFinished: 258
- matchesWithThreeOrMoreUnderfundedFinishVisits: 457
