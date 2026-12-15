# Balance run · QUICK-self-EASY

MATRIX design, BOTH roster, 64 blocks (seeds 5000000–5000063), strategy EASY on both seats, cap 1000 individual turns.

Rules: `{name=QUICK, winningEnergy=1100, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=12, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=2, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
QUICK-self-EASY | 4096 | 100.00 | 100.00 | 39 | 56 | 90 |  63.3  46.5  42.2  48.0 | 45.3 | 53.6 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 3975 | 97.0 |
| 100 | 4096 | 100.0 |
| 150 | 4096 | 100.0 |
| 200 | 4096 | 100.0 |
| 300 | 4096 | 100.0 |
| 500 | 4096 | 100.0 |
| 1000 | 4096 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 40.6 | 39 | 56 | 90 | 39 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1536 | 972 | 0 | 0.633 | 0.633 | 256 |
| Dynamo | 1536 | 715 | 0 | 0.465 | 0.465 | 256 |
| MultiTasker | 1536 | 648 | 0 | 0.422 | 0.422 | 256 |
| Schemer | 1536 | 737 | 0 | 0.480 | 0.480 | 256 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 512 | 279 | 0.545 |
| Cragvolt (Dynamo, SCARER, start 300) | 512 | 211 | 0.412 |
| Flintzip (Dasher, LAUGHER, start 50) | 512 | 320 | 0.625 |
| Flintzip (Dasher, SCARER, start 50) | 512 | 284 | 0.555 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 512 | 254 | 0.496 |
| Mothimble (MultiTasker, SCARER, start 100) | 512 | 195 | 0.381 |
| Popcoil (Dynamo, LAUGHER, start 100) | 512 | 268 | 0.523 |
| Popcoil (Dynamo, SCARER, start 100) | 512 | 213 | 0.416 |
| Rusebud (Schemer, LAUGHER, start 70) | 512 | 269 | 0.525 |
| Rusebud (Schemer, SCARER, start 70) | 512 | 232 | 0.453 |
| Skimfin (Dasher, LAUGHER, start 100) | 512 | 328 | 0.641 |
| Skimfin (Dasher, SCARER, start 100) | 512 | 296 | 0.578 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 512 | 261 | 0.510 |
| Tinkettle (MultiTasker, SCARER, start 50) | 512 | 194 | 0.379 |
| Vesperix (Schemer, LAUGHER, start 20) | 512 | 260 | 0.508 |
| Vesperix (Schemer, SCARER, start 20) | 512 | 232 | 0.453 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1857 | 0.453 | 0.453 |
| LAUGHER | 2239 | 0.547 | 0.547 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 2195 | 1901 | 0.536 | 0.536 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 2048 | 1043 | 576 | 429 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 64 | 64 | 0 | 78 | 0.500 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 58 | 70 | 0 | 70 | 0.453 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 73 | 55 | 0 | 71 | 0.570 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 69 | 59 | 0 | 77 | 0.539 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 85 | 43 | 0 | 65 | 0.664 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 83 | 45 | 0 | 69 | 0.648 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 74 | 54 | 0 | 84 | 0.578 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 74 | 54 | 0 | 82 | 0.578 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 49 | 79 | 0 | 69 | 0.383 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 45 | 83 | 0 | 63 | 0.352 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 58 | 70 | 0 | 62 | 0.453 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 62 | 66 | 0 | 58 | 0.484 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 55 | 73 | 0 | 61 | 0.430 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 52 | 76 | 0 | 68 | 0.406 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 51 | 77 | 0 | 67 | 0.398 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 52 | 76 | 0 | 64 | 0.406 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 33 | 95 | 0 | 65 | 0.258 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 34 | 94 | 0 | 62 | 0.266 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 49 | 79 | 0 | 65 | 0.383 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 54 | 74 | 0 | 62 | 0.422 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 57 | 71 | 0 | 67 | 0.445 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 56 | 72 | 0 | 68 | 0.438 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 55 | 73 | 0 | 77 | 0.430 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 51 | 77 | 0 | 69 | 0.398 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 46 | 82 | 0 | 70 | 0.359 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 47 | 81 | 0 | 67 | 0.367 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 53 | 75 | 0 | 67 | 0.414 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 59 | 69 | 0 | 63 | 0.461 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 61 | 67 | 0 | 71 | 0.477 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 60 | 68 | 0 | 74 | 0.469 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 72 | 56 | 0 | 64 | 0.563 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 66 | 62 | 0 | 76 | 0.516 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 4096 | 361.6 | 363.4 | 359.9 |
| turn20 | 4096 | 547.6 | 571.5 | 523.7 |
| turn30 | 3805 | 679.6 | 744.3 | 614.8 |
| turn40 | 2035 | 742.3 | 846.1 | 638.5 |
| turn50 | 573 | 727.8 | 854.1 | 601.6 |
| turn60 | 138 | 744.0 | 871.7 | 616.2 |
| turn80 | 3 | 873.0 | 854.3 | 891.7 |
| turn100 | 0 | – | – | – |
| turn125 | 0 | – | – | – |
| turn150 | 0 | – | – | – |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 2048 | 75.0 | 610.3 | 173.4 | 139.8 | 643.0 | 4.3 | 17.7 | 68.4 | 5.9 | 1.8 | 0.399 | 0.362 | 2.2 | 1.250 | 12.3 | 5.5 | 1.031 | 0.0 | 0.0 | 0.421 |
| Dynamo | 2048 | 200.0 | 1205.0 | 248.7 | 433.1 | 288.9 | 1.9 | 26.8 | 114.5 | 7.8 | 2.5 | 1.237 | 0.542 | 0.0 | 1.9 | 17.7 | 7.6 | 0.658 | 0.0 | 0.0 | 0.432 |
| MultiTasker | 2048 | 75.0 | 2207.9 | 240.8 | 868.3 | 71.1 | 0.474 | 26.2 | 154.9 | 7.9 | 2.5 | 2.5 | 0.457 | 5.0 | 2.0 | 18.0 | 7.9 | 0.249 | 0.0 | 0.0 | 0.450 |
| Schemer | 2048 | 45.0 | 1021.2 | 229.0 | 381.3 | 233.6 | 1.6 | 346.7 | 91.8 | 7.7 | 2.4 | 1.089 | 0.510 | 0.0 | 1.8 | 17.4 | 7.3 | 0.590 | 0.0 | 0.0 | 0.436 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 4079 | 0.457 |
| energyTrailerWonFromTurn40 | 2030 | 0.295 |
| energyTrailerWonFromTurn60 | 138 | 0.261 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 1260 | 0.0 | -11.4 | 0.375 |
| Mind Scramble | 2317 | 0.0 | 0.0 | 0.464 |
| Position Swap | 1989 | 0.0 | 16.4 | 0.624 |
| Sludge Alert | 1752 | 0.0 | 11.4 | 0.526 |
| Small Snatcher | 1853 | 91.0 | 0.0 | 0.473 |
| Sneaky Thief | 1239 | 180.0 | 0.0 | 0.485 |
| Super Shield | 2565 | 0.0 | 0.0 | 0.488 |
| Total Confusion | 1151 | 0.0 | 0.0 | 0.426 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 0
- longestFinished: 90
- matchesWithThreeOrMoreUnderfundedFinishVisits: 215
