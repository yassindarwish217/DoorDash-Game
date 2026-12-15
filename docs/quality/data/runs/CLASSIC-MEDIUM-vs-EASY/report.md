# Balance run · CLASSIC-MEDIUM-vs-EASY

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), MEDIUM against EASY on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/4/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=3, extraSteps=0, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (MEDIUM seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2048 | 2048 | 1531 | 0.748 | 0.728 | 0.766 |
| team SCARER | 1024 | 1024 | 757 | 0.739 | 0.712 | 0.765 |
| class Dasher | 512 | 512 | 402 | 0.785 | 0.748 | 0.819 |
| moving first | 1024 | 1024 | 769 | 0.751 | 0.724 | 0.776 |
| moving second | 1024 | 1024 | 762 | 0.744 | 0.717 | 0.770 |
| team LAUGHER | 1024 | 1024 | 774 | 0.756 | 0.729 | 0.781 |
| class Dynamo | 512 | 512 | 394 | 0.770 | 0.731 | 0.804 |
| class MultiTasker | 512 | 512 | 358 | 0.699 | 0.658 | 0.737 |
| class Schemer | 512 | 512 | 377 | 0.736 | 0.697 | 0.773 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 581 | 369 | 74 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
CLASSIC-MEDIUM-vs-EASY | 2048 | 97.17 | 100.00 | 72 | 134 | 325 |  57.9  50.1  44.5  47.4 | 49.2 | 50.3 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 563 | 27.5 |
| 100 | 1695 | 82.8 |
| 150 | 1990 | 97.2 |
| 200 | 2035 | 99.4 |
| 300 | 2047 | 100.0 |
| 500 | 2048 | 100.0 |
| 1000 | 2048 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 79.1 | 72 | 134 | 325 | 72 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 768 | 445 | 0 | 0.579 | 0.579 | 128 |
| Dynamo | 768 | 385 | 0 | 0.501 | 0.501 | 128 |
| MultiTasker | 768 | 342 | 0 | 0.445 | 0.445 | 128 |
| Schemer | 768 | 364 | 0 | 0.474 | 0.474 | 128 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 256 | 137 | 0.535 |
| Cragvolt (Dynamo, SCARER, start 300) | 256 | 122 | 0.477 |
| Flintzip (Dasher, LAUGHER, start 50) | 256 | 142 | 0.555 |
| Flintzip (Dasher, SCARER, start 50) | 256 | 146 | 0.570 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 256 | 125 | 0.488 |
| Mothimble (MultiTasker, SCARER, start 100) | 256 | 116 | 0.453 |
| Popcoil (Dynamo, LAUGHER, start 100) | 256 | 125 | 0.488 |
| Popcoil (Dynamo, SCARER, start 100) | 256 | 129 | 0.504 |
| Rusebud (Schemer, LAUGHER, start 70) | 256 | 126 | 0.492 |
| Rusebud (Schemer, SCARER, start 70) | 256 | 125 | 0.488 |
| Skimfin (Dasher, LAUGHER, start 100) | 256 | 148 | 0.578 |
| Skimfin (Dasher, SCARER, start 100) | 256 | 137 | 0.535 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 256 | 119 | 0.465 |
| Tinkettle (MultiTasker, SCARER, start 50) | 256 | 110 | 0.430 |
| Vesperix (Schemer, LAUGHER, start 20) | 256 | 119 | 0.465 |
| Vesperix (Schemer, SCARER, start 20) | 256 | 122 | 0.477 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1007 | 0.492 | 0.492 |
| LAUGHER | 1041 | 0.508 | 0.508 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1031 | 1017 | 0.503 | 0.503 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1024 | 655 | 188 | 181 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 34 | 0.500 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 30 | 0.500 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 33 | 31 | 0 | 27 | 0.516 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 39 | 25 | 0 | 35 | 0.609 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 29 | 0.547 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 39 | 25 | 0 | 31 | 0.609 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 37 | 27 | 0 | 31 | 0.578 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 36 | 28 | 0 | 34 | 0.563 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 32 | 0.438 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 39 | 0.453 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 28 | 0.500 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 35 | 0.484 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 34 | 30 | 0 | 38 | 0.531 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 32 | 0.469 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 39 | 0.547 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 36 | 0.500 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 26 | 38 | 0 | 32 | 0.406 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 22 | 42 | 0 | 30 | 0.344 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 24 | 40 | 0 | 22 | 0.375 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 33 | 31 | 0 | 27 | 0.516 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 26 | 0.469 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 33 | 0.484 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 34 | 0.438 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 25 | 39 | 0 | 33 | 0.391 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 32 | 0.469 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 32 | 0.438 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 36 | 0.500 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 38 | 26 | 0 | 30 | 0.594 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 33 | 0.547 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 33 | 0.484 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2048 | 281.4 | 266.7 | 296.1 |
| turn20 | 2048 | 425.9 | 409.3 | 442.4 |
| turn30 | 2048 | 546.9 | 575.5 | 518.3 |
| turn40 | 2040 | 712.2 | 814.9 | 609.5 |
| turn50 | 1891 | 887.5 | 1066.9 | 708.1 |
| turn60 | 1524 | 973.9 | 1226.9 | 720.9 |
| turn80 | 796 | 1041.8 | 1411.0 | 672.7 |
| turn100 | 365 | 1033.6 | 1480.7 | 586.6 |
| turn125 | 157 | 989.0 | 1562.4 | 415.7 |
| turn150 | 58 | 958.4 | 1637.5 | 279.3 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1024 | 75.0 | 759.5 | 234.8 | 513.4 | 1482.1 | 9.9 | 27.2 | 133.0 | 7.4 | 2.6 | 1.467 | 0.752 | 4.2 | 2.5 | 19.5 | 8.3 | 1.198 | 0.0 | 0.0 | 0.811 |
| Dynamo | 1024 | 200.0 | 1519.3 | 457.6 | 1092.4 | 1277.9 | 8.5 | 43.4 | 206.1 | 9.9 | 4.6 | 3.1 | 1.194 | 0.0 | 3.9 | 27.2 | 10.6 | 0.942 | 0.0 | 0.100 | 1.324 |
| MultiTasker | 1024 | 75.0 | 2680.5 | 461.9 | 1147.1 | 602.6 | 4.0 | 47.0 | 276.4 | 9.7 | 4.9 | 3.3 | 0.943 | 6.5 | 4.0 | 28.4 | 9.6 | 0.615 | 0.0 | 0.103 | 1.104 |
| Schemer | 1024 | 45.0 | 1319.8 | 450.7 | 1187.7 | 990.4 | 6.6 | 877.8 | 190.5 | 9.9 | 4.7 | 3.4 | 1.135 | 0.0 | 3.9 | 27.7 | 10.7 | 0.916 | 0.0 | 0.108 | 1.043 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 2041 | 0.539 |
| energyTrailerWonFromTurn40 | 2036 | 0.352 |
| energyTrailerWonFromTurn60 | 1522 | 0.226 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 1305 | 0.0 | -25.8 | 0.405 |
| Mind Scramble | 2224 | 0.0 | 0.0 | 0.453 |
| Position Swap | 2611 | 0.0 | 22.7 | 0.548 |
| Sludge Alert | 1766 | 0.0 | 28.0 | 0.527 |
| Small Snatcher | 1197 | 89.1 | 0.0 | 0.434 |
| Sneaky Thief | 1351 | 170.3 | 0.0 | 0.497 |
| Super Shield | 2917 | 0.0 | 0.0 | 0.432 |
| Total Confusion | 1277 | 0.0 | 0.0 | 0.415 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 58
- longestFinished: 325
- matchesWithThreeOrMoreUnderfundedFinishVisits: 422
