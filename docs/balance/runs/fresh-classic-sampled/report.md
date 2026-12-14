# Balance run · fresh-classic-sampled

SAMPLED design, STANDARD roster, 5000 blocks (seeds 1000001–1005000), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
fresh-classic-sampled | 10000 | 99.99 | 100.00 | 58 | 90 | 160 |  52.8  48.3  47.3  50.4 | 50.4 | 51.5 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 5516 | 55.2 |
| 100 | 9788 | 97.9 |
| 150 | 9999 | 100.0 |
| 200 | 10000 | 100.0 |
| 300 | 10000 | 100.0 |
| 500 | 10000 | 100.0 |
| 1000 | 10000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 61.3 | 58 | 90 | 160 | 58 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 4970 | 2626 | 0 | 0.528 | 0.528 | 0 |
| Dynamo | 3604 | 1741 | 0 | 0.483 | 0.483 | 656 |
| MultiTasker | 3780 | 1788 | 0 | 0.473 | 0.473 | 674 |
| Schemer | 4986 | 2515 | 0 | 0.504 | 0.504 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 2574 | 1262 | 0.490 |
| Fungus (Dasher, LAUGHER, start 50) | 2510 | 1310 | 0.522 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 2470 | 1261 | 0.511 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 2460 | 1325 | 0.539 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 2460 | 1316 | 0.535 |
| Randall Boggs (Schemer, SCARER, start 20) | 2516 | 1254 | 0.498 |
| Roz (MultiTasker, SCARER, start 100) | 2554 | 1200 | 0.470 |
| Yeti (Dynamo, LAUGHER, start 100) | 2456 | 1072 | 0.436 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 5040 | 0.504 | 0.504 |
| LAUGHER | 4960 | 0.496 | 0.496 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 5146 | 4854 | 0.515 | 0.515 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 5000 | 2508 | 1319 | 1173 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 1204 | 604 | 600 | 0 | 618 | 0.502 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 656 | 369 | 287 | 0 | 311 | 0.563 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 352 | 248 | 0 | 318 | 0.587 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 1278 | 552 | 726 | 0 | 681 | 0.432 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 602 | 304 | 298 | 0 | 315 | 0.505 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 674 | 344 | 330 | 0 | 337 | 0.510 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 2488 | 1188 | 1300 | 0 | 1322 | 0.477 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 1198 | 711 | 487 | 0 | 596 | 0.593 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 1300 | 616 | 684 | 0 | 648 | 0.474 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 10000 | 394.5 | 398.8 | 390.2 |
| turn20 | 9999 | 654.7 | 663.3 | 646.1 |
| turn30 | 9979 | 914.2 | 948.3 | 880.2 |
| turn40 | 9687 | 1189.9 | 1270.7 | 1109.0 |
| turn50 | 7861 | 1377.6 | 1506.3 | 1248.9 |
| turn60 | 4700 | 1448.3 | 1603.1 | 1293.4 |
| turn80 | 1156 | 1515.9 | 1691.6 | 1340.1 |
| turn100 | 231 | 1435.7 | 1687.8 | 1183.6 |
| turn125 | 29 | 1318.8 | 1673.1 | 964.4 |
| turn150 | 1 | 547.5 | 935.0 | 160.0 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 4970 | 74.7 | 752.6 | 87.2 | 674.0 | 1512.9 | 10.1 | 25.3 | 175.4 | 7.7 | 0.998 | 1.9 | 0.483 | 6.6 | 1.9 | 14.8 | 7.3 | 1.235 | 0.0 | 0.0 | 0.877 |
| Dynamo | 4916 | 200.1 | 1716.6 | 311.3 | 603.3 | 383.2 | 2.6 | 46.7 | 151.9 | 11.1 | 3.1 | 1.7 | 0.988 | 0.0 | 3.6 | 23.6 | 10.4 | 0.608 | 0.0 | 0.145 | 0.688 |
| MultiTasker | 5128 | 74.9 | 3020.3 | 290.8 | 762.5 | 37.6 | 0.250 | 46.9 | 163.2 | 10.9 | 2.9 | 2.2 | 1.033 | 5.6 | 3.5 | 23.5 | 9.8 | 0.110 | 0.0 | 0.141 | 0.367 |
| Schemer | 4986 | 44.8 | 1454.5 | 282.9 | 379.8 | 356.8 | 2.4 | 461.2 | 79.0 | 10.5 | 2.9 | 1.085 | 0.974 | 0.0 | 2.9 | 21.9 | 9.4 | 0.609 | 0.0 | 0.116 | 0.695 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 9980 | 0.493 |
| energyTrailerWonFromTurn40 | 9673 | 0.412 |
| energyTrailerWonFromTurn60 | 4687 | 0.321 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 7300 | 0.0 | 25.4 | 0.603 |
| Contamination Code | 4726 | 0.0 | -25.8 | 0.324 |
| Mind Scramble | 7516 | 0.0 | 0.0 | 0.443 |
| Position Swap | 10082 | 0.0 | 22.1 | 0.641 |
| Small Snatcher | 7604 | 89.9 | 0.0 | 0.457 |
| Sneaky Thief | 4898 | 179.3 | 0.0 | 0.462 |
| Super Shield | 12453 | 0.0 | 0.0 | 0.453 |
| Total Confusion | 4925 | 0.0 | 0.0 | 0.434 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 1
- longestFinished: 160
- matchesWithThreeOrMoreUnderfundedFinishVisits: 1088
