# Balance run · ablate-original-classes

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=200, multitaskerGainBonus=200, multitaskerMoves=0/1/1/2/2/3, multitaskerBoostDuration=2, schemerGainBonus=10, schemerSteal=10, schemerStationSteal=10, dasherMoves=2/4/6/8/10/12, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=3}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
ablate-original-classes | 3600 | 97.14 | 100.00 | 64 | 131 | 291 |  80.1  75.0   7.6  43.2 | 51.7 | 50.5 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 1606 | 44.6 |
| 100 | 3086 | 85.7 |
| 150 | 3497 | 97.1 |
| 200 | 3570 | 99.2 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 72.1 | 64 | 131 | 291 | 64 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 961 | 0 | 0.801 | 0.801 | 0 |
| Dynamo | 1600 | 1200 | 0 | 0.750 | 0.750 | 400 |
| MultiTasker | 1600 | 121 | 0 | 0.076 | 0.076 | 400 |
| Schemer | 1200 | 518 | 0 | 0.432 | 0.432 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 129 | 0.215 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 145 | 0.242 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 251 | 0.804 |
| Fungus (Dasher, SCARER, start 50) | 312 | 256 | 0.821 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 130 | 0.442 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 130 | 0.442 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 367 | 0.612 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 393 | 0.655 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 229 | 0.795 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 225 | 0.781 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 120 | 0.392 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 138 | 0.451 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 114 | 0.190 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 133 | 0.222 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 397 | 0.662 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 443 | 0.738 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1863 | 0.518 | 0.518 |
| LAUGHER | 1737 | 0.483 | 0.483 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1817 | 1783 | 0.505 | 0.505 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 1281 | 268 | 251 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 117 | 83 | 0 | 107 | 0.585 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 190 | 10 | 0 | 100 | 0.950 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 174 | 26 | 0 | 104 | 0.870 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 80 | 120 | 0 | 96 | 0.400 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 105 | 95 | 0 | 101 | 0.525 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 127 | 73 | 0 | 101 | 0.635 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 185 | 15 | 0 | 103 | 0.925 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 186 | 14 | 0 | 100 | 0.930 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 153 | 47 | 0 | 103 | 0.765 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 9 | 191 | 0 | 103 | 0.045 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 11 | 189 | 0 | 97 | 0.055 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 13 | 187 | 0 | 95 | 0.065 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 111 | 89 | 0 | 103 | 0.555 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 111 | 89 | 0 | 99 | 0.555 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 23 | 177 | 0 | 97 | 0.115 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 31 | 169 | 0 | 101 | 0.155 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 63 | 137 | 0 | 105 | 0.315 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 174 | 26 | 0 | 102 | 0.870 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 353.9 | 393.1 | 314.7 |
| turn20 | 3600 | 546.2 | 649.3 | 443.1 |
| turn30 | 3598 | 712.4 | 888.9 | 535.9 |
| turn40 | 3459 | 885.5 | 1135.0 | 636.0 |
| turn50 | 2805 | 949.7 | 1248.1 | 651.4 |
| turn60 | 2077 | 928.7 | 1240.9 | 616.5 |
| turn80 | 1058 | 817.2 | 1121.2 | 513.1 |
| turn100 | 538 | 668.9 | 961.9 | 375.9 |
| turn125 | 217 | 508.5 | 721.9 | 295.2 |
| turn150 | 107 | 445.2 | 662.8 | 227.7 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 822.1 | 142.2 | 0.583 | 1024.9 | 6.8 | 27.4 | 45.7 | 8.0 | 1.443 | 0.002 | 0.543 | 1.391 | 1.8 | 15.7 | 7.1 | 1.168 | 0.0 | 0.0 | 1.474 |
| Dynamo | 2400 | 200.0 | 2358.7 | 366.2 | 710.1 | 189.3 | 1.262 | 51.7 | 150.2 | 11.4 | 3.6 | 2.0 | 1.095 | 0.0 | 3.8 | 24.7 | 11.1 | 0.407 | 0.0 | 0.170 | 0.848 |
| MultiTasker | 2400 | 75.0 | 3142.5 | 307.7 | 2759.0 | 509.9 | 3.4 | 51.7 | 58.6 | 10.4 | 3.6 | 7.9 | 1.291 | 15.4 | 4.1 | 23.5 | 9.7 | 0.453 | 0.0 | 0.297 | 0.880 |
| Schemer | 1200 | 44.5 | 1187.5 | 296.5 | 12.8 | 419.4 | 2.8 | 120.2 | 69.8 | 10.5 | 3.0 | 0.037 | 1.007 | 0.0 | 3.5 | 22.6 | 10.0 | 0.653 | 0.0 | 0.140 | 1.063 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3580 | 0.324 |
| energyTrailerWonFromTurn40 | 3448 | 0.239 |
| energyTrailerWonFromTurn60 | 2065 | 0.238 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3298 | 0.0 | 24.9 | 0.538 |
| Contamination Code | 2016 | 0.0 | -26.0 | 0.406 |
| Mind Scramble | 3065 | 0.0 | 0.0 | 0.480 |
| Position Swap | 4096 | 0.0 | 26.5 | 0.584 |
| Small Snatcher | 3316 | 87.2 | 0.0 | 0.453 |
| Sneaky Thief | 2362 | 165.5 | 0.0 | 0.510 |
| Super Shield | 4964 | 0.0 | 0.0 | 0.479 |
| Total Confusion | 2144 | 0.0 | 0.0 | 0.458 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 103
- longestFinished: 291
- matchesWithThreeOrMoreUnderfundedFinishVisits: 269
