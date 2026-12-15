# Balance run · STRATEGY-MEDIUM-vs-EASY

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), MEDIUM against EASY on both teams and seats, cap 1000 individual turns.

Rules: `{name=STRATEGY, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=1/2/3/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=0, cardTrade=80}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (MEDIUM seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2048 | 2048 | 1593 | 0.778 | 0.759 | 0.795 |
| team SCARER | 1024 | 1024 | 770 | 0.752 | 0.725 | 0.777 |
| class Dasher | 512 | 512 | 380 | 0.742 | 0.703 | 0.778 |
| moving first | 1024 | 1024 | 778 | 0.760 | 0.733 | 0.785 |
| moving second | 1024 | 1024 | 815 | 0.796 | 0.770 | 0.819 |
| team LAUGHER | 1024 | 1024 | 823 | 0.804 | 0.778 | 0.827 |
| class Dynamo | 512 | 512 | 404 | 0.789 | 0.752 | 0.822 |
| class MultiTasker | 512 | 512 | 389 | 0.760 | 0.721 | 0.795 |
| class Schemer | 512 | 512 | 420 | 0.820 | 0.785 | 0.851 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 634 | 325 | 65 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
STRATEGY-MEDIUM-vs-EASY | 2048 | 98.44 | 100.00 | 66 | 114 | 264 |  49.5  49.1  49.9  51.6 | 47.4 | 48.2 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 769 | 37.5 |
| 100 | 1855 | 90.6 |
| 150 | 2016 | 98.4 |
| 200 | 2045 | 99.9 |
| 300 | 2048 | 100.0 |
| 500 | 2048 | 100.0 |
| 1000 | 2048 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 71.4 | 66 | 114 | 264 | 66 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 768 | 380 | 0 | 0.495 | 0.495 | 128 |
| Dynamo | 768 | 377 | 0 | 0.491 | 0.491 | 128 |
| MultiTasker | 768 | 383 | 0 | 0.499 | 0.499 | 128 |
| Schemer | 768 | 396 | 0 | 0.516 | 0.516 | 128 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 256 | 131 | 0.512 |
| Cragvolt (Dynamo, SCARER, start 300) | 256 | 124 | 0.484 |
| Flintzip (Dasher, LAUGHER, start 50) | 256 | 134 | 0.523 |
| Flintzip (Dasher, SCARER, start 50) | 256 | 121 | 0.473 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 256 | 134 | 0.523 |
| Mothimble (MultiTasker, SCARER, start 100) | 256 | 125 | 0.488 |
| Popcoil (Dynamo, LAUGHER, start 100) | 256 | 127 | 0.496 |
| Popcoil (Dynamo, SCARER, start 100) | 256 | 123 | 0.480 |
| Rusebud (Schemer, LAUGHER, start 70) | 256 | 142 | 0.555 |
| Rusebud (Schemer, SCARER, start 70) | 256 | 124 | 0.484 |
| Skimfin (Dasher, LAUGHER, start 100) | 256 | 134 | 0.523 |
| Skimfin (Dasher, SCARER, start 100) | 256 | 119 | 0.465 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 256 | 134 | 0.523 |
| Tinkettle (MultiTasker, SCARER, start 50) | 256 | 118 | 0.461 |
| Vesperix (Schemer, LAUGHER, start 20) | 256 | 141 | 0.551 |
| Vesperix (Schemer, SCARER, start 20) | 256 | 117 | 0.457 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 971 | 0.474 | 0.474 |
| LAUGHER | 1077 | 0.526 | 0.526 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 987 | 1061 | 0.482 | 0.482 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1024 | 699 | 144 | 181 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 34 | 0.500 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 33 | 0.453 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 32 | 0.469 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 31 | 33 | 0 | 31 | 0.484 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 30 | 0.500 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 31 | 0.453 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 27 | 37 | 0 | 29 | 0.422 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 31 | 0.547 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 34 | 30 | 0 | 34 | 0.531 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 35 | 29 | 0 | 27 | 0.547 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 28 | 0.469 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 31 | 0.453 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 34 | 0.438 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 26 | 38 | 0 | 32 | 0.406 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 27 | 37 | 0 | 29 | 0.422 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 22 | 0.438 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 31 | 33 | 0 | 37 | 0.484 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 33 | 0.484 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 28 | 0.500 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 34 | 30 | 0 | 32 | 0.531 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 30 | 0.438 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 26 | 0.500 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 28 | 0.469 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 32 | 0.438 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 25 | 0.547 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 33 | 31 | 0 | 35 | 0.516 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 31 | 0.453 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 27 | 37 | 0 | 27 | 0.422 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 33 | 0.453 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2048 | 297.7 | 281.6 | 313.7 |
| turn20 | 2048 | 446.2 | 439.9 | 452.5 |
| turn30 | 2046 | 582.7 | 631.5 | 533.9 |
| turn40 | 2021 | 766.4 | 902.2 | 630.5 |
| turn50 | 1816 | 948.2 | 1179.4 | 717.0 |
| turn60 | 1336 | 1036.5 | 1345.4 | 727.7 |
| turn80 | 553 | 1071.7 | 1530.0 | 613.3 |
| turn100 | 203 | 1027.7 | 1590.8 | 464.6 |
| turn125 | 72 | 1011.2 | 1604.0 | 418.4 |
| turn150 | 33 | 1011.4 | 1577.2 | 445.5 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1024 | 75.0 | 755.7 | 270.7 | 402.0 | 1339.7 | 8.9 | 26.1 | 124.7 | 6.7 | 2.9 | 1.148 | 0.751 | 4.7 | 2.3 | 16.5 | 6.8 | 1.169 | 0.0 | 0.040 | 0.718 |
| Dynamo | 1024 | 200.0 | 1559.8 | 438.8 | 978.6 | 1105.1 | 7.4 | 36.7 | 194.2 | 9.5 | 4.4 | 2.8 | 1.074 | 0.0 | 3.3 | 25.1 | 9.7 | 0.884 | 0.0 | 0.070 | 1.035 |
| MultiTasker | 1024 | 75.0 | 2640.6 | 473.4 | 971.0 | 483.5 | 3.2 | 39.1 | 238.8 | 9.2 | 5.0 | 2.8 | 0.856 | 5.8 | 3.3 | 25.6 | 8.2 | 0.564 | 0.0 | 0.084 | 1.057 |
| Schemer | 1024 | 45.0 | 1356.7 | 408.0 | 984.4 | 845.5 | 5.6 | 750.7 | 183.9 | 9.5 | 4.2 | 2.8 | 1.017 | 0.0 | 3.3 | 24.4 | 9.4 | 0.823 | 0.0 | 0.072 | 1.041 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 2029 | 0.497 |
| energyTrailerWonFromTurn40 | 2016 | 0.318 |
| energyTrailerWonFromTurn60 | 1334 | 0.177 |

## Cards (swing on resolution, including trades)

|  | resolutionsIncludingTrades | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 1124 | 74.3 | -2.1 | 0.504 |
| Mind Scramble | 1944 | 77.2 | 0.0 | 0.474 |
| Position Swap | 2264 | 10.8 | 32.9 | 0.576 |
| Sludge Alert | 1486 | 0.0 | 28.7 | 0.541 |
| Small Snatcher | 861 | 91.2 | 0.0 | 0.434 |
| Sneaky Thief | 1187 | 176.2 | 0.0 | 0.490 |
| Super Shield | 2453 | 1.5 | 0.0 | 0.457 |
| Total Confusion | 1031 | 76.2 | 0.0 | 0.403 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 32
- longestFinished: 264
- matchesWithThreeOrMoreUnderfundedFinishVisits: 339
