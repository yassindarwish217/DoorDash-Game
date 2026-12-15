# Balance run · STRATEGY-HARD-vs-MEDIUM

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), HARD against MEDIUM on both teams and seats, cap 1000 individual turns.

Rules: `{name=STRATEGY, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=1/2/3/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=0, cardTrade=80}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (HARD seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2048 | 2048 | 1263 | 0.617 | 0.595 | 0.638 |
| team SCARER | 1024 | 1024 | 604 | 0.590 | 0.559 | 0.620 |
| class Dasher | 512 | 512 | 292 | 0.570 | 0.527 | 0.613 |
| moving first | 1024 | 1024 | 647 | 0.632 | 0.602 | 0.661 |
| moving second | 1024 | 1024 | 616 | 0.602 | 0.571 | 0.631 |
| team LAUGHER | 1024 | 1024 | 659 | 0.644 | 0.614 | 0.672 |
| class Dynamo | 512 | 512 | 319 | 0.623 | 0.580 | 0.664 |
| class MultiTasker | 512 | 512 | 335 | 0.654 | 0.612 | 0.694 |
| class Schemer | 512 | 512 | 317 | 0.619 | 0.576 | 0.660 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 403 | 457 | 164 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
STRATEGY-HARD-vs-MEDIUM | 2048 | 99.17 | 100.00 | 61 | 102 | 258 |  45.7  49.7  51.3  53.3 | 47.3 | 51.5 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 1006 | 49.1 |
| 100 | 1938 | 94.6 |
| 150 | 2031 | 99.2 |
| 200 | 2046 | 99.9 |
| 300 | 2048 | 100.0 |
| 500 | 2048 | 100.0 |
| 1000 | 2048 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 65.3 | 61 | 102 | 258 | 61 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 768 | 351 | 0 | 0.457 | 0.457 | 128 |
| Dynamo | 768 | 382 | 0 | 0.497 | 0.497 | 128 |
| MultiTasker | 768 | 394 | 0 | 0.513 | 0.513 | 128 |
| Schemer | 768 | 409 | 0 | 0.533 | 0.533 | 128 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 256 | 137 | 0.535 |
| Cragvolt (Dynamo, SCARER, start 300) | 256 | 121 | 0.473 |
| Flintzip (Dasher, LAUGHER, start 50) | 256 | 131 | 0.512 |
| Flintzip (Dasher, SCARER, start 50) | 256 | 110 | 0.430 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 256 | 135 | 0.527 |
| Mothimble (MultiTasker, SCARER, start 100) | 256 | 124 | 0.484 |
| Popcoil (Dynamo, LAUGHER, start 100) | 256 | 136 | 0.531 |
| Popcoil (Dynamo, SCARER, start 100) | 256 | 116 | 0.453 |
| Rusebud (Schemer, LAUGHER, start 70) | 256 | 129 | 0.504 |
| Rusebud (Schemer, SCARER, start 70) | 256 | 125 | 0.488 |
| Skimfin (Dasher, LAUGHER, start 100) | 256 | 131 | 0.512 |
| Skimfin (Dasher, SCARER, start 100) | 256 | 107 | 0.418 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 256 | 135 | 0.527 |
| Tinkettle (MultiTasker, SCARER, start 50) | 256 | 128 | 0.500 |
| Vesperix (Schemer, LAUGHER, start 20) | 256 | 145 | 0.566 |
| Vesperix (Schemer, SCARER, start 20) | 256 | 138 | 0.539 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 969 | 0.473 | 0.473 |
| LAUGHER | 1079 | 0.527 | 0.527 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1055 | 993 | 0.515 | 0.515 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1024 | 567 | 244 | 213 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 26 | 38 | 0 | 32 | 0.406 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 36 | 0.469 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 23 | 41 | 0 | 43 | 0.359 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 23 | 41 | 0 | 39 | 0.359 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 32 | 0.469 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 31 | 0.453 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 36 | 0.438 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 40 | 0.438 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 34 | 30 | 0 | 28 | 0.531 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 32 | 0.469 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 33 | 0.453 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 30 | 0.500 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 28 | 0.500 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 33 | 0.453 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 21 | 43 | 0 | 29 | 0.328 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 22 | 0.469 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 33 | 0.453 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 33 | 31 | 0 | 31 | 0.516 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 39 | 0.547 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 31 | 0.453 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 31 | 33 | 0 | 35 | 0.484 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 37 | 0.453 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 33 | 31 | 0 | 39 | 0.516 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 33 | 31 | 0 | 27 | 0.516 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 36 | 28 | 0 | 34 | 0.563 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 32 | 0.500 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 34 | 0.500 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 36 | 28 | 0 | 38 | 0.563 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 30 | 0.438 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 34 | 30 | 0 | 26 | 0.531 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 31 | 0.453 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 36 | 28 | 0 | 34 | 0.563 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2048 | 257.5 | 263.1 | 252.0 |
| turn20 | 2048 | 396.3 | 420.0 | 372.6 |
| turn30 | 2047 | 589.7 | 660.8 | 518.6 |
| turn40 | 2005 | 849.6 | 983.2 | 715.9 |
| turn50 | 1672 | 1080.6 | 1265.0 | 896.2 |
| turn60 | 1100 | 1201.3 | 1442.9 | 959.6 |
| turn80 | 342 | 1182.8 | 1572.0 | 793.7 |
| turn100 | 117 | 1084.2 | 1529.1 | 639.3 |
| turn125 | 46 | 1061.1 | 1483.0 | 639.2 |
| turn150 | 18 | 1037.8 | 1505.9 | 569.7 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1024 | 75.0 | 665.7 | 217.9 | 332.9 | 1382.2 | 9.2 | 26.1 | 121.5 | 5.7 | 2.4 | 0.951 | 0.868 | 5.7 | 2.3 | 14.1 | 5.9 | 1.265 | 0.0 | 0.020 | 0.803 |
| Dynamo | 1024 | 200.0 | 1451.0 | 375.5 | 940.3 | 1026.6 | 6.8 | 40.7 | 230.5 | 8.7 | 3.7 | 2.7 | 1.291 | 0.0 | 3.6 | 22.7 | 9.1 | 1.063 | 0.0 | 0.080 | 1.089 |
| MultiTasker | 1024 | 75.0 | 2232.9 | 417.8 | 732.1 | 545.5 | 3.6 | 37.6 | 170.1 | 7.7 | 4.5 | 2.1 | 0.782 | 5.0 | 3.4 | 22.8 | 6.3 | 0.710 | 0.0 | 0.077 | 0.972 |
| Schemer | 1024 | 45.0 | 1247.6 | 329.6 | 953.3 | 871.0 | 5.8 | 814.8 | 165.6 | 8.6 | 3.4 | 2.7 | 1.184 | 0.0 | 3.5 | 21.7 | 8.8 | 0.978 | 0.0 | 0.079 | 1.077 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 2035 | 0.454 |
| energyTrailerWonFromTurn40 | 2002 | 0.304 |
| energyTrailerWonFromTurn60 | 1099 | 0.208 |

## Cards (swing on resolution, including trades)

|  | resolutionsIncludingTrades | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 1169 | 65.5 | -5.3 | 0.443 |
| Mind Scramble | 2054 | 76.3 | 0.0 | 0.465 |
| Position Swap | 2437 | 11.7 | 37.4 | 0.616 |
| Sludge Alert | 1568 | 1.7 | 28.6 | 0.571 |
| Small Snatcher | 934 | 97.2 | 0.0 | 0.361 |
| Sneaky Thief | 1220 | 180.1 | 0.0 | 0.447 |
| Super Shield | 2559 | 6.9 | 0.0 | 0.431 |
| Total Confusion | 1088 | 74.0 | 0.0 | 0.407 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 17
- longestFinished: 258
- matchesWithThreeOrMoreUnderfundedFinishVisits: 533
