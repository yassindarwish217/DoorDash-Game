# Balance run · fresh-original-sampled

SAMPLED design, STANDARD roster, 5000 blocks (seeds 1000001–1005000), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=ORIGINAL, winningEnergy=1000, powerupCost=500, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=0, brakeChoice=false, resetSetback=0, dynamoGainPercent=200, multitaskerGainBonus=200, multitaskerMoves=0/1/1/2/2/3, multitaskerBoostDuration=2, schemerGainBonus=10, schemerSteal=10, schemerStationSteal=10, dasherMoves=2/4/6/8/10/12, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=3}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
fresh-original-sampled | 10000 | 18.65 | 28.04 | >1000 | 293 | 778 |   6.4  86.8  62.1  16.5 | 51.9 | 49.0 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 429 | 4.3 |
| 100 | 1144 | 11.4 |
| 150 | 1865 | 18.7 |
| 200 | 2316 | 23.2 |
| 300 | 2675 | 26.8 |
| 500 | 2792 | 27.9 |
| 1000 | 2804 | 28.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 135.6 | 116 | 293 | 778 | >1000 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 4970 | 61 | 4021 | 0.012 | 0.064 | 0 |
| Dynamo | 3604 | 1289 | 2119 | 0.358 | 0.868 | 656 |
| MultiTasker | 3780 | 719 | 2622 | 0.190 | 0.621 | 674 |
| Schemer | 4986 | 135 | 4170 | 0.027 | 0.165 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 2574 | 535 | 0.620 |
| Fungus (Dasher, LAUGHER, start 50) | 2510 | 29 | 0.061 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 2470 | 70 | 0.177 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 2460 | 831 | 0.767 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 2460 | 32 | 0.068 |
| Randall Boggs (Schemer, SCARER, start 20) | 2516 | 65 | 0.155 |
| Roz (MultiTasker, SCARER, start 100) | 2554 | 489 | 0.540 |
| Yeti (Dynamo, LAUGHER, start 100) | 2456 | 753 | 0.759 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1455 | 0.146 | 0.519 |
| LAUGHER | 1349 | 0.135 | 0.481 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1375 | 1429 | 0.138 | 0.490 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 5000 | 364 | 61 | 59 | 1836 | 2680 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 1204 | 493 | 16 | 695 | 262 | 0.969 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 656 | 148 | 147 | 361 | 159 | 0.502 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 190 | 89 | 321 | 130 | 0.681 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 1278 | 292 | 13 | 973 | 149 | 0.957 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 602 | 79 | 216 | 307 | 149 | 0.268 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 674 | 118 | 187 | 369 | 155 | 0.387 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 2488 | 103 | 32 | 2353 | 61 | 0.763 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 1198 | 12 | 390 | 796 | 192 | 0.030 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 1300 | 20 | 259 | 1021 | 118 | 0.072 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 10000 | 197.3 | 314.5 | 187.9 |
| turn20 | 10000 | 282.0 | 454.4 | 278.6 |
| turn30 | 9993 | 348.1 | 576.0 | 356.3 |
| turn40 | 9933 | 392.9 | 664.3 | 405.3 |
| turn50 | 9807 | 416.6 | 727.1 | 431.8 |
| turn60 | 9590 | 428.1 | 765.9 | 448.6 |
| turn80 | 9232 | 434.9 | 812.2 | 455.4 |
| turn100 | 8875 | 424.4 | 856.1 | 458.4 |
| turn125 | 8453 | 403.5 | 870.3 | 463.9 |
| turn150 | 8141 | 378.9 | 893.3 | 444.1 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 4970 | 74.7 | 1477.7 | 1308.4 | 0.0 | 0.0 | 0.0 | 84.8 | 262.5 | 15.1 | 13.5 | 0.0 | 3.7 | 11.0 | 12.8 | 0.0 | 0.0 | 24.5 | 23.7 | 5.2 | 2.3 |
| Dynamo | 4916 | 200.1 | 2357.0 | 1705.7 | 76.4 | 0.0 | 0.0 | 182.8 | 518.7 | 11.5 | 17.7 | 0.153 | 8.9 | 0.0 | 31.9 | 0.0 | 0.0 | 6.6 | 6.5 | 3.9 | 2.3 |
| MultiTasker | 5128 | 74.9 | 2875.0 | 1829.8 | 316.1 | 0.0 | 0.0 | 182.7 | 642.8 | 9.5 | 19.2 | 0.632 | 8.3 | 17.6 | 28.0 | 0.0 | 0.0 | 1.8 | 1.457 | 3.8 | 2.0 |
| Schemer | 4986 | 44.8 | 1375.8 | 1964.9 | 0.301 | 0.0 | 0.0 | 1002.1 | 350.5 | 11.6 | 23.3 | 0.001 | 12.5 | 0.0 | 44.2 | 0.0 | 0.0 | 10.1 | 9.9 | 5.2 | 2.4 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 2735 | 0.318 |
| energyTrailerWonFromTurn40 | 2704 | 0.287 |
| energyTrailerWonFromTurn60 | 2380 | 0.268 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 72621 | 0.0 | 51.8 | 0.585 |
| Contamination Code | 48536 | 0.0 | -51.3 | 0.488 |
| Mind Scramble | 73261 | 0.0 | 0.0 | 0.535 |
| Position Swap | 97445 | 0.0 | 33.9 | 0.589 |
| Small Snatcher | 73188 | 41.6 | 0.0 | 0.557 |
| Sneaky Thief | 48789 | 77.6 | 0.0 | 0.605 |
| Super Shield | 122289 | 0.0 | 0.0 | 0.563 |
| Total Confusion | 48852 | 0.0 | 0.0 | 0.530 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 7196
- longerThan150: 8135
- longestFinished: 778
- matchesWithThreeOrMoreUnderfundedFinishVisits: 7930
