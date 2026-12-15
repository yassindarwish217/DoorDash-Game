# Balance run · QUICK-HARD-vs-EASY

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), HARD against EASY on both teams and seats, cap 1000 individual turns.

Rules: `{name=QUICK, winningEnergy=1100, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=12, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=2, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (HARD seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2048 | 2048 | 1649 | 0.805 | 0.787 | 0.822 |
| team SCARER | 1024 | 1024 | 794 | 0.775 | 0.749 | 0.800 |
| class Dasher | 512 | 512 | 405 | 0.791 | 0.754 | 0.824 |
| moving first | 1024 | 1024 | 871 | 0.851 | 0.827 | 0.871 |
| moving second | 1024 | 1024 | 778 | 0.760 | 0.733 | 0.785 |
| team LAUGHER | 1024 | 1024 | 855 | 0.835 | 0.811 | 0.856 |
| class Dynamo | 512 | 512 | 420 | 0.820 | 0.785 | 0.851 |
| class MultiTasker | 512 | 512 | 407 | 0.795 | 0.758 | 0.828 |
| class Schemer | 512 | 512 | 417 | 0.814 | 0.778 | 0.846 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 667 | 315 | 42 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
QUICK-HARD-vs-EASY | 2048 | 100.00 | 100.00 | 35 | 47 | 71 |  51.4  50.1  49.3  49.1 | 47.0 | 54.5 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 2044 | 99.8 |
| 100 | 2048 | 100.0 |
| 150 | 2048 | 100.0 |
| 200 | 2048 | 100.0 |
| 300 | 2048 | 100.0 |
| 500 | 2048 | 100.0 |
| 1000 | 2048 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 35.7 | 35 | 47 | 71 | 35 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 768 | 395 | 0 | 0.514 | 0.514 | 128 |
| Dynamo | 768 | 385 | 0 | 0.501 | 0.501 | 128 |
| MultiTasker | 768 | 379 | 0 | 0.493 | 0.493 | 128 |
| Schemer | 768 | 377 | 0 | 0.491 | 0.491 | 128 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 256 | 152 | 0.594 |
| Cragvolt (Dynamo, SCARER, start 300) | 256 | 119 | 0.465 |
| Flintzip (Dasher, LAUGHER, start 50) | 256 | 136 | 0.531 |
| Flintzip (Dasher, SCARER, start 50) | 256 | 127 | 0.496 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 256 | 121 | 0.473 |
| Mothimble (MultiTasker, SCARER, start 100) | 256 | 127 | 0.496 |
| Popcoil (Dynamo, LAUGHER, start 100) | 256 | 120 | 0.469 |
| Popcoil (Dynamo, SCARER, start 100) | 256 | 122 | 0.477 |
| Rusebud (Schemer, LAUGHER, start 70) | 256 | 148 | 0.578 |
| Rusebud (Schemer, SCARER, start 70) | 256 | 118 | 0.461 |
| Skimfin (Dasher, LAUGHER, start 100) | 256 | 140 | 0.547 |
| Skimfin (Dasher, SCARER, start 100) | 256 | 120 | 0.469 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 256 | 136 | 0.531 |
| Tinkettle (MultiTasker, SCARER, start 50) | 256 | 123 | 0.480 |
| Vesperix (Schemer, LAUGHER, start 20) | 256 | 132 | 0.516 |
| Vesperix (Schemer, SCARER, start 20) | 256 | 107 | 0.418 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 963 | 0.470 | 0.470 |
| LAUGHER | 1085 | 0.530 | 0.530 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1117 | 931 | 0.545 | 0.545 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1024 | 709 | 204 | 111 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 26 | 38 | 0 | 36 | 0.406 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 34 | 0.438 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 27 | 37 | 0 | 35 | 0.422 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 35 | 29 | 0 | 37 | 0.547 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 33 | 0.547 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 33 | 31 | 0 | 37 | 0.516 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 38 | 0.500 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 39 | 0.484 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 33 | 31 | 0 | 37 | 0.516 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 38 | 0.469 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 25 | 39 | 0 | 31 | 0.391 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 33 | 31 | 0 | 35 | 0.516 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 33 | 0.547 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 37 | 0.453 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 26 | 38 | 0 | 38 | 0.406 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 33 | 0.453 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 32 | 0.469 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 37 | 27 | 0 | 31 | 0.578 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 34 | 30 | 0 | 36 | 0.531 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 34 | 30 | 0 | 30 | 0.531 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 26 | 38 | 0 | 36 | 0.406 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 38 | 0.500 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 36 | 0.438 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 22 | 42 | 0 | 34 | 0.344 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 31 | 0.484 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 31 | 33 | 0 | 31 | 0.484 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 23 | 41 | 0 | 41 | 0.359 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 33 | 31 | 0 | 33 | 0.516 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 25 | 39 | 0 | 35 | 0.391 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2048 | 331.5 | 335.8 | 327.2 |
| turn20 | 2048 | 546.7 | 604.9 | 488.4 |
| turn30 | 1692 | 707.9 | 834.7 | 581.2 |
| turn40 | 544 | 789.7 | 952.8 | 626.6 |
| turn50 | 48 | 813.7 | 987.6 | 639.9 |
| turn60 | 5 | 675.4 | 983.4 | 367.4 |
| turn80 | 0 | – | – | – |
| turn100 | 0 | – | – | – |
| turn125 | 0 | – | – | – |
| turn150 | 0 | – | – | – |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1024 | 75.0 | 572.1 | 141.8 | 62.5 | 522.9 | 3.5 | 15.6 | 70.5 | 5.6 | 1.5 | 0.179 | 0.462 | 1.8 | 1.261 | 11.6 | 5.2 | 0.979 | 0.0 | 0.0 | 0.358 |
| Dynamo | 1024 | 200.0 | 1019.1 | 207.1 | 257.4 | 221.6 | 1.478 | 21.2 | 87.7 | 6.6 | 2.1 | 0.735 | 0.661 | 0.0 | 1.9 | 15.5 | 6.4 | 0.601 | 0.0 | 0.0 | 0.323 |
| MultiTasker | 1024 | 75.0 | 1673.3 | 263.7 | 362.6 | 80.1 | 0.534 | 20.6 | 96.1 | 6.0 | 2.7 | 1.036 | 0.401 | 2.5 | 2.0 | 15.4 | 5.4 | 0.261 | 0.0 | 0.0 | 0.338 |
| Schemer | 1024 | 45.0 | 870.1 | 177.8 | 292.2 | 239.2 | 1.6 | 309.0 | 76.1 | 6.5 | 1.9 | 0.835 | 0.603 | 0.0 | 1.9 | 15.1 | 6.4 | 0.592 | 0.0 | 0.0 | 0.364 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 2040 | 0.374 |
| energyTrailerWonFromTurn40 | 543 | 0.203 |
| energyTrailerWonFromTurn60 | 5 | 0.0 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 627 | 0.0 | -11.8 | 0.388 |
| Mind Scramble | 1279 | 0.0 | 0.0 | 0.490 |
| Position Swap | 1484 | 0.0 | 16.3 | 0.596 |
| Sludge Alert | 844 | 0.0 | 11.9 | 0.540 |
| Small Snatcher | 331 | 92.2 | 0.0 | 0.338 |
| Sneaky Thief | 749 | 173.4 | 0.0 | 0.502 |
| Super Shield | 1478 | 0.0 | 0.0 | 0.449 |
| Total Confusion | 396 | 0.0 | 0.0 | 0.452 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 0
- longestFinished: 71
- matchesWithThreeOrMoreUnderfundedFinishVisits: 118
