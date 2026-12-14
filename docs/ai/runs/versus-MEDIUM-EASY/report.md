# Balance run · versus-MEDIUM-EASY

SAMPLED design, STANDARD roster, 500 blocks (seeds 1000001–1000500), MEDIUM against EASY on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (MEDIUM seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2000 | 2000 | 1479 | 0.740 | 0.720 | 0.758 |
| team SCARER | 1000 | 1000 | 668 | 0.668 | 0.638 | 0.696 |
| class MultiTasker | 494 | 494 | 336 | 0.680 | 0.638 | 0.720 |
| moving first | 1000 | 1000 | 757 | 0.757 | 0.729 | 0.783 |
| moving second | 1000 | 1000 | 722 | 0.722 | 0.693 | 0.749 |
| team LAUGHER | 1000 | 1000 | 811 | 0.811 | 0.786 | 0.834 |
| class Dynamo | 508 | 508 | 373 | 0.734 | 0.694 | 0.771 |
| class Dasher | 494 | 494 | 420 | 0.850 | 0.816 | 0.879 |
| class Schemer | 504 | 504 | 350 | 0.694 | 0.653 | 0.733 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 564 | 351 | 85 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
versus-MEDIUM-EASY | 2000 | 97.25 | 100.00 | 69 | 134 | 286 |  65.9  44.1  42.4  44.0 | 42.9 | 51.7 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 642 | 32.1 |
| 100 | 1657 | 82.9 |
| 150 | 1945 | 97.3 |
| 200 | 1989 | 99.5 |
| 300 | 2000 | 100.0 |
| 500 | 2000 | 100.0 |
| 1000 | 2000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 77.1 | 69 | 134 | 286 | 69 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 651 | 0 | 0.659 | 0.659 | 0 |
| Dynamo | 712 | 314 | 0 | 0.441 | 0.441 | 152 |
| MultiTasker | 724 | 307 | 0 | 0.424 | 0.424 | 132 |
| Schemer | 1008 | 444 | 0 | 0.440 | 0.440 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 516 | 252 | 0.488 |
| Fungus (Dasher, LAUGHER, start 50) | 584 | 376 | 0.644 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 492 | 221 | 0.449 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 520 | 226 | 0.435 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 404 | 275 | 0.681 |
| Randall Boggs (Schemer, SCARER, start 20) | 516 | 223 | 0.432 |
| Roz (MultiTasker, SCARER, start 100) | 472 | 187 | 0.396 |
| Yeti (Dynamo, LAUGHER, start 100) | 496 | 240 | 0.484 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 857 | 0.429 | 0.429 |
| LAUGHER | 1143 | 0.572 | 0.572 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1035 | 965 | 0.518 | 0.518 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1000 | 649 | 193 | 158 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 79 | 157 | 0 | 117 | 0.335 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 152 | 78 | 74 | 0 | 74 | 0.513 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 69 | 63 | 0 | 71 | 0.523 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 70 | 166 | 0 | 122 | 0.297 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 104 | 58 | 46 | 0 | 54 | 0.558 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 59 | 73 | 0 | 69 | 0.447 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 516 | 188 | 328 | 0 | 268 | 0.364 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 240 | 120 | 120 | 0 | 130 | 0.500 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 252 | 136 | 116 | 0 | 130 | 0.540 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2000 | 271.1 | 251.0 | 291.2 |
| turn20 | 1999 | 410.8 | 382.4 | 439.1 |
| turn30 | 1999 | 554.2 | 571.5 | 536.9 |
| turn40 | 1979 | 735.0 | 844.8 | 625.1 |
| turn50 | 1790 | 898.8 | 1102.3 | 695.2 |
| turn60 | 1409 | 998.0 | 1266.3 | 729.6 |
| turn80 | 703 | 1030.6 | 1404.3 | 656.8 |
| turn100 | 353 | 1028.9 | 1489.9 | 567.9 |
| turn125 | 139 | 971.8 | 1542.9 | 400.7 |
| turn150 | 55 | 953.8 | 1499.5 | 408.1 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 70.4 | 748.3 | 174.0 | 565.0 | 1707.1 | 11.4 | 30.7 | 225.3 | 7.7 | 1.9 | 1.6 | 0.750 | 4.6 | 2.3 | 17.6 | 8.2 | 1.299 | 0.0 | 0.0 | 0.728 |
| Dynamo | 1016 | 202.4 | 1522.7 | 466.5 | 1051.4 | 1197.0 | 8.0 | 54.7 | 225.0 | 9.9 | 4.8 | 3.0 | 1.274 | 0.0 | 4.0 | 27.0 | 10.6 | 0.927 | 0.0 | 0.128 | 1.436 |
| MultiTasker | 988 | 73.9 | 2649.0 | 496.6 | 1115.9 | 598.2 | 4.0 | 47.9 | 280.3 | 9.6 | 5.2 | 3.2 | 1.008 | 6.5 | 4.0 | 27.8 | 9.2 | 0.616 | 0.0 | 0.131 | 1.141 |
| Schemer | 1008 | 44.4 | 1258.1 | 418.5 | 971.2 | 793.6 | 5.3 | 787.3 | 100.6 | 9.1 | 4.5 | 2.8 | 1.174 | 0.0 | 3.6 | 25.0 | 9.9 | 0.800 | 0.0 | 0.123 | 1.002 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 1981 | 0.552 |
| energyTrailerWonFromTurn40 | 1976 | 0.329 |
| energyTrailerWonFromTurn60 | 1405 | 0.193 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 1746 | 0.0 | 26.2 | 0.517 |
| Contamination Code | 1119 | 0.0 | -26.2 | 0.366 |
| Mind Scramble | 1766 | 0.0 | 0.0 | 0.455 |
| Position Swap | 2317 | 0.0 | 28.0 | 0.574 |
| Small Snatcher | 1688 | 87.7 | 0.0 | 0.463 |
| Sneaky Thief | 1249 | 172.1 | 0.0 | 0.494 |
| Super Shield | 2902 | 0.0 | 0.0 | 0.443 |
| Total Confusion | 1094 | 0.0 | 0.0 | 0.434 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 55
- longestFinished: 286
- matchesWithThreeOrMoreUnderfundedFinishVisits: 418
