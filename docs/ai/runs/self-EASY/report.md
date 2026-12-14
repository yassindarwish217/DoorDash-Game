# Balance run · self-EASY

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy EASY on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
self-EASY | 3600 | 96.53 | 100.00 | 79 | 141 | 238 |  76.3  43.3  40.1  45.9 | 48.5 | 51.4 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 736 | 20.4 |
| 100 | 2707 | 75.2 |
| 150 | 3475 | 96.5 |
| 200 | 3589 | 99.7 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 84.7 | 79 | 141 | 238 | 79 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 915 | 0 | 0.763 | 0.763 | 0 |
| Dynamo | 1600 | 693 | 0 | 0.433 | 0.433 | 400 |
| MultiTasker | 1600 | 641 | 0 | 0.401 | 0.401 | 400 |
| Schemer | 1200 | 551 | 0 | 0.459 | 0.459 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 291 | 0.485 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 273 | 0.455 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 248 | 0.795 |
| Fungus (Dasher, SCARER, start 50) | 312 | 242 | 0.776 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 138 | 0.469 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 127 | 0.432 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 256 | 0.427 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 249 | 0.415 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 217 | 0.753 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 208 | 0.722 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 154 | 0.503 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 132 | 0.431 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 245 | 0.408 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 232 | 0.387 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 304 | 0.507 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 284 | 0.473 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1747 | 0.485 | 0.485 |
| LAUGHER | 1853 | 0.515 | 0.515 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1851 | 1749 | 0.514 | 0.514 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 961 | 445 | 394 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 153 | 47 | 0 | 93 | 0.765 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 155 | 45 | 0 | 95 | 0.775 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 142 | 58 | 0 | 106 | 0.710 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 35 | 165 | 0 | 103 | 0.175 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 99 | 101 | 0 | 99 | 0.495 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 109 | 91 | 0 | 103 | 0.545 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 102 | 98 | 0 | 110 | 0.510 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 105 | 95 | 0 | 91 | 0.525 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 83 | 117 | 0 | 105 | 0.415 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 51 | 149 | 0 | 103 | 0.255 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 92 | 108 | 0 | 112 | 0.460 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 89 | 111 | 0 | 105 | 0.445 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 98 | 102 | 0 | 102 | 0.490 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 92 | 108 | 0 | 102 | 0.460 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 83 | 117 | 0 | 101 | 0.415 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 49 | 151 | 0 | 113 | 0.245 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 98 | 102 | 0 | 104 | 0.490 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 112 | 88 | 0 | 104 | 0.560 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 352.3 | 337.3 | 367.3 |
| turn20 | 3600 | 517.8 | 503.3 | 532.3 |
| turn30 | 3600 | 629.8 | 622.1 | 637.5 |
| turn40 | 3577 | 716.0 | 735.7 | 696.4 |
| turn50 | 3400 | 800.6 | 867.8 | 733.4 |
| turn60 | 2912 | 842.0 | 934.9 | 749.1 |
| turn80 | 1786 | 837.1 | 956.2 | 718.0 |
| turn100 | 916 | 810.4 | 955.0 | 665.8 |
| turn125 | 365 | 758.2 | 928.1 | 588.2 |
| turn150 | 133 | 738.7 | 895.3 | 582.0 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 861.2 | 269.5 | 256.4 | 1389.9 | 9.3 | 30.3 | 154.0 | 8.4 | 2.8 | 0.733 | 0.654 | 4.2 | 2.1 | 19.9 | 9.4 | 1.171 | 0.0 | 0.0 | 0.923 |
| Dynamo | 2400 | 200.0 | 1774.5 | 559.5 | 776.0 | 760.3 | 5.1 | 58.5 | 190.0 | 11.5 | 5.7 | 2.2 | 1.085 | 0.0 | 4.2 | 30.8 | 12.1 | 0.788 | 0.0 | 0.220 | 1.125 |
| MultiTasker | 2400 | 75.0 | 3147.1 | 551.9 | 1261.3 | 303.7 | 2.0 | 56.8 | 343.0 | 11.3 | 5.6 | 3.6 | 1.138 | 8.6 | 4.1 | 31.7 | 11.5 | 0.454 | 0.0 | 0.189 | 1.196 |
| Schemer | 1200 | 44.5 | 1431.8 | 514.6 | 808.2 | 584.5 | 3.9 | 710.8 | 113.0 | 10.8 | 5.3 | 2.3 | 1.040 | 0.0 | 3.8 | 28.4 | 11.1 | 0.694 | 0.0 | 0.177 | 0.933 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3585 | 0.529 |
| energyTrailerWonFromTurn40 | 3570 | 0.475 |
| energyTrailerWonFromTurn60 | 2909 | 0.384 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3526 | 0.0 | 25.1 | 0.563 |
| Contamination Code | 2202 | 0.0 | -26.4 | 0.385 |
| Mind Scramble | 3221 | 0.0 | 0.0 | 0.440 |
| Position Swap | 4514 | 0.0 | 22.5 | 0.590 |
| Small Snatcher | 3536 | 88.2 | 0.0 | 0.465 |
| Sneaky Thief | 2481 | 176.8 | 0.0 | 0.449 |
| Super Shield | 5219 | 0.0 | 0.0 | 0.467 |
| Total Confusion | 2259 | 0.0 | 0.0 | 0.443 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 125
- longestFinished: 238
- matchesWithThreeOrMoreUnderfundedFinishVisits: 361
