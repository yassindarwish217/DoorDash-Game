# Balance run · versus-ORIGINAL_CPU

SAMPLED design, STANDARD roster, 2000 blocks (seeds 1000001–1002000), CPU against ORIGINAL_CPU on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (CPU seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 8000 | 8000 | 5582 | 0.698 | 0.688 | 0.708 |
| team SCARER | 4000 | 4000 | 2593 | 0.648 | 0.633 | 0.663 |
| class MultiTasker | 1974 | 1974 | 1431 | 0.725 | 0.705 | 0.744 |
| moving first | 4000 | 4000 | 2825 | 0.706 | 0.692 | 0.720 |
| moving second | 4000 | 4000 | 2757 | 0.689 | 0.675 | 0.703 |
| team LAUGHER | 4000 | 4000 | 2989 | 0.747 | 0.734 | 0.760 |
| class Dynamo | 1966 | 1966 | 1333 | 0.678 | 0.657 | 0.698 |
| class Dasher | 2026 | 2026 | 1526 | 0.753 | 0.734 | 0.771 |
| class Schemer | 2034 | 2034 | 1292 | 0.635 | 0.614 | 0.656 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 2021 | 1540 | 439 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
versus-ORIGINAL_CPU | 8000 | 99.89 | 100.00 | 62 | 98 | 202 |  60.3  45.4  49.0  43.8 | 45.1 | 50.8 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 3654 | 45.7 |
| 100 | 7663 | 95.8 |
| 150 | 7991 | 99.9 |
| 200 | 7999 | 100.0 |
| 300 | 8000 | 100.0 |
| 500 | 8000 | 100.0 |
| 1000 | 8000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 65.5 | 62 | 98 | 202 | 62 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 4052 | 2443 | 0 | 0.603 | 0.603 | 0 |
| Dynamo | 2956 | 1343 | 0 | 0.454 | 0.454 | 488 |
| MultiTasker | 2900 | 1422 | 0 | 0.490 | 0.490 | 524 |
| Schemer | 4068 | 1780 | 0 | 0.438 | 0.438 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 2012 | 1039 | 0.516 |
| Fungus (Dasher, LAUGHER, start 50) | 2116 | 1267 | 0.599 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 2072 | 918 | 0.443 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 1996 | 917 | 0.459 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 1936 | 1176 | 0.607 |
| Randall Boggs (Schemer, SCARER, start 20) | 1996 | 862 | 0.432 |
| Roz (MultiTasker, SCARER, start 100) | 1936 | 907 | 0.468 |
| Yeti (Dynamo, LAUGHER, start 100) | 1936 | 914 | 0.472 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 3604 | 0.451 | 0.451 |
| LAUGHER | 4396 | 0.550 | 0.550 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 4068 | 3932 | 0.509 | 0.509 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 4000 | 2460 | 804 | 736 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 1032 | 423 | 609 | 0 | 523 | 0.410 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 488 | 263 | 225 | 0 | 243 | 0.539 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 476 | 231 | 245 | 0 | 255 | 0.485 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 948 | 394 | 554 | 0 | 480 | 0.416 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 464 | 241 | 223 | 0 | 225 | 0.519 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 524 | 272 | 252 | 0 | 260 | 0.519 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 2072 | 792 | 1280 | 0 | 1078 | 0.382 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 984 | 518 | 466 | 0 | 500 | 0.526 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 1012 | 470 | 542 | 0 | 504 | 0.464 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 8000 | 292.9 | 319.6 | 266.2 |
| turn20 | 8000 | 461.9 | 517.9 | 405.9 |
| turn30 | 7997 | 620.9 | 726.6 | 515.2 |
| turn40 | 7874 | 817.1 | 1001.9 | 632.4 |
| turn50 | 6697 | 989.2 | 1218.4 | 760.0 |
| turn60 | 4590 | 1088.9 | 1335.7 | 842.0 |
| turn80 | 1486 | 1185.3 | 1463.4 | 907.1 |
| turn100 | 367 | 1206.3 | 1487.0 | 925.6 |
| turn125 | 57 | 1204.1 | 1483.4 | 924.7 |
| turn150 | 11 | 1085.9 | 1366.0 | 805.8 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 4052 | 73.9 | 651.3 | 237.8 | 342.8 | 1468.4 | 9.8 | 25.9 | 121.1 | 6.6 | 2.6 | 0.980 | 0.577 | 4.3 | 2.0 | 17.2 | 3.7 | 1.202 | 0.0 | 0.0 | 0.468 |
| Dynamo | 3932 | 201.5 | 1357.9 | 519.5 | 247.5 | 518.9 | 3.5 | 43.3 | 147.4 | 8.8 | 5.3 | 0.707 | 0.938 | 0.0 | 3.5 | 24.4 | 5.4 | 0.666 | 0.0 | 0.128 | 0.400 |
| MultiTasker | 3948 | 74.5 | 2452.0 | 498.5 | 375.7 | 157.0 | 1.047 | 45.2 | 226.5 | 8.8 | 5.1 | 1.073 | 1.024 | 3.8 | 3.6 | 25.5 | 5.4 | 0.262 | 0.0 | 0.129 | 0.347 |
| Schemer | 4068 | 45.5 | 1137.5 | 451.9 | 169.8 | 505.5 | 3.4 | 313.0 | 92.1 | 8.2 | 4.9 | 0.485 | 0.933 | 0.0 | 3.1 | 22.9 | 5.0 | 0.659 | 0.0 | 0.110 | 0.384 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 7957 | 0.422 |
| energyTrailerWonFromTurn40 | 7854 | 0.300 |
| energyTrailerWonFromTurn60 | 4582 | 0.243 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 6111 | 0.0 | 25.9 | 0.588 |
| Contamination Code | 3843 | 0.0 | -26.1 | 0.384 |
| Mind Scramble | 6084 | 0.0 | 0.0 | 0.459 |
| Position Swap | 8254 | 0.0 | 22.5 | 0.632 |
| Small Snatcher | 6201 | 85.4 | 0.0 | 0.481 |
| Sneaky Thief | 4080 | 167.7 | 0.0 | 0.488 |
| Super Shield | 10395 | 0.0 | 0.0 | 0.477 |
| Total Confusion | 4024 | 0.0 | 0.0 | 0.464 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 9
- longestFinished: 202
- matchesWithThreeOrMoreUnderfundedFinishVisits: 925
