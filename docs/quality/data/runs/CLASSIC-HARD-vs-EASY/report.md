# Balance run · CLASSIC-HARD-vs-EASY

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), HARD against EASY on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/4/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=3, extraSteps=0, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (HARD seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2048 | 2048 | 1621 | 0.792 | 0.773 | 0.809 |
| team SCARER | 1024 | 1024 | 796 | 0.777 | 0.751 | 0.802 |
| class Dasher | 512 | 512 | 406 | 0.793 | 0.756 | 0.826 |
| moving first | 1024 | 1024 | 811 | 0.792 | 0.766 | 0.816 |
| moving second | 1024 | 1024 | 810 | 0.791 | 0.765 | 0.815 |
| team LAUGHER | 1024 | 1024 | 825 | 0.806 | 0.780 | 0.829 |
| class Dynamo | 512 | 512 | 422 | 0.824 | 0.789 | 0.855 |
| class MultiTasker | 512 | 512 | 383 | 0.748 | 0.709 | 0.784 |
| class Schemer | 512 | 512 | 410 | 0.801 | 0.764 | 0.833 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 646 | 329 | 49 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
CLASSIC-HARD-vs-EASY | 2048 | 99.90 | 100.00 | 65 | 103 | 163 |  55.6  49.5  45.6  49.3 | 48.6 | 50.0 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 809 | 39.5 |
| 100 | 1931 | 94.3 |
| 150 | 2046 | 99.9 |
| 200 | 2048 | 100.0 |
| 300 | 2048 | 100.0 |
| 500 | 2048 | 100.0 |
| 1000 | 2048 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 68.4 | 65 | 103 | 163 | 65 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 768 | 427 | 0 | 0.556 | 0.556 | 128 |
| Dynamo | 768 | 380 | 0 | 0.495 | 0.495 | 128 |
| MultiTasker | 768 | 350 | 0 | 0.456 | 0.456 | 128 |
| Schemer | 768 | 379 | 0 | 0.493 | 0.493 | 128 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 256 | 136 | 0.531 |
| Cragvolt (Dynamo, SCARER, start 300) | 256 | 121 | 0.473 |
| Flintzip (Dasher, LAUGHER, start 50) | 256 | 148 | 0.578 |
| Flintzip (Dasher, SCARER, start 50) | 256 | 135 | 0.527 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 256 | 126 | 0.492 |
| Mothimble (MultiTasker, SCARER, start 100) | 256 | 119 | 0.465 |
| Popcoil (Dynamo, LAUGHER, start 100) | 256 | 126 | 0.492 |
| Popcoil (Dynamo, SCARER, start 100) | 256 | 125 | 0.488 |
| Rusebud (Schemer, LAUGHER, start 70) | 256 | 126 | 0.492 |
| Rusebud (Schemer, SCARER, start 70) | 256 | 129 | 0.504 |
| Skimfin (Dasher, LAUGHER, start 100) | 256 | 146 | 0.570 |
| Skimfin (Dasher, SCARER, start 100) | 256 | 126 | 0.492 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 256 | 122 | 0.477 |
| Tinkettle (MultiTasker, SCARER, start 50) | 256 | 111 | 0.434 |
| Vesperix (Schemer, LAUGHER, start 20) | 256 | 123 | 0.480 |
| Vesperix (Schemer, SCARER, start 20) | 256 | 129 | 0.504 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 995 | 0.486 | 0.486 |
| LAUGHER | 1053 | 0.514 | 0.514 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1025 | 1023 | 0.500 | 0.500 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1024 | 695 | 165 | 164 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 33 | 0.453 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 31 | 33 | 0 | 27 | 0.484 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 36 | 28 | 0 | 34 | 0.563 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 33 | 31 | 0 | 31 | 0.516 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 33 | 31 | 0 | 35 | 0.516 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 34 | 0.500 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 37 | 27 | 0 | 31 | 0.578 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 30 | 0.438 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 40 | 0.438 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 32 | 0.500 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 37 | 0.453 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 34 | 0.500 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 31 | 0.484 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 33 | 31 | 0 | 35 | 0.516 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 33 | 31 | 0 | 33 | 0.516 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 25 | 39 | 0 | 29 | 0.391 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 25 | 39 | 0 | 29 | 0.391 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 25 | 39 | 0 | 27 | 0.391 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 34 | 30 | 0 | 28 | 0.531 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 33 | 0.453 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 32 | 0.500 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 28 | 0.500 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 32 | 0.438 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 25 | 39 | 0 | 31 | 0.391 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 34 | 0.438 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 28 | 0.500 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 33 | 0.484 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 36 | 28 | 0 | 34 | 0.563 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 38 | 26 | 0 | 32 | 0.594 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 36 | 28 | 0 | 34 | 0.563 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 30 | 0.500 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2048 | 281.9 | 264.0 | 299.8 |
| turn20 | 2048 | 427.9 | 409.5 | 446.2 |
| turn30 | 2048 | 545.3 | 582.1 | 508.6 |
| turn40 | 2036 | 705.2 | 818.9 | 591.5 |
| turn50 | 1797 | 864.6 | 1043.2 | 685.9 |
| turn60 | 1284 | 943.8 | 1169.2 | 718.5 |
| turn80 | 477 | 1054.9 | 1317.8 | 792.0 |
| turn100 | 123 | 1076.8 | 1318.6 | 835.1 |
| turn125 | 26 | 1039.0 | 1360.2 | 717.7 |
| turn150 | 3 | 1092.2 | 1476.0 | 708.3 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1024 | 75.0 | 751.5 | 239.7 | 404.7 | 1325.4 | 8.8 | 27.6 | 108.5 | 7.3 | 2.6 | 1.156 | 0.724 | 4.1 | 2.4 | 19.2 | 8.1 | 1.120 | 0.0 | 0.0 | 0.582 |
| Dynamo | 1024 | 200.0 | 1466.8 | 437.8 | 421.8 | 581.0 | 3.9 | 39.9 | 166.9 | 9.5 | 4.4 | 1.205 | 1.106 | 0.0 | 3.6 | 25.2 | 10.1 | 0.771 | 0.0 | 0.082 | 0.549 |
| MultiTasker | 1024 | 75.0 | 2548.7 | 447.8 | 822.7 | 293.6 | 2.0 | 41.7 | 215.5 | 9.2 | 4.7 | 2.4 | 0.858 | 5.9 | 3.6 | 25.8 | 9.0 | 0.481 | 0.0 | 0.089 | 0.595 |
| Schemer | 1024 | 45.0 | 1269.0 | 426.7 | 503.1 | 556.6 | 3.7 | 545.9 | 144.5 | 9.6 | 4.4 | 1.438 | 1.074 | 0.0 | 3.6 | 25.5 | 10.0 | 0.749 | 0.0 | 0.105 | 0.557 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 2040 | 0.538 |
| energyTrailerWonFromTurn40 | 2031 | 0.334 |
| energyTrailerWonFromTurn60 | 1282 | 0.239 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 1240 | 0.0 | -25.6 | 0.424 |
| Mind Scramble | 2117 | 0.0 | 0.0 | 0.464 |
| Position Swap | 2452 | 0.0 | 21.8 | 0.556 |
| Sludge Alert | 1627 | 0.0 | 27.8 | 0.548 |
| Small Snatcher | 1041 | 88.9 | 0.0 | 0.459 |
| Sneaky Thief | 1306 | 169.4 | 0.0 | 0.493 |
| Super Shield | 2726 | 0.0 | 0.0 | 0.454 |
| Total Confusion | 1132 | 0.0 | 0.0 | 0.452 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 2
- longestFinished: 163
- matchesWithThreeOrMoreUnderfundedFinishVisits: 257
