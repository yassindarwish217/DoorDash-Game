# Balance run · STRATEGY-self-MEDIUM

MATRIX design, BOTH roster, 64 blocks (seeds 5000000–5000063), strategy MEDIUM on both seats, cap 1000 individual turns.

Rules: `{name=STRATEGY, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=1/2/3/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=0, cardTrade=80}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
STRATEGY-self-MEDIUM | 4096 | 99.95 | 100.00 | 61 | 91 | 152 |  52.3  52.8  44.0  50.8 | 47.6 | 52.8 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 1933 | 47.2 |
| 100 | 4000 | 97.7 |
| 150 | 4094 | 100.0 |
| 200 | 4096 | 100.0 |
| 300 | 4096 | 100.0 |
| 500 | 4096 | 100.0 |
| 1000 | 4096 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 63.5 | 61 | 91 | 152 | 61 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1536 | 804 | 0 | 0.523 | 0.523 | 256 |
| Dynamo | 1536 | 811 | 0 | 0.528 | 0.528 | 256 |
| MultiTasker | 1536 | 676 | 0 | 0.440 | 0.440 | 256 |
| Schemer | 1536 | 781 | 0 | 0.508 | 0.508 | 256 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 512 | 273 | 0.533 |
| Cragvolt (Dynamo, SCARER, start 300) | 512 | 269 | 0.525 |
| Flintzip (Dasher, LAUGHER, start 50) | 512 | 280 | 0.547 |
| Flintzip (Dasher, SCARER, start 50) | 512 | 224 | 0.438 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 512 | 248 | 0.484 |
| Mothimble (MultiTasker, SCARER, start 100) | 512 | 225 | 0.439 |
| Popcoil (Dynamo, LAUGHER, start 100) | 512 | 278 | 0.543 |
| Popcoil (Dynamo, SCARER, start 100) | 512 | 247 | 0.482 |
| Rusebud (Schemer, LAUGHER, start 70) | 512 | 262 | 0.512 |
| Rusebud (Schemer, SCARER, start 70) | 512 | 247 | 0.482 |
| Skimfin (Dasher, LAUGHER, start 100) | 512 | 296 | 0.578 |
| Skimfin (Dasher, SCARER, start 100) | 512 | 260 | 0.508 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 512 | 238 | 0.465 |
| Tinkettle (MultiTasker, SCARER, start 50) | 512 | 221 | 0.432 |
| Vesperix (Schemer, LAUGHER, start 20) | 512 | 272 | 0.531 |
| Vesperix (Schemer, SCARER, start 20) | 512 | 256 | 0.500 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1949 | 0.476 | 0.476 |
| LAUGHER | 2147 | 0.524 | 0.524 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 2161 | 1935 | 0.528 | 0.528 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 2048 | 995 | 583 | 470 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 66 | 62 | 0 | 64 | 0.516 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 44 | 84 | 0 | 76 | 0.344 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 62 | 66 | 0 | 76 | 0.484 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 51 | 77 | 0 | 69 | 0.398 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 65 | 63 | 0 | 57 | 0.508 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 74 | 54 | 0 | 62 | 0.578 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 67 | 61 | 0 | 75 | 0.523 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 55 | 73 | 0 | 71 | 0.430 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 61 | 67 | 0 | 65 | 0.477 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 71 | 57 | 0 | 65 | 0.555 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 55 | 73 | 0 | 57 | 0.430 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 64 | 64 | 0 | 72 | 0.500 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 68 | 60 | 0 | 64 | 0.531 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 70 | 58 | 0 | 64 | 0.547 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 63 | 65 | 0 | 63 | 0.492 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 64 | 64 | 0 | 58 | 0.500 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 49 | 79 | 0 | 61 | 0.383 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 44 | 84 | 0 | 62 | 0.344 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 56 | 72 | 0 | 78 | 0.438 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 54 | 74 | 0 | 66 | 0.422 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 63 | 65 | 0 | 73 | 0.492 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 63 | 65 | 0 | 63 | 0.492 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 53 | 75 | 0 | 75 | 0.414 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 64 | 64 | 0 | 66 | 0.500 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 56 | 72 | 0 | 68 | 0.438 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 57 | 71 | 0 | 75 | 0.445 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 66 | 62 | 0 | 70 | 0.516 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 65 | 63 | 0 | 67 | 0.508 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 68 | 60 | 0 | 70 | 0.531 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 67 | 61 | 0 | 73 | 0.523 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 57 | 71 | 0 | 65 | 0.445 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 67 | 61 | 0 | 71 | 0.523 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 4096 | 244.7 | 253.8 | 235.7 |
| turn20 | 4096 | 377.8 | 404.0 | 351.6 |
| turn30 | 4096 | 571.6 | 646.3 | 496.9 |
| turn40 | 4033 | 838.7 | 971.3 | 706.1 |
| turn50 | 3381 | 1070.4 | 1257.9 | 882.8 |
| turn60 | 2252 | 1181.8 | 1453.4 | 910.3 |
| turn80 | 552 | 1180.4 | 1621.9 | 738.9 |
| turn100 | 100 | 1118.6 | 1669.5 | 567.6 |
| turn125 | 16 | 1068.4 | 1651.7 | 485.1 |
| turn150 | 2 | 1341.5 | 1668.0 | 1015.0 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 2048 | 75.0 | 666.4 | 228.9 | 313.6 | 1417.9 | 9.5 | 26.4 | 120.5 | 5.8 | 2.5 | 0.896 | 0.785 | 5.2 | 2.0 | 13.6 | 5.5 | 1.223 | 0.0 | 0.056 | 0.811 |
| Dynamo | 2048 | 200.0 | 1425.5 | 392.0 | 870.2 | 1006.3 | 6.7 | 40.4 | 222.3 | 8.7 | 3.9 | 2.5 | 1.231 | 0.0 | 3.1 | 21.5 | 8.6 | 1.066 | 0.0 | 0.121 | 1.074 |
| MultiTasker | 2048 | 75.0 | 2212.0 | 424.2 | 610.1 | 421.2 | 2.8 | 39.2 | 165.8 | 7.7 | 4.6 | 1.7 | 0.704 | 4.5 | 2.9 | 22.0 | 5.8 | 0.628 | 0.0 | 0.097 | 0.871 |
| Schemer | 2048 | 45.0 | 1242.0 | 344.6 | 789.4 | 798.9 | 5.3 | 741.0 | 151.5 | 8.6 | 3.6 | 2.3 | 1.176 | 0.0 | 3.1 | 21.1 | 8.6 | 0.958 | 0.0 | 0.103 | 0.933 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 4071 | 0.443 |
| energyTrailerWonFromTurn40 | 4026 | 0.303 |
| energyTrailerWonFromTurn60 | 2248 | 0.177 |

## Cards (swing on resolution, including trades)

|  | resolutionsIncludingTrades | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 2031 | 76.2 | -1.419 | 0.412 |
| Mind Scramble | 3347 | 77.8 | 0.0 | 0.462 |
| Position Swap | 3523 | 13.9 | 34.0 | 0.636 |
| Sludge Alert | 2821 | 0.0 | 28.4 | 0.582 |
| Small Snatcher | 2941 | 97.1 | 0.0 | 0.440 |
| Sneaky Thief | 2032 | 182.2 | 0.0 | 0.448 |
| Super Shield | 4084 | 3.9 | 0.0 | 0.438 |
| Total Confusion | 1969 | 77.1 | 0.0 | 0.425 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 2
- longestFinished: 152
- matchesWithThreeOrMoreUnderfundedFinishVisits: 861
