# Balance run · ablate-no-setback

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=0, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
ablate-no-setback | 3600 | 99.44 | 100.00 | 63 | 111 | 204 |  50.8  53.6  46.3  49.3 | 50.2 | 52.4 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 1552 | 43.1 |
| 100 | 3297 | 91.6 |
| 150 | 3580 | 99.4 |
| 200 | 3599 | 100.0 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 68.2 | 63 | 111 | 204 | 63 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 610 | 0 | 0.508 | 0.508 | 0 |
| Dynamo | 1600 | 858 | 0 | 0.536 | 0.536 | 400 |
| MultiTasker | 1600 | 740 | 0 | 0.463 | 0.463 | 400 |
| Schemer | 1200 | 592 | 0 | 0.493 | 0.493 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 307 | 0.512 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 298 | 0.497 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 166 | 0.532 |
| Fungus (Dasher, SCARER, start 50) | 312 | 156 | 0.500 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 165 | 0.561 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 152 | 0.517 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 318 | 0.530 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 337 | 0.562 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 141 | 0.490 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 147 | 0.510 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 135 | 0.441 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 140 | 0.458 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 269 | 0.448 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 266 | 0.443 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 291 | 0.485 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 312 | 0.520 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1808 | 0.502 | 0.502 |
| LAUGHER | 1792 | 0.498 | 0.498 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1886 | 1714 | 0.524 | 0.524 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 958 | 464 | 378 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 101 | 99 | 0 | 97 | 0.505 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 106 | 94 | 0 | 104 | 0.530 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 96 | 104 | 0 | 100 | 0.480 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 106 | 94 | 0 | 108 | 0.530 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 93 | 107 | 0 | 89 | 0.465 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 109 | 91 | 0 | 111 | 0.545 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 109 | 91 | 0 | 111 | 0.545 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 122 | 78 | 0 | 116 | 0.610 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 110 | 90 | 0 | 108 | 0.550 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 88 | 112 | 0 | 110 | 0.440 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 88 | 112 | 0 | 102 | 0.440 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 86 | 114 | 0 | 104 | 0.430 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 116 | 84 | 0 | 108 | 0.580 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 92 | 108 | 0 | 98 | 0.460 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 94 | 106 | 0 | 108 | 0.470 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 99 | 101 | 0 | 105 | 0.495 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 114 | 86 | 0 | 102 | 0.570 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 79 | 121 | 0 | 105 | 0.395 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 424.2 | 427.2 | 421.1 |
| turn20 | 3600 | 709.0 | 718.0 | 700.0 |
| turn30 | 3588 | 980.7 | 1002.0 | 959.5 |
| turn40 | 3508 | 1232.8 | 1279.6 | 1185.9 |
| turn50 | 3041 | 1383.9 | 1472.7 | 1295.1 |
| turn60 | 2136 | 1451.4 | 1561.2 | 1341.6 |
| turn80 | 827 | 1535.9 | 1644.0 | 1427.8 |
| turn100 | 317 | 1622.5 | 1712.8 | 1532.1 |
| turn125 | 85 | 1694.1 | 1790.8 | 1597.3 |
| turn150 | 21 | 1674.9 | 1755.6 | 1594.2 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 824.3 | 111.6 | 816.4 | 1496.6 | 10.0 | 29.6 | 152.5 | 8.0 | 1.296 | 2.3 | 0.683 | 8.4 | 1.9 | 16.9 | 7.9 | 1.215 | 0.0 | 0.0 | 1.152 |
| Dynamo | 2400 | 200.0 | 1803.0 | 347.4 | 491.6 | 326.9 | 2.2 | 59.3 | 156.8 | 11.7 | 3.4 | 1.405 | 1.189 | 0.0 | 4.1 | 26.0 | 11.4 | 0.543 | 0.0 | 0.170 | 0.914 |
| MultiTasker | 2400 | 75.0 | 3142.4 | 319.0 | 838.7 | 41.9 | 0.279 | 55.6 | 202.8 | 11.3 | 3.2 | 2.4 | 1.194 | 6.3 | 4.0 | 25.2 | 10.5 | 0.117 | 0.0 | 0.162 | 0.567 |
| Schemer | 1200 | 44.5 | 1466.4 | 306.8 | 410.7 | 322.5 | 2.2 | 530.4 | 83.4 | 11.0 | 3.1 | 1.173 | 1.122 | 0.0 | 3.9 | 24.6 | 10.8 | 0.553 | 0.0 | 0.158 | 0.973 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3596 | 0.483 |
| energyTrailerWonFromTurn40 | 3505 | 0.450 |
| energyTrailerWonFromTurn60 | 2134 | 0.387 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3400 | 0.0 | 48.9 | 0.582 |
| Contamination Code | 2034 | 0.0 | -49.9 | 0.376 |
| Mind Scramble | 3199 | 0.0 | 0.0 | 0.459 |
| Position Swap | 4371 | 0.0 | 34.7 | 0.639 |
| Small Snatcher | 3485 | 92.0 | 0.0 | 0.450 |
| Sneaky Thief | 2472 | 179.8 | 0.0 | 0.474 |
| Super Shield | 5227 | 0.0 | 0.0 | 0.459 |
| Total Confusion | 2237 | 0.0 | 0.0 | 0.439 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 20
- longestFinished: 204
- matchesWithThreeOrMoreUnderfundedFinishVisits: 251
