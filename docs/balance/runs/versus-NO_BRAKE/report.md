# Balance run · versus-NO_BRAKE

SAMPLED design, STANDARD roster, 2000 blocks (seeds 1000001–1002000), CPU against NO_BRAKE on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (CPU seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 8000 | 8000 | 5634 | 0.704 | 0.694 | 0.714 |
| team SCARER | 4000 | 4000 | 2657 | 0.664 | 0.649 | 0.679 |
| class MultiTasker | 1974 | 1974 | 1433 | 0.726 | 0.706 | 0.745 |
| moving first | 4000 | 4000 | 2852 | 0.713 | 0.699 | 0.727 |
| moving second | 4000 | 4000 | 2782 | 0.696 | 0.681 | 0.710 |
| team LAUGHER | 4000 | 4000 | 2977 | 0.744 | 0.730 | 0.758 |
| class Dynamo | 1966 | 1966 | 1348 | 0.686 | 0.665 | 0.706 |
| class Dasher | 2026 | 2026 | 1517 | 0.749 | 0.729 | 0.767 |
| class Schemer | 2034 | 2034 | 1336 | 0.657 | 0.636 | 0.677 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 2052 | 1530 | 418 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
versus-NO_BRAKE | 8000 | 99.89 | 100.00 | 63 | 100 | 208 |  58.9  44.9  49.1  45.5 | 46.0 | 50.9 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 3475 | 43.4 |
| 100 | 7616 | 95.2 |
| 150 | 7991 | 99.9 |
| 200 | 7999 | 100.0 |
| 300 | 8000 | 100.0 |
| 500 | 8000 | 100.0 |
| 1000 | 8000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 66.6 | 63 | 100 | 208 | 63 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 4052 | 2387 | 0 | 0.589 | 0.589 | 0 |
| Dynamo | 2956 | 1327 | 0 | 0.449 | 0.449 | 488 |
| MultiTasker | 2900 | 1424 | 0 | 0.491 | 0.491 | 524 |
| Schemer | 4068 | 1850 | 0 | 0.455 | 0.455 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 2012 | 1039 | 0.516 |
| Fungus (Dasher, LAUGHER, start 50) | 2116 | 1236 | 0.584 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 2072 | 943 | 0.455 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 1996 | 921 | 0.461 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 1936 | 1151 | 0.595 |
| Randall Boggs (Schemer, SCARER, start 20) | 1996 | 907 | 0.454 |
| Roz (MultiTasker, SCARER, start 100) | 1936 | 909 | 0.470 |
| Yeti (Dynamo, LAUGHER, start 100) | 1936 | 894 | 0.462 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 3680 | 0.460 | 0.460 |
| LAUGHER | 4320 | 0.540 | 0.540 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 4070 | 3930 | 0.509 | 0.509 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 4000 | 2470 | 800 | 730 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 1032 | 426 | 606 | 0 | 528 | 0.413 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 488 | 265 | 223 | 0 | 241 | 0.543 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 476 | 230 | 246 | 0 | 256 | 0.483 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 948 | 396 | 552 | 0 | 488 | 0.418 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 464 | 241 | 223 | 0 | 225 | 0.519 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 524 | 272 | 252 | 0 | 260 | 0.519 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 2072 | 843 | 1229 | 0 | 1071 | 0.407 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 984 | 536 | 448 | 0 | 496 | 0.545 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 1012 | 471 | 541 | 0 | 505 | 0.465 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 8000 | 292.3 | 320.6 | 264.1 |
| turn20 | 8000 | 458.1 | 516.0 | 400.1 |
| turn30 | 7995 | 617.3 | 726.7 | 508.0 |
| turn40 | 7891 | 816.8 | 1006.1 | 627.5 |
| turn50 | 6826 | 986.2 | 1227.0 | 745.4 |
| turn60 | 4764 | 1080.0 | 1345.3 | 814.6 |
| turn80 | 1647 | 1177.5 | 1474.8 | 880.2 |
| turn100 | 420 | 1197.1 | 1510.7 | 883.6 |
| turn125 | 64 | 1200.6 | 1508.8 | 892.3 |
| turn150 | 11 | 1085.9 | 1366.0 | 805.8 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 4052 | 73.9 | 640.9 | 210.8 | 480.9 | 1594.4 | 10.6 | 24.8 | 150.7 | 6.5 | 2.4 | 1.374 | 0.568 | 5.1 | 2.0 | 16.6 | 3.7 | 1.247 | 0.0 | 0.0 | 0.661 |
| Dynamo | 3932 | 201.5 | 1364.6 | 522.7 | 447.1 | 596.8 | 4.0 | 43.6 | 164.6 | 8.9 | 5.3 | 1.277 | 0.951 | 0.0 | 3.5 | 24.6 | 5.4 | 0.690 | 0.0 | 0.128 | 0.527 |
| MultiTasker | 3948 | 74.5 | 2453.4 | 498.5 | 378.0 | 160.5 | 1.070 | 45.0 | 228.6 | 8.8 | 5.1 | 1.080 | 1.023 | 3.8 | 3.6 | 25.5 | 5.4 | 0.262 | 0.0 | 0.129 | 0.387 |
| Schemer | 4068 | 45.5 | 1142.0 | 454.8 | 315.7 | 547.5 | 3.6 | 403.0 | 90.7 | 8.2 | 4.9 | 0.902 | 0.939 | 0.0 | 3.1 | 23.1 | 5.0 | 0.678 | 0.0 | 0.109 | 0.584 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 7958 | 0.417 |
| energyTrailerWonFromTurn40 | 7871 | 0.295 |
| energyTrailerWonFromTurn60 | 4754 | 0.232 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 6103 | 0.0 | 25.9 | 0.591 |
| Contamination Code | 3844 | 0.0 | -26.1 | 0.386 |
| Mind Scramble | 6068 | 0.0 | 0.0 | 0.458 |
| Position Swap | 8246 | 0.0 | 22.7 | 0.632 |
| Small Snatcher | 6189 | 85.2 | 0.0 | 0.480 |
| Sneaky Thief | 4063 | 167.0 | 0.0 | 0.495 |
| Super Shield | 10380 | 0.0 | 0.0 | 0.478 |
| Total Confusion | 4020 | 0.0 | 0.0 | 0.463 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 9
- longestFinished: 208
- matchesWithThreeOrMoreUnderfundedFinishVisits: 1101
