# Balance run · QUICK-MEDIUM-vs-EASY

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), MEDIUM against EASY on both teams and seats, cap 1000 individual turns.

Rules: `{name=QUICK, winningEnergy=1100, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=12, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=2, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (MEDIUM seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2048 | 2048 | 1631 | 0.796 | 0.778 | 0.813 |
| team SCARER | 1024 | 1024 | 784 | 0.766 | 0.739 | 0.791 |
| class Dasher | 512 | 512 | 403 | 0.787 | 0.750 | 0.820 |
| moving first | 1024 | 1024 | 863 | 0.843 | 0.819 | 0.864 |
| moving second | 1024 | 1024 | 768 | 0.750 | 0.723 | 0.776 |
| team LAUGHER | 1024 | 1024 | 847 | 0.827 | 0.803 | 0.849 |
| class Dynamo | 512 | 512 | 412 | 0.805 | 0.768 | 0.837 |
| class MultiTasker | 512 | 512 | 405 | 0.791 | 0.754 | 0.824 |
| class Schemer | 512 | 512 | 411 | 0.803 | 0.766 | 0.835 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 650 | 331 | 43 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
QUICK-MEDIUM-vs-EASY | 2048 | 100.00 | 100.00 | 35 | 47 | 79 |  52.3  48.8  50.4  48.4 | 46.9 | 54.6 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 2041 | 99.7 |
| 100 | 2048 | 100.0 |
| 150 | 2048 | 100.0 |
| 200 | 2048 | 100.0 |
| 300 | 2048 | 100.0 |
| 500 | 2048 | 100.0 |
| 1000 | 2048 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 36.2 | 35 | 47 | 79 | 35 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 768 | 402 | 0 | 0.523 | 0.523 | 128 |
| Dynamo | 768 | 375 | 0 | 0.488 | 0.488 | 128 |
| MultiTasker | 768 | 387 | 0 | 0.504 | 0.504 | 128 |
| Schemer | 768 | 372 | 0 | 0.484 | 0.484 | 128 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 256 | 146 | 0.570 |
| Cragvolt (Dynamo, SCARER, start 300) | 256 | 119 | 0.465 |
| Flintzip (Dasher, LAUGHER, start 50) | 256 | 141 | 0.551 |
| Flintzip (Dasher, SCARER, start 50) | 256 | 128 | 0.500 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 256 | 128 | 0.500 |
| Mothimble (MultiTasker, SCARER, start 100) | 256 | 129 | 0.504 |
| Popcoil (Dynamo, LAUGHER, start 100) | 256 | 124 | 0.484 |
| Popcoil (Dynamo, SCARER, start 100) | 256 | 114 | 0.445 |
| Rusebud (Schemer, LAUGHER, start 70) | 256 | 141 | 0.551 |
| Rusebud (Schemer, SCARER, start 70) | 256 | 113 | 0.441 |
| Skimfin (Dasher, LAUGHER, start 100) | 256 | 138 | 0.539 |
| Skimfin (Dasher, SCARER, start 100) | 256 | 123 | 0.480 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 256 | 134 | 0.523 |
| Tinkettle (MultiTasker, SCARER, start 50) | 256 | 124 | 0.484 |
| Vesperix (Schemer, LAUGHER, start 20) | 256 | 135 | 0.527 |
| Vesperix (Schemer, SCARER, start 20) | 256 | 111 | 0.434 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 961 | 0.469 | 0.469 |
| LAUGHER | 1087 | 0.531 | 0.531 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1119 | 929 | 0.546 | 0.546 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1024 | 693 | 213 | 118 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 27 | 37 | 0 | 37 | 0.422 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 36 | 0.469 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 31 | 33 | 0 | 39 | 0.484 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 33 | 31 | 0 | 37 | 0.516 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 33 | 31 | 0 | 29 | 0.516 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 33 | 31 | 0 | 35 | 0.516 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 38 | 0.500 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 38 | 0.500 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 31 | 33 | 0 | 35 | 0.484 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 38 | 0.469 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 25 | 39 | 0 | 29 | 0.391 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 35 | 0.484 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 34 | 0.500 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 39 | 0.453 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 26 | 38 | 0 | 38 | 0.406 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 37 | 0.453 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 26 | 38 | 0 | 32 | 0.406 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 32 | 0.469 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 31 | 33 | 0 | 31 | 0.484 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 36 | 28 | 0 | 32 | 0.563 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 34 | 30 | 0 | 36 | 0.531 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 36 | 28 | 0 | 34 | 0.563 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 33 | 31 | 0 | 31 | 0.516 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 27 | 37 | 0 | 35 | 0.422 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 31 | 33 | 0 | 37 | 0.484 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 36 | 0.438 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 23 | 41 | 0 | 33 | 0.359 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 30 | 0.500 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 33 | 0.453 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 24 | 40 | 0 | 42 | 0.375 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 27 | 37 | 0 | 37 | 0.422 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2048 | 326.1 | 328.1 | 324.0 |
| turn20 | 2048 | 531.6 | 579.0 | 484.2 |
| turn30 | 1723 | 690.3 | 809.5 | 571.0 |
| turn40 | 578 | 767.9 | 950.0 | 585.8 |
| turn50 | 55 | 786.4 | 948.7 | 624.0 |
| turn60 | 8 | 652.3 | 961.4 | 343.3 |
| turn80 | 0 | – | – | – |
| turn100 | 0 | – | – | – |
| turn125 | 0 | – | – | – |
| turn150 | 0 | – | – | – |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1024 | 75.0 | 570.8 | 136.2 | 65.6 | 542.3 | 3.6 | 15.6 | 72.7 | 5.6 | 1.455 | 0.188 | 0.451 | 1.8 | 1.230 | 11.5 | 5.2 | 0.979 | 0.0 | 0.0 | 0.391 |
| Dynamo | 1024 | 200.0 | 1020.9 | 206.6 | 308.6 | 245.8 | 1.6 | 21.5 | 91.2 | 6.6 | 2.1 | 0.882 | 0.667 | 0.0 | 2.0 | 15.6 | 6.4 | 0.637 | 0.0 | 0.0 | 0.362 |
| MultiTasker | 1024 | 75.0 | 1618.9 | 256.8 | 355.8 | 106.6 | 0.711 | 21.7 | 106.5 | 5.8 | 2.6 | 1.017 | 0.429 | 2.5 | 2.0 | 15.5 | 5.2 | 0.317 | 0.0 | 0.0 | 0.391 |
| Schemer | 1024 | 45.0 | 867.1 | 177.8 | 304.5 | 260.3 | 1.7 | 311.6 | 76.7 | 6.5 | 1.9 | 0.870 | 0.582 | 0.0 | 1.9 | 15.1 | 6.4 | 0.638 | 0.0 | 0.0 | 0.387 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 2038 | 0.384 |
| energyTrailerWonFromTurn40 | 577 | 0.177 |
| energyTrailerWonFromTurn60 | 8 | 0.0 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 643 | 0.0 | -11.8 | 0.414 |
| Mind Scramble | 1287 | 0.0 | 0.0 | 0.508 |
| Position Swap | 1484 | 0.0 | 15.7 | 0.599 |
| Sludge Alert | 841 | 0.0 | 11.9 | 0.553 |
| Small Snatcher | 338 | 91.1 | 0.0 | 0.373 |
| Sneaky Thief | 762 | 174.7 | 0.0 | 0.508 |
| Super Shield | 1472 | 0.0 | 0.0 | 0.470 |
| Total Confusion | 392 | 0.0 | 0.0 | 0.477 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 0
- longestFinished: 79
- matchesWithThreeOrMoreUnderfundedFinishVisits: 124
