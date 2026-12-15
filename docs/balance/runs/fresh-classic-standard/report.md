# Balance run · fresh-classic-standard

MATRIX design, STANDARD roster, 300 blocks (seeds 1000001–1000300), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
fresh-classic-standard | 5400 | 100.00 | 100.00 | 61 | 93 | 144 |  53.7  49.8  46.0  52.0 | 51.8 | 51.3 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 2593 | 48.0 |
| 100 | 5266 | 97.5 |
| 150 | 5400 | 100.0 |
| 200 | 5400 | 100.0 |
| 300 | 5400 | 100.0 |
| 500 | 5400 | 100.0 |
| 1000 | 5400 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 63.6 | 61 | 93 | 144 | 61 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1800 | 967 | 0 | 0.537 | 0.537 | 0 |
| Dynamo | 2400 | 1194 | 0 | 0.498 | 0.498 | 600 |
| MultiTasker | 2400 | 1103 | 0 | 0.460 | 0.460 | 600 |
| Schemer | 1800 | 936 | 0 | 0.520 | 0.520 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 1800 | 837 | 0.465 |
| Fungus (Dasher, LAUGHER, start 50) | 1068 | 579 | 0.542 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 876 | 464 | 0.530 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 1800 | 994 | 0.552 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 732 | 388 | 0.530 |
| Randall Boggs (Schemer, SCARER, start 20) | 924 | 472 | 0.511 |
| Roz (MultiTasker, SCARER, start 100) | 1800 | 866 | 0.481 |
| Yeti (Dynamo, LAUGHER, start 100) | 1800 | 800 | 0.444 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 2796 | 0.518 | 0.518 |
| LAUGHER | 2604 | 0.482 | 0.482 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 2772 | 2628 | 0.513 | 0.513 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 2700 | 1372 | 700 | 628 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 291 | 309 | 0 | 327 | 0.485 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 354 | 246 | 0 | 294 | 0.590 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 349 | 251 | 0 | 325 | 0.582 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 256 | 344 | 0 | 306 | 0.427 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 295 | 305 | 0 | 299 | 0.492 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 315 | 285 | 0 | 287 | 0.525 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 286 | 314 | 0 | 340 | 0.477 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 351 | 249 | 0 | 275 | 0.585 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 299 | 301 | 0 | 319 | 0.498 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 5400 | 430.5 | 434.4 | 426.5 |
| turn20 | 5399 | 735.7 | 746.3 | 725.0 |
| turn30 | 5387 | 1011.7 | 1042.4 | 981.0 |
| turn40 | 5249 | 1269.8 | 1331.8 | 1207.7 |
| turn50 | 4404 | 1432.6 | 1529.0 | 1336.3 |
| turn60 | 2945 | 1505.6 | 1633.3 | 1377.9 |
| turn80 | 842 | 1537.8 | 1714.8 | 1360.8 |
| turn100 | 150 | 1519.4 | 1748.7 | 1290.1 |
| turn125 | 15 | 1257.8 | 1743.3 | 772.4 |
| turn150 | 0 | – | – | – |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1800 | 70.3 | 756.5 | 82.4 | 683.1 | 1476.2 | 9.8 | 26.8 | 137.3 | 7.7 | 0.957 | 2.0 | 0.477 | 6.6 | 1.9 | 14.8 | 7.2 | 1.230 | 0.0 | 0.0 | 1.244 |
| Dynamo | 3600 | 200.0 | 1724.2 | 321.1 | 534.1 | 346.2 | 2.3 | 50.3 | 138.8 | 11.2 | 3.2 | 1.5 | 1.063 | 0.0 | 3.6 | 23.8 | 10.6 | 0.580 | 0.0 | 0.152 | 0.874 |
| MultiTasker | 3600 | 75.0 | 3071.7 | 306.2 | 797.6 | 33.4 | 0.223 | 49.0 | 169.6 | 11.1 | 3.1 | 2.3 | 1.070 | 5.8 | 3.6 | 24.0 | 9.9 | 0.104 | 0.0 | 0.145 | 0.541 |
| Schemer | 1800 | 44.3 | 1480.8 | 295.8 | 351.6 | 334.1 | 2.2 | 465.0 | 85.1 | 10.7 | 3.1 | 1.004 | 1.052 | 0.0 | 3.0 | 22.6 | 9.9 | 0.596 | 0.0 | 0.145 | 0.986 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 5389 | 0.485 |
| energyTrailerWonFromTurn40 | 5243 | 0.436 |
| energyTrailerWonFromTurn60 | 2941 | 0.356 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 4594 | 0.0 | 24.9 | 0.595 |
| Contamination Code | 2737 | 0.0 | -25.9 | 0.325 |
| Mind Scramble | 4339 | 0.0 | 0.0 | 0.441 |
| Position Swap | 5729 | 0.0 | 22.2 | 0.624 |
| Small Snatcher | 4294 | 91.5 | 0.0 | 0.455 |
| Sneaky Thief | 3192 | 179.4 | 0.0 | 0.479 |
| Super Shield | 7160 | 0.0 | 0.0 | 0.466 |
| Total Confusion | 2744 | 0.0 | 0.0 | 0.435 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 0
- longestFinished: 144
- matchesWithThreeOrMoreUnderfundedFinishVisits: 408
