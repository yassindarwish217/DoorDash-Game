# Balance run · versus-HARD-MEDIUM

SAMPLED design, STANDARD roster, 500 blocks (seeds 1000001–1000500), HARD against MEDIUM on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (HARD seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2000 | 2000 | 1114 | 0.557 | 0.535 | 0.579 |
| team SCARER | 1000 | 1000 | 499 | 0.499 | 0.468 | 0.530 |
| class MultiTasker | 494 | 494 | 265 | 0.536 | 0.492 | 0.580 |
| moving first | 1000 | 1000 | 563 | 0.563 | 0.532 | 0.593 |
| moving second | 1000 | 1000 | 551 | 0.551 | 0.520 | 0.582 |
| team LAUGHER | 1000 | 1000 | 615 | 0.615 | 0.584 | 0.645 |
| class Dynamo | 508 | 508 | 277 | 0.545 | 0.502 | 0.588 |
| class Dasher | 494 | 494 | 326 | 0.660 | 0.617 | 0.700 |
| class Schemer | 504 | 504 | 246 | 0.488 | 0.445 | 0.532 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 322 | 470 | 208 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
versus-HARD-MEDIUM | 2000 | 97.70 | 100.00 | 66 | 121 | 254 |  61.6  49.0  44.3  43.4 | 44.2 | 50.6 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 719 | 36.0 |
| 100 | 1800 | 90.0 |
| 150 | 1954 | 97.7 |
| 200 | 1995 | 99.8 |
| 300 | 2000 | 100.0 |
| 500 | 2000 | 100.0 |
| 1000 | 2000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 72.2 | 66 | 121 | 254 | 66 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 609 | 0 | 0.616 | 0.616 | 0 |
| Dynamo | 712 | 349 | 0 | 0.490 | 0.490 | 152 |
| MultiTasker | 724 | 321 | 0 | 0.443 | 0.443 | 132 |
| Schemer | 1008 | 437 | 0 | 0.434 | 0.434 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 516 | 257 | 0.498 |
| Fungus (Dasher, LAUGHER, start 50) | 584 | 359 | 0.615 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 492 | 232 | 0.472 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 520 | 251 | 0.483 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 404 | 250 | 0.619 |
| Randall Boggs (Schemer, SCARER, start 20) | 516 | 205 | 0.397 |
| Roz (MultiTasker, SCARER, start 100) | 472 | 196 | 0.415 |
| Yeti (Dynamo, LAUGHER, start 100) | 496 | 250 | 0.504 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 884 | 0.442 | 0.442 |
| LAUGHER | 1116 | 0.558 | 0.558 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1012 | 988 | 0.506 | 0.506 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1000 | 530 | 241 | 229 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 106 | 130 | 0 | 130 | 0.449 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 152 | 77 | 75 | 0 | 71 | 0.507 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 68 | 64 | 0 | 64 | 0.515 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 77 | 159 | 0 | 113 | 0.326 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 104 | 50 | 54 | 0 | 58 | 0.481 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 69 | 63 | 0 | 67 | 0.523 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 516 | 196 | 320 | 0 | 276 | 0.380 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 240 | 119 | 121 | 0 | 125 | 0.496 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 252 | 122 | 130 | 0 | 108 | 0.484 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2000 | 224.7 | 227.4 | 221.9 |
| turn20 | 2000 | 352.3 | 360.7 | 344.0 |
| turn30 | 2000 | 520.6 | 568.8 | 472.3 |
| turn40 | 1986 | 765.8 | 882.4 | 649.1 |
| turn50 | 1781 | 984.6 | 1166.7 | 802.5 |
| turn60 | 1306 | 1097.2 | 1329.1 | 865.4 |
| turn80 | 529 | 1153.2 | 1472.8 | 833.7 |
| turn100 | 216 | 1100.2 | 1484.6 | 715.7 |
| turn125 | 93 | 1139.2 | 1466.6 | 811.8 |
| turn150 | 47 | 1056.6 | 1431.0 | 682.3 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 70.4 | 667.3 | 143.9 | 340.8 | 1645.1 | 11.0 | 30.4 | 296.2 | 6.8 | 1.6 | 0.974 | 0.941 | 5.3 | 2.7 | 16.6 | 7.6 | 1.461 | 0.0 | 0.0 | 0.892 |
| Dynamo | 1016 | 202.4 | 1363.2 | 403.7 | 1024.5 | 1200.4 | 8.0 | 56.3 | 256.2 | 8.9 | 4.1 | 2.9 | 1.424 | 0.0 | 4.4 | 24.2 | 9.7 | 1.121 | 0.0 | 0.097 | 1.334 |
| MultiTasker | 988 | 73.9 | 2179.2 | 441.0 | 803.4 | 615.0 | 4.1 | 53.1 | 197.4 | 7.9 | 4.8 | 2.3 | 0.943 | 5.5 | 4.5 | 25.4 | 7.6 | 0.706 | 0.0 | 0.131 | 1.240 |
| Schemer | 1008 | 44.4 | 1109.9 | 353.4 | 1068.4 | 821.6 | 5.5 | 940.7 | 71.9 | 8.0 | 3.8 | 3.1 | 1.347 | 0.0 | 4.3 | 22.9 | 9.6 | 0.922 | 0.0 | 0.119 | 0.926 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 1985 | 0.486 |
| energyTrailerWonFromTurn40 | 1982 | 0.324 |
| energyTrailerWonFromTurn60 | 1303 | 0.186 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 1989 | 0.0 | 27.0 | 0.527 |
| Contamination Code | 1290 | 0.0 | -26.5 | 0.329 |
| Mind Scramble | 2017 | 0.0 | 0.0 | 0.402 |
| Position Swap | 2707 | 0.0 | 28.4 | 0.565 |
| Small Snatcher | 1892 | 86.4 | 0.0 | 0.387 |
| Sneaky Thief | 1400 | 165.3 | 0.0 | 0.423 |
| Super Shield | 3300 | 0.0 | 0.0 | 0.400 |
| Total Confusion | 1247 | 0.0 | 0.0 | 0.379 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 46
- longestFinished: 254
- matchesWithThreeOrMoreUnderfundedFinishVisits: 639
