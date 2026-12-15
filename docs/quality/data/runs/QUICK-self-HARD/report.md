# Balance run · QUICK-self-HARD

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), strategy HARD on both seats, cap 1000 individual turns.

Rules: `{name=QUICK, winningEnergy=1100, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=12, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=2, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
QUICK-self-HARD | 1024 | 100.00 | 100.00 | 35 | 47 | 72 |  44.8  52.1  57.6  45.6 | 46.4 | 54.8 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 1021 | 99.7 |
| 100 | 1024 | 100.0 |
| 150 | 1024 | 100.0 |
| 200 | 1024 | 100.0 |
| 300 | 1024 | 100.0 |
| 500 | 1024 | 100.0 |
| 1000 | 1024 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 35.4 | 35 | 47 | 72 | 35 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 384 | 172 | 0 | 0.448 | 0.448 | 64 |
| Dynamo | 384 | 200 | 0 | 0.521 | 0.521 | 64 |
| MultiTasker | 384 | 221 | 0 | 0.576 | 0.576 | 64 |
| Schemer | 384 | 175 | 0 | 0.456 | 0.456 | 64 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 128 | 63 | 0.492 |
| Cragvolt (Dynamo, SCARER, start 300) | 128 | 69 | 0.539 |
| Flintzip (Dasher, LAUGHER, start 50) | 128 | 60 | 0.469 |
| Flintzip (Dasher, SCARER, start 50) | 128 | 43 | 0.336 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 128 | 79 | 0.617 |
| Mothimble (MultiTasker, SCARER, start 100) | 128 | 63 | 0.492 |
| Popcoil (Dynamo, LAUGHER, start 100) | 128 | 69 | 0.539 |
| Popcoil (Dynamo, SCARER, start 100) | 128 | 63 | 0.492 |
| Rusebud (Schemer, LAUGHER, start 70) | 128 | 72 | 0.563 |
| Rusebud (Schemer, SCARER, start 70) | 128 | 53 | 0.414 |
| Skimfin (Dasher, LAUGHER, start 100) | 128 | 69 | 0.539 |
| Skimfin (Dasher, SCARER, start 100) | 128 | 64 | 0.500 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 128 | 75 | 0.586 |
| Tinkettle (MultiTasker, SCARER, start 50) | 128 | 68 | 0.531 |
| Vesperix (Schemer, LAUGHER, start 20) | 128 | 62 | 0.484 |
| Vesperix (Schemer, SCARER, start 20) | 128 | 52 | 0.406 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 475 | 0.464 | 0.464 |
| LAUGHER | 549 | 0.536 | 0.536 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 561 | 463 | 0.548 | 0.548 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 512 | 227 | 167 | 118 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 17 | 15 | 0 | 17 | 0.531 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 12 | 20 | 0 | 16 | 0.375 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 13 | 19 | 0 | 21 | 0.406 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 11 | 21 | 0 | 15 | 0.344 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 12 | 20 | 0 | 14 | 0.375 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 8 | 24 | 0 | 16 | 0.250 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 22 | 10 | 0 | 16 | 0.688 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 12 | 20 | 0 | 14 | 0.375 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 15 | 17 | 0 | 17 | 0.469 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 21 | 11 | 0 | 11 | 0.656 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 17 | 15 | 0 | 17 | 0.531 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 17 | 15 | 0 | 19 | 0.531 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 15 | 17 | 0 | 15 | 0.469 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 17 | 15 | 0 | 17 | 0.531 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 16 | 16 | 0 | 16 | 0.500 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 22 | 0.438 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 21 | 11 | 0 | 17 | 0.656 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 17 | 15 | 0 | 19 | 0.531 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 20 | 12 | 0 | 18 | 0.625 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 16 | 0.438 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 11 | 21 | 0 | 23 | 0.344 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 16 | 0.438 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 16 | 16 | 0 | 16 | 0.500 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 18 | 14 | 0 | 18 | 0.563 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 32 | 15 | 17 | 0 | 19 | 0.469 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 32 | 9 | 23 | 0 | 15 | 0.281 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 32 | 15 | 17 | 0 | 19 | 0.469 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 32 | 17 | 15 | 0 | 19 | 0.531 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 32 | 11 | 21 | 0 | 19 | 0.344 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 32 | 14 | 18 | 0 | 20 | 0.438 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 32 | 12 | 20 | 0 | 20 | 0.375 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 32 | 12 | 20 | 0 | 24 | 0.375 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 1024 | 308.4 | 329.4 | 287.4 |
| turn20 | 1024 | 541.3 | 610.9 | 471.8 |
| turn30 | 838 | 767.5 | 878.5 | 656.4 |
| turn40 | 254 | 819.6 | 987.9 | 651.3 |
| turn50 | 23 | 833.9 | 1007.6 | 660.3 |
| turn60 | 3 | 930.0 | 1003.3 | 856.7 |
| turn80 | 0 | – | – | – |
| turn100 | 0 | – | – | – |
| turn125 | 0 | – | – | – |
| turn150 | 0 | – | – | – |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 512 | 75.0 | 564.4 | 113.9 | 3.4 | 503.0 | 3.4 | 16.5 | 94.9 | 5.5 | 1.188 | 0.010 | 0.520 | 1.7 | 1.6 | 11.3 | 5.2 | 1.014 | 0.0 | 0.0 | 0.396 |
| Dynamo | 512 | 200.0 | 911.8 | 177.1 | 307.6 | 296.8 | 2.0 | 23.4 | 100.5 | 5.9 | 1.8 | 0.879 | 0.793 | 0.0 | 2.2 | 14.8 | 6.0 | 0.678 | 0.0 | 0.0 | 0.422 |
| MultiTasker | 512 | 75.0 | 1349.2 | 261.3 | 53.3 | 102.0 | 0.680 | 27.3 | 75.6 | 4.9 | 2.7 | 0.152 | 0.463 | 1.092 | 2.4 | 14.5 | 3.9 | 0.299 | 0.0 | 0.0 | 0.379 |
| Schemer | 512 | 45.0 | 823.4 | 144.0 | 481.3 | 326.4 | 2.2 | 463.2 | 94.0 | 6.2 | 1.6 | 1.375 | 0.756 | 0.0 | 2.3 | 14.8 | 6.6 | 0.760 | 0.0 | 0.0 | 0.461 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 1017 | 0.365 |
| energyTrailerWonFromTurn40 | 254 | 0.146 |
| energyTrailerWonFromTurn60 | 3 | 0.333 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 371 | 0.0 | -11.7 | 0.235 |
| Mind Scramble | 754 | 0.0 | 0.0 | 0.379 |
| Position Swap | 888 | 0.0 | 21.8 | 0.569 |
| Sludge Alert | 540 | 0.0 | 11.8 | 0.463 |
| Small Snatcher | 238 | 89.7 | 0.0 | 0.328 |
| Sneaky Thief | 431 | 170.5 | 0.0 | 0.517 |
| Super Shield | 884 | 0.0 | 0.0 | 0.389 |
| Total Confusion | 282 | 0.0 | 0.0 | 0.387 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 0
- longestFinished: 72
- matchesWithThreeOrMoreUnderfundedFinishVisits: 99
