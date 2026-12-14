# Balance run · training-classic

MATRIX design, BOTH roster, 300 blocks (seeds 1–300), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
training-classic | 10800 | 99.97 | 100.00 | 60 | 94 | 185 |  51.2  50.0  47.9  51.6 | 51.9 | 50.5 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 5412 | 50.1 |
| 100 | 10498 | 97.2 |
| 150 | 10797 | 100.0 |
| 200 | 10800 | 100.0 |
| 300 | 10800 | 100.0 |
| 500 | 10800 | 100.0 |
| 1000 | 10800 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 63.1 | 60 | 94 | 185 | 60 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 3600 | 1845 | 0 | 0.513 | 0.513 | 0 |
| Dynamo | 4800 | 2399 | 0 | 0.500 | 0.500 | 1200 |
| MultiTasker | 4800 | 2300 | 0 | 0.479 | 0.479 | 1200 |
| Schemer | 3600 | 1856 | 0 | 0.516 | 0.516 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 1800 | 847 | 0.471 |
| Celia Mae (MultiTasker, SCARER, start 50) | 1800 | 926 | 0.514 |
| Fungus (Dasher, LAUGHER, start 50) | 894 | 447 | 0.500 |
| Fungus (Dasher, SCARER, start 50) | 894 | 446 | 0.499 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 882 | 446 | 0.506 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 882 | 493 | 0.559 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 1800 | 906 | 0.503 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 1800 | 974 | 0.541 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 906 | 480 | 0.530 |
| Mike Wazowski (Dasher, SCARER, start 100) | 906 | 472 | 0.521 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 918 | 459 | 0.500 |
| Randall Boggs (Schemer, SCARER, start 20) | 918 | 458 | 0.499 |
| Roz (MultiTasker, LAUGHER, start 100) | 1800 | 820 | 0.456 |
| Roz (MultiTasker, SCARER, start 100) | 1800 | 907 | 0.504 |
| Yeti (Dynamo, LAUGHER, start 100) | 1800 | 794 | 0.441 |
| Yeti (Dynamo, SCARER, start 100) | 1800 | 925 | 0.514 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 5601 | 0.519 | 0.519 |
| LAUGHER | 5199 | 0.481 | 0.481 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 5455 | 5345 | 0.505 | 0.505 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 5400 | 2795 | 1330 | 1275 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 304 | 296 | 0 | 288 | 0.507 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 328 | 272 | 0 | 308 | 0.547 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 286 | 314 | 0 | 288 | 0.477 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 299 | 301 | 0 | 307 | 0.498 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 292 | 308 | 0 | 298 | 0.487 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 338 | 262 | 0 | 296 | 0.563 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 334 | 266 | 0 | 308 | 0.557 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 337 | 263 | 0 | 323 | 0.562 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 299 | 301 | 0 | 315 | 0.498 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 269 | 331 | 0 | 305 | 0.448 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 298 | 302 | 0 | 300 | 0.497 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 330 | 270 | 0 | 298 | 0.550 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 318 | 282 | 0 | 312 | 0.530 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 308 | 292 | 0 | 292 | 0.513 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 310 | 290 | 0 | 302 | 0.517 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 305 | 295 | 0 | 317 | 0.508 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 338 | 262 | 0 | 284 | 0.563 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 308 | 292 | 0 | 314 | 0.513 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 10800 | 430.0 | 435.8 | 424.1 |
| turn20 | 10800 | 727.4 | 738.6 | 716.2 |
| turn30 | 10783 | 1000.5 | 1033.5 | 967.6 |
| turn40 | 10518 | 1260.3 | 1324.3 | 1196.3 |
| turn50 | 8696 | 1424.9 | 1524.7 | 1325.0 |
| turn60 | 5685 | 1492.4 | 1630.9 | 1354.0 |
| turn80 | 1568 | 1534.0 | 1687.9 | 1380.0 |
| turn100 | 327 | 1493.4 | 1680.4 | 1306.3 |
| turn125 | 33 | 1457.6 | 1576.8 | 1338.3 |
| turn150 | 3 | 1405.0 | 944.0 | 1866.0 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 3600 | 75.2 | 753.2 | 112.0 | 725.8 | 1485.8 | 9.9 | 21.3 | 130.1 | 7.3 | 1.304 | 2.1 | 0.519 | 7.1 | 1.6 | 14.5 | 7.0 | 1.250 | 0.0 | 0.0 | 1.105 |
| Dynamo | 7200 | 200.0 | 1698.7 | 320.6 | 529.4 | 366.8 | 2.4 | 46.5 | 129.9 | 11.0 | 3.2 | 1.5 | 0.975 | 0.0 | 3.6 | 23.6 | 10.5 | 0.610 | 0.0 | 0.132 | 0.878 |
| MultiTasker | 7200 | 75.0 | 3033.9 | 302.6 | 784.0 | 45.5 | 0.304 | 46.9 | 159.8 | 10.9 | 3.0 | 2.2 | 1.051 | 5.7 | 3.6 | 23.9 | 9.9 | 0.133 | 0.0 | 0.135 | 0.507 |
| Schemer | 3600 | 44.5 | 1404.6 | 282.2 | 350.6 | 376.4 | 2.5 | 442.0 | 69.7 | 10.6 | 2.9 | 1.002 | 0.913 | 0.0 | 3.4 | 22.6 | 10.0 | 0.648 | 0.0 | 0.116 | 1.000 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 10784 | 0.483 |
| energyTrailerWonFromTurn40 | 10508 | 0.437 |
| energyTrailerWonFromTurn60 | 5680 | 0.354 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 8223 | 0.0 | 25.5 | 0.588 |
| Contamination Code | 6137 | 0.0 | -25.5 | 0.349 |
| Mind Scramble | 8344 | 0.0 | 0.0 | 0.444 |
| Position Swap | 12405 | 0.0 | 23.5 | 0.626 |
| Small Snatcher | 8747 | 90.9 | 0.0 | 0.467 |
| Sneaky Thief | 5795 | 178.3 | 0.0 | 0.480 |
| Super Shield | 14067 | 0.0 | 0.0 | 0.454 |
| Total Confusion | 6232 | 0.0 | 0.0 | 0.443 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 3
- longestFinished: 185
- matchesWithThreeOrMoreUnderfundedFinishVisits: 978
