# Balance run · ablate-recharge-sweep finishRecharge=200

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=finishRecharge=200, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=200, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
ablate-recharge-sweep finishRecharge=200 | 3600 | 99.94 | 100.00 | 60 | 93 | 160 |  66.4  50.1  42.2  43.8 | 51.9 | 51.6 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 1876 | 52.1 |
| 100 | 3506 | 97.4 |
| 150 | 3598 | 99.9 |
| 200 | 3600 | 100.0 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 61.9 | 60 | 93 | 160 | 60 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 797 | 0 | 0.664 | 0.664 | 0 |
| Dynamo | 1600 | 802 | 0 | 0.501 | 0.501 | 400 |
| MultiTasker | 1600 | 675 | 0 | 0.422 | 0.422 | 400 |
| Schemer | 1200 | 526 | 0 | 0.438 | 0.438 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 275 | 0.458 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 299 | 0.498 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 211 | 0.676 |
| Fungus (Dasher, SCARER, start 50) | 312 | 222 | 0.712 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 132 | 0.449 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 128 | 0.435 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 285 | 0.475 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 312 | 0.520 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 184 | 0.639 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 180 | 0.625 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 122 | 0.399 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 144 | 0.471 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 239 | 0.398 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 262 | 0.437 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 284 | 0.473 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 321 | 0.535 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1868 | 0.519 | 0.519 |
| LAUGHER | 1732 | 0.481 | 0.481 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1856 | 1744 | 0.516 | 0.516 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 946 | 455 | 399 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 127 | 73 | 0 | 95 | 0.635 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 139 | 61 | 0 | 99 | 0.695 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 136 | 64 | 0 | 102 | 0.680 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 77 | 123 | 0 | 105 | 0.385 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 101 | 99 | 0 | 105 | 0.505 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 118 | 82 | 0 | 96 | 0.590 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 114 | 86 | 0 | 106 | 0.570 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 117 | 83 | 0 | 109 | 0.585 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 106 | 94 | 0 | 112 | 0.530 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 68 | 132 | 0 | 104 | 0.340 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 87 | 113 | 0 | 107 | 0.435 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 84 | 116 | 0 | 104 | 0.420 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 108 | 92 | 0 | 110 | 0.540 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 110 | 90 | 0 | 96 | 0.550 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 104 | 96 | 0 | 102 | 0.520 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 60 | 140 | 0 | 110 | 0.300 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 114 | 86 | 0 | 92 | 0.570 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 98 | 102 | 0 | 102 | 0.490 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 424.8 | 411.8 | 437.8 |
| turn20 | 3600 | 710.9 | 689.5 | 732.3 |
| turn30 | 3588 | 996.2 | 984.5 | 1008.0 |
| turn40 | 3430 | 1260.7 | 1290.4 | 1231.0 |
| turn50 | 2718 | 1410.4 | 1486.0 | 1334.8 |
| turn60 | 1802 | 1498.2 | 1607.1 | 1389.3 |
| turn80 | 516 | 1551.6 | 1684.5 | 1418.8 |
| turn100 | 105 | 1486.7 | 1700.4 | 1273.0 |
| turn125 | 14 | 1278.2 | 1541.8 | 1014.6 |
| turn150 | 2 | 1288.0 | 1404.5 | 1171.5 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 753.3 | 111.9 | 701.2 | 1604.5 | 8.0 | 24.4 | 100.4 | 7.3 | 1.308 | 2.0 | 0.541 | 7.0 | 1.6 | 14.6 | 7.0 | 1.204 | 0.0 | 0.0 | 1.257 |
| Dynamo | 2400 | 200.0 | 1705.7 | 338.3 | 543.2 | 389.6 | 1.9 | 53.1 | 121.4 | 11.0 | 3.4 | 1.6 | 1.039 | 0.0 | 3.6 | 23.6 | 10.5 | 0.566 | 0.0 | 0.185 | 0.893 |
| MultiTasker | 2400 | 75.0 | 3019.0 | 310.0 | 750.2 | 42.3 | 0.212 | 48.7 | 184.0 | 10.9 | 3.1 | 2.1 | 1.030 | 5.6 | 3.5 | 23.4 | 9.7 | 0.117 | 0.0 | 0.174 | 0.504 |
| Schemer | 1200 | 44.5 | 1367.7 | 290.5 | 165.1 | 293.8 | 1.469 | 336.8 | 71.7 | 10.3 | 3.0 | 0.472 | 0.942 | 0.0 | 3.3 | 21.7 | 9.7 | 0.503 | 0.0 | 0.164 | 1.030 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3597 | 0.526 |
| energyTrailerWonFromTurn40 | 3428 | 0.463 |
| energyTrailerWonFromTurn60 | 1801 | 0.376 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3088 | 0.0 | 24.7 | 0.565 |
| Contamination Code | 1814 | 0.0 | -25.8 | 0.331 |
| Mind Scramble | 2778 | 0.0 | 0.0 | 0.441 |
| Position Swap | 3783 | 0.0 | 22.9 | 0.643 |
| Small Snatcher | 3000 | 92.2 | 0.0 | 0.431 |
| Sneaky Thief | 2144 | 181.8 | 0.0 | 0.458 |
| Super Shield | 4496 | 0.0 | 0.0 | 0.449 |
| Total Confusion | 1956 | 0.0 | 0.0 | 0.426 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 2
- longestFinished: 160
- matchesWithThreeOrMoreUnderfundedFinishVisits: 233
