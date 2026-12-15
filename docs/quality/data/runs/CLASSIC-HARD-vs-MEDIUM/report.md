# Balance run · CLASSIC-HARD-vs-MEDIUM

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), HARD against MEDIUM on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/4/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=3, extraSteps=0, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (HARD seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2048 | 2048 | 1165 | 0.569 | 0.547 | 0.590 |
| team SCARER | 1024 | 1024 | 584 | 0.570 | 0.540 | 0.600 |
| class Dasher | 512 | 512 | 283 | 0.553 | 0.509 | 0.595 |
| moving first | 1024 | 1024 | 581 | 0.567 | 0.537 | 0.597 |
| moving second | 1024 | 1024 | 584 | 0.570 | 0.540 | 0.600 |
| team LAUGHER | 1024 | 1024 | 581 | 0.567 | 0.537 | 0.597 |
| class Dynamo | 512 | 512 | 291 | 0.568 | 0.525 | 0.611 |
| class MultiTasker | 512 | 512 | 267 | 0.521 | 0.478 | 0.564 |
| class Schemer | 512 | 512 | 324 | 0.633 | 0.590 | 0.673 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 329 | 507 | 188 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
CLASSIC-HARD-vs-MEDIUM | 2048 | 98.14 | 100.00 | 67 | 124 | 264 |  51.0  47.9  43.6  57.4 | 50.1 | 49.9 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 711 | 34.7 |
| 100 | 1811 | 88.4 |
| 150 | 2010 | 98.1 |
| 200 | 2042 | 99.7 |
| 300 | 2048 | 100.0 |
| 500 | 2048 | 100.0 |
| 1000 | 2048 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 73.2 | 67 | 124 | 264 | 67 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 768 | 392 | 0 | 0.510 | 0.510 | 128 |
| Dynamo | 768 | 368 | 0 | 0.479 | 0.479 | 128 |
| MultiTasker | 768 | 335 | 0 | 0.436 | 0.436 | 128 |
| Schemer | 768 | 441 | 0 | 0.574 | 0.574 | 128 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 256 | 121 | 0.473 |
| Cragvolt (Dynamo, SCARER, start 300) | 256 | 126 | 0.492 |
| Flintzip (Dasher, LAUGHER, start 50) | 256 | 138 | 0.539 |
| Flintzip (Dasher, SCARER, start 50) | 256 | 126 | 0.492 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 256 | 108 | 0.422 |
| Mothimble (MultiTasker, SCARER, start 100) | 256 | 113 | 0.441 |
| Popcoil (Dynamo, LAUGHER, start 100) | 256 | 126 | 0.492 |
| Popcoil (Dynamo, SCARER, start 100) | 256 | 123 | 0.480 |
| Rusebud (Schemer, LAUGHER, start 70) | 256 | 132 | 0.516 |
| Rusebud (Schemer, SCARER, start 70) | 256 | 148 | 0.578 |
| Skimfin (Dasher, LAUGHER, start 100) | 256 | 140 | 0.547 |
| Skimfin (Dasher, SCARER, start 100) | 256 | 116 | 0.453 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 256 | 114 | 0.445 |
| Tinkettle (MultiTasker, SCARER, start 50) | 256 | 128 | 0.500 |
| Vesperix (Schemer, LAUGHER, start 20) | 256 | 142 | 0.555 |
| Vesperix (Schemer, SCARER, start 20) | 256 | 147 | 0.574 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1027 | 0.501 | 0.501 |
| LAUGHER | 1021 | 0.499 | 0.499 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1021 | 1027 | 0.499 | 0.499 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1024 | 517 | 252 | 255 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 32 | 0.438 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 41 | 0.484 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 32 | 0.438 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 31 | 0.453 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 36 | 28 | 0 | 32 | 0.563 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 30 | 0.500 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 24 | 40 | 0 | 30 | 0.375 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 34 | 30 | 0 | 34 | 0.531 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 27 | 37 | 0 | 33 | 0.422 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 29 | 0.484 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 36 | 0.500 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 23 | 0.453 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 36 | 28 | 0 | 34 | 0.563 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 26 | 0.500 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 30 | 0.438 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 34 | 30 | 0 | 32 | 0.531 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 29 | 0.453 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 19 | 45 | 0 | 39 | 0.297 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 38 | 26 | 0 | 28 | 0.594 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 31 | 0.484 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 29 | 0.547 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 37 | 27 | 0 | 21 | 0.578 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 26 | 38 | 0 | 34 | 0.406 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 26 | 38 | 0 | 28 | 0.406 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 34 | 30 | 0 | 38 | 0.531 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 35 | 29 | 0 | 37 | 0.547 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 37 | 27 | 0 | 37 | 0.578 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 41 | 23 | 0 | 33 | 0.641 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 41 | 23 | 0 | 33 | 0.641 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 41 | 23 | 0 | 33 | 0.641 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 36 | 28 | 0 | 34 | 0.563 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 32 | 0.469 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2048 | 240.7 | 246.2 | 235.1 |
| turn20 | 2048 | 355.7 | 378.5 | 333.0 |
| turn30 | 2048 | 526.6 | 579.8 | 473.5 |
| turn40 | 2041 | 756.4 | 866.3 | 646.6 |
| turn50 | 1813 | 970.1 | 1134.2 | 806.1 |
| turn60 | 1375 | 1096.7 | 1327.5 | 865.9 |
| turn80 | 574 | 1159.5 | 1479.0 | 840.0 |
| turn100 | 248 | 1105.2 | 1500.6 | 709.8 |
| turn125 | 100 | 1096.8 | 1572.0 | 621.7 |
| turn150 | 39 | 1057.8 | 1638.2 | 477.5 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1024 | 75.0 | 656.0 | 196.3 | 402.3 | 1474.4 | 9.8 | 27.1 | 149.9 | 6.4 | 2.2 | 1.149 | 0.901 | 4.8 | 2.6 | 17.2 | 7.6 | 1.333 | 0.0 | 0.0 | 0.907 |
| Dynamo | 1024 | 200.0 | 1330.5 | 396.5 | 1011.7 | 1175.4 | 7.8 | 53.8 | 227.9 | 8.6 | 3.9 | 2.9 | 1.496 | 0.0 | 4.5 | 25.0 | 10.1 | 1.116 | 0.0 | 0.063 | 1.133 |
| MultiTasker | 1024 | 75.0 | 2183.6 | 429.2 | 811.1 | 656.7 | 4.4 | 46.1 | 209.2 | 7.9 | 4.7 | 2.3 | 0.888 | 5.4 | 4.4 | 26.0 | 7.8 | 0.732 | 0.0 | 0.094 | 1.195 |
| Schemer | 1024 | 45.0 | 1166.7 | 355.1 | 1108.1 | 1016.3 | 6.8 | 945.3 | 182.2 | 8.8 | 3.7 | 3.2 | 1.387 | 0.0 | 4.6 | 24.6 | 10.2 | 1.046 | 0.0 | 0.070 | 1.123 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 2024 | 0.454 |
| energyTrailerWonFromTurn40 | 2041 | 0.338 |
| energyTrailerWonFromTurn60 | 1374 | 0.229 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 1470 | 0.0 | -25.4 | 0.314 |
| Mind Scramble | 2467 | 0.0 | 0.0 | 0.428 |
| Position Swap | 2967 | 0.0 | 26.2 | 0.551 |
| Sludge Alert | 1906 | 0.0 | 28.4 | 0.534 |
| Small Snatcher | 1382 | 85.9 | 0.0 | 0.381 |
| Sneaky Thief | 1544 | 161.6 | 0.0 | 0.449 |
| Super Shield | 3276 | 0.0 | 0.0 | 0.402 |
| Total Confusion | 1450 | 0.0 | 0.0 | 0.354 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 38
- longestFinished: 264
- matchesWithThreeOrMoreUnderfundedFinishVisits: 607
