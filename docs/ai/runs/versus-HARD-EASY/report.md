# Balance run · versus-HARD-EASY

SAMPLED design, STANDARD roster, 500 blocks (seeds 1000001–1000500), HARD against EASY on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (HARD seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2000 | 2000 | 1601 | 0.801 | 0.782 | 0.817 |
| team SCARER | 1000 | 1000 | 735 | 0.735 | 0.707 | 0.761 |
| class MultiTasker | 494 | 494 | 383 | 0.775 | 0.736 | 0.810 |
| moving first | 1000 | 1000 | 809 | 0.809 | 0.783 | 0.832 |
| moving second | 1000 | 1000 | 792 | 0.792 | 0.766 | 0.816 |
| team LAUGHER | 1000 | 1000 | 866 | 0.866 | 0.843 | 0.886 |
| class Dynamo | 508 | 508 | 411 | 0.809 | 0.773 | 0.841 |
| class Dasher | 494 | 494 | 426 | 0.862 | 0.829 | 0.890 |
| class Schemer | 504 | 504 | 381 | 0.756 | 0.717 | 0.791 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 661 | 279 | 60 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
versus-HARD-EASY | 2000 | 99.80 | 100.00 | 64 | 104 | 153 |  62.4  45.2  45.7  44.2 | 43.5 | 50.8 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 844 | 42.2 |
| 100 | 1878 | 93.9 |
| 150 | 1996 | 99.8 |
| 200 | 2000 | 100.0 |
| 300 | 2000 | 100.0 |
| 500 | 2000 | 100.0 |
| 1000 | 2000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 67.3 | 64 | 104 | 153 | 64 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 617 | 0 | 0.624 | 0.624 | 0 |
| Dynamo | 712 | 322 | 0 | 0.452 | 0.452 | 152 |
| MultiTasker | 724 | 331 | 0 | 0.457 | 0.457 | 132 |
| Schemer | 1008 | 446 | 0 | 0.442 | 0.442 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 516 | 264 | 0.512 |
| Fungus (Dasher, LAUGHER, start 50) | 584 | 360 | 0.616 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 492 | 216 | 0.439 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 520 | 224 | 0.431 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 404 | 257 | 0.636 |
| Randall Boggs (Schemer, SCARER, start 20) | 516 | 230 | 0.446 |
| Roz (MultiTasker, SCARER, start 100) | 472 | 199 | 0.422 |
| Yeti (Dynamo, LAUGHER, start 100) | 496 | 250 | 0.504 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 869 | 0.435 | 0.435 |
| LAUGHER | 1131 | 0.566 | 0.566 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1017 | 983 | 0.509 | 0.509 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1000 | 721 | 148 | 131 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 84 | 152 | 0 | 120 | 0.356 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 152 | 73 | 79 | 0 | 75 | 0.480 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 67 | 65 | 0 | 67 | 0.508 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 83 | 153 | 0 | 117 | 0.352 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 104 | 59 | 45 | 0 | 61 | 0.567 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 57 | 75 | 0 | 63 | 0.432 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 516 | 204 | 312 | 0 | 264 | 0.395 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 240 | 114 | 126 | 0 | 126 | 0.475 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 252 | 128 | 124 | 0 | 124 | 0.508 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2000 | 273.0 | 253.0 | 293.0 |
| turn20 | 1999 | 414.7 | 390.0 | 439.5 |
| turn30 | 1999 | 556.5 | 576.7 | 536.4 |
| turn40 | 1972 | 732.8 | 852.0 | 613.5 |
| turn50 | 1708 | 884.0 | 1086.2 | 681.8 |
| turn60 | 1215 | 967.2 | 1214.3 | 720.1 |
| turn80 | 417 | 999.2 | 1275.4 | 723.0 |
| turn100 | 130 | 1025.2 | 1373.5 | 676.9 |
| turn125 | 24 | 1025.8 | 1468.0 | 583.5 |
| turn150 | 4 | 1116.5 | 1625.5 | 607.5 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 70.4 | 745.7 | 182.8 | 381.5 | 1490.6 | 9.9 | 31.0 | 204.7 | 7.6 | 2.0 | 1.090 | 0.740 | 4.5 | 2.3 | 17.7 | 8.2 | 1.248 | 0.0 | 0.0 | 0.627 |
| Dynamo | 1016 | 202.4 | 1453.1 | 448.1 | 422.0 | 565.3 | 3.8 | 49.6 | 176.3 | 9.4 | 4.5 | 1.206 | 1.176 | 0.0 | 3.7 | 24.7 | 10.0 | 0.715 | 0.0 | 0.133 | 0.705 |
| MultiTasker | 988 | 73.9 | 2540.0 | 476.8 | 799.5 | 272.8 | 1.8 | 43.5 | 227.5 | 9.2 | 5.0 | 2.3 | 0.940 | 6.0 | 3.7 | 25.5 | 8.7 | 0.468 | 0.0 | 0.129 | 0.611 |
| Schemer | 1008 | 44.4 | 1213.9 | 403.4 | 496.5 | 486.2 | 3.2 | 549.5 | 93.2 | 8.8 | 4.3 | 1.419 | 1.125 | 0.0 | 3.4 | 23.4 | 9.5 | 0.668 | 0.0 | 0.121 | 0.447 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 1980 | 0.544 |
| energyTrailerWonFromTurn40 | 1968 | 0.318 |
| energyTrailerWonFromTurn60 | 1212 | 0.198 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 1669 | 0.0 | 26.0 | 0.530 |
| Contamination Code | 1063 | 0.0 | -26.0 | 0.373 |
| Mind Scramble | 1638 | 0.0 | 0.0 | 0.480 |
| Position Swap | 2170 | 0.0 | 27.2 | 0.606 |
| Small Snatcher | 1550 | 88.2 | 0.0 | 0.471 |
| Sneaky Thief | 1174 | 171.3 | 0.0 | 0.495 |
| Super Shield | 2705 | 0.0 | 0.0 | 0.462 |
| Total Confusion | 1030 | 0.0 | 0.0 | 0.448 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 4
- longestFinished: 153
- matchesWithThreeOrMoreUnderfundedFinishVisits: 273
