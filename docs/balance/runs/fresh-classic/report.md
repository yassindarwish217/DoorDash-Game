# Balance run · fresh-classic

MATRIX design, BOTH roster, 300 blocks (seeds 1000001–1000300), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
fresh-classic | 10800 | 99.99 | 100.00 | 62 | 94 | 184 |  54.1  50.4  46.9  49.5 | 51.9 | 51.3 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 5099 | 47.2 |
| 100 | 10516 | 97.4 |
| 150 | 10799 | 100.0 |
| 200 | 10800 | 100.0 |
| 300 | 10800 | 100.0 |
| 500 | 10800 | 100.0 |
| 1000 | 10800 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 63.8 | 62 | 94 | 184 | 62 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 3600 | 1948 | 0 | 0.541 | 0.541 | 0 |
| Dynamo | 4800 | 2421 | 0 | 0.504 | 0.504 | 1200 |
| MultiTasker | 4800 | 2249 | 0 | 0.469 | 0.469 | 1200 |
| Schemer | 3600 | 1782 | 0 | 0.495 | 0.495 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 1800 | 837 | 0.465 |
| Celia Mae (MultiTasker, SCARER, start 50) | 1800 | 919 | 0.511 |
| Fungus (Dasher, LAUGHER, start 50) | 1068 | 579 | 0.542 |
| Fungus (Dasher, SCARER, start 50) | 1068 | 596 | 0.558 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 876 | 427 | 0.487 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 876 | 464 | 0.530 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 1800 | 918 | 0.510 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 1800 | 994 | 0.552 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 732 | 388 | 0.530 |
| Mike Wazowski (Dasher, SCARER, start 100) | 732 | 385 | 0.526 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 924 | 419 | 0.453 |
| Randall Boggs (Schemer, SCARER, start 20) | 924 | 472 | 0.511 |
| Roz (MultiTasker, LAUGHER, start 100) | 1800 | 827 | 0.459 |
| Roz (MultiTasker, SCARER, start 100) | 1800 | 866 | 0.481 |
| Yeti (Dynamo, LAUGHER, start 100) | 1800 | 800 | 0.444 |
| Yeti (Dynamo, SCARER, start 100) | 1800 | 909 | 0.505 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 5605 | 0.519 | 0.519 |
| LAUGHER | 5195 | 0.481 | 0.481 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 5539 | 5261 | 0.513 | 0.513 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 5400 | 2731 | 1404 | 1265 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 309 | 291 | 0 | 293 | 0.515 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 334 | 266 | 0 | 306 | 0.557 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 338 | 262 | 0 | 322 | 0.563 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 291 | 309 | 0 | 327 | 0.485 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 293 | 307 | 0 | 305 | 0.488 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 354 | 246 | 0 | 294 | 0.590 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 323 | 277 | 0 | 317 | 0.538 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 349 | 251 | 0 | 325 | 0.582 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 293 | 307 | 0 | 317 | 0.488 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 256 | 344 | 0 | 306 | 0.427 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 280 | 320 | 0 | 304 | 0.467 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 295 | 305 | 0 | 299 | 0.492 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 316 | 284 | 0 | 304 | 0.527 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 315 | 285 | 0 | 287 | 0.525 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 323 | 277 | 0 | 299 | 0.538 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 286 | 314 | 0 | 340 | 0.477 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 351 | 249 | 0 | 275 | 0.585 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 299 | 301 | 0 | 319 | 0.498 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 10800 | 428.1 | 429.1 | 427.1 |
| turn20 | 10799 | 727.3 | 734.6 | 720.0 |
| turn30 | 10772 | 998.3 | 1023.0 | 973.6 |
| turn40 | 10504 | 1257.9 | 1312.2 | 1203.7 |
| turn50 | 8863 | 1423.0 | 1515.1 | 1331.0 |
| turn60 | 5984 | 1492.4 | 1623.9 | 1361.0 |
| turn80 | 1699 | 1532.5 | 1705.6 | 1359.4 |
| turn100 | 319 | 1500.4 | 1747.0 | 1253.9 |
| turn125 | 29 | 1287.0 | 1743.5 | 830.6 |
| turn150 | 1 | 1228.5 | 1485.0 | 972.0 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 3600 | 70.3 | 750.7 | 110.6 | 721.8 | 1552.6 | 10.4 | 23.2 | 145.3 | 7.3 | 1.293 | 2.1 | 0.537 | 7.0 | 1.6 | 14.5 | 6.9 | 1.259 | 0.0 | 0.0 | 1.149 |
| Dynamo | 7200 | 200.0 | 1722.0 | 327.4 | 529.6 | 357.6 | 2.4 | 50.4 | 138.5 | 11.2 | 3.2 | 1.5 | 1.038 | 0.0 | 3.6 | 23.9 | 10.6 | 0.594 | 0.0 | 0.153 | 0.888 |
| MultiTasker | 7200 | 75.0 | 3056.7 | 307.3 | 791.4 | 42.2 | 0.281 | 49.7 | 178.2 | 11.0 | 3.1 | 2.3 | 1.049 | 5.8 | 3.6 | 23.9 | 9.9 | 0.125 | 0.0 | 0.151 | 0.525 |
| Schemer | 3600 | 44.3 | 1419.4 | 289.8 | 380.5 | 349.9 | 2.3 | 471.3 | 74.1 | 10.7 | 2.9 | 1.087 | 0.963 | 0.0 | 3.4 | 22.6 | 10.0 | 0.608 | 0.0 | 0.139 | 1.021 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 10781 | 0.490 |
| energyTrailerWonFromTurn40 | 10492 | 0.444 |
| energyTrailerWonFromTurn60 | 5973 | 0.350 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 9279 | 0.0 | 24.9 | 0.577 |
| Contamination Code | 5549 | 0.0 | -25.9 | 0.342 |
| Mind Scramble | 8755 | 0.0 | 0.0 | 0.442 |
| Position Swap | 11555 | 0.0 | 23.4 | 0.632 |
| Small Snatcher | 8757 | 91.4 | 0.0 | 0.454 |
| Sneaky Thief | 6443 | 179.0 | 0.0 | 0.480 |
| Super Shield | 14441 | 0.0 | 0.0 | 0.465 |
| Total Confusion | 5571 | 0.0 | 0.0 | 0.432 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 1
- longestFinished: 184
- matchesWithThreeOrMoreUnderfundedFinishVisits: 928
