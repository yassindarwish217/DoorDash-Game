# Balance run · versus-MEDIUM-CPU

SAMPLED design, STANDARD roster, 500 blocks (seeds 1000001–1000500), MEDIUM against CPU on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (MEDIUM seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2000 | 2000 | 1150 | 0.575 | 0.553 | 0.597 |
| team SCARER | 1000 | 1000 | 562 | 0.562 | 0.531 | 0.592 |
| class MultiTasker | 494 | 494 | 265 | 0.536 | 0.492 | 0.580 |
| moving first | 1000 | 1000 | 592 | 0.592 | 0.561 | 0.622 |
| moving second | 1000 | 1000 | 558 | 0.558 | 0.527 | 0.589 |
| team LAUGHER | 1000 | 1000 | 588 | 0.588 | 0.557 | 0.618 |
| class Dynamo | 508 | 508 | 258 | 0.508 | 0.465 | 0.551 |
| class Dasher | 494 | 494 | 336 | 0.680 | 0.638 | 0.720 |
| class Schemer | 504 | 504 | 291 | 0.577 | 0.534 | 0.620 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 333 | 484 | 183 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
versus-MEDIUM-CPU | 2000 | 99.90 | 100.00 | 62 | 103 | 184 |  56.1  42.1  51.1  48.8 | 48.7 | 51.7 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 904 | 45.2 |
| 100 | 1885 | 94.3 |
| 150 | 1998 | 99.9 |
| 200 | 2000 | 100.0 |
| 300 | 2000 | 100.0 |
| 500 | 2000 | 100.0 |
| 1000 | 2000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 66.4 | 62 | 103 | 184 | 62 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 554 | 0 | 0.561 | 0.561 | 0 |
| Dynamo | 712 | 300 | 0 | 0.421 | 0.421 | 152 |
| MultiTasker | 724 | 370 | 0 | 0.511 | 0.511 | 132 |
| Schemer | 1008 | 492 | 0 | 0.488 | 0.488 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 516 | 258 | 0.500 |
| Fungus (Dasher, LAUGHER, start 50) | 584 | 324 | 0.555 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 492 | 240 | 0.488 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 520 | 238 | 0.458 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 404 | 230 | 0.569 |
| Randall Boggs (Schemer, SCARER, start 20) | 516 | 252 | 0.488 |
| Roz (MultiTasker, SCARER, start 100) | 472 | 244 | 0.517 |
| Yeti (Dynamo, LAUGHER, start 100) | 496 | 214 | 0.431 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 974 | 0.487 | 0.487 |
| LAUGHER | 1026 | 0.513 | 0.513 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1034 | 966 | 0.517 | 0.517 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1000 | 516 | 259 | 225 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 94 | 142 | 0 | 122 | 0.398 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 152 | 75 | 77 | 0 | 75 | 0.493 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 69 | 63 | 0 | 75 | 0.523 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 236 | 108 | 128 | 0 | 118 | 0.458 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 104 | 68 | 36 | 0 | 52 | 0.654 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 132 | 68 | 64 | 0 | 74 | 0.515 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 516 | 232 | 284 | 0 | 270 | 0.450 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 240 | 139 | 101 | 0 | 121 | 0.579 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 252 | 121 | 131 | 0 | 127 | 0.480 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2000 | 301.4 | 298.2 | 304.6 |
| turn20 | 1999 | 489.0 | 490.3 | 487.7 |
| turn30 | 1997 | 708.8 | 740.0 | 677.6 |
| turn40 | 1968 | 970.3 | 1067.7 | 873.0 |
| turn50 | 1681 | 1165.5 | 1324.8 | 1006.2 |
| turn60 | 1143 | 1235.0 | 1451.6 | 1018.3 |
| turn80 | 426 | 1243.0 | 1615.5 | 870.4 |
| turn100 | 122 | 1158.2 | 1686.0 | 630.4 |
| turn125 | 19 | 1110.8 | 1698.4 | 523.3 |
| turn150 | 2 | 860.8 | 1630.5 | 91.0 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 988 | 70.4 | 706.1 | 104.9 | 540.9 | 1590.6 | 10.6 | 29.3 | 236.6 | 7.2 | 1.199 | 1.5 | 0.710 | 6.1 | 2.1 | 15.4 | 7.2 | 1.332 | 0.0 | 0.0 | 0.977 |
| Dynamo | 1016 | 202.4 | 1527.0 | 357.9 | 984.5 | 850.4 | 5.7 | 51.6 | 217.3 | 9.9 | 3.6 | 2.8 | 1.254 | 0.0 | 3.9 | 24.0 | 10.2 | 0.917 | 0.0 | 0.127 | 1.306 |
| MultiTasker | 988 | 73.9 | 2610.5 | 350.0 | 715.9 | 273.3 | 1.8 | 47.5 | 203.8 | 9.4 | 3.7 | 2.0 | 0.950 | 5.2 | 3.8 | 23.6 | 8.3 | 0.377 | 0.0 | 0.131 | 0.889 |
| Schemer | 1008 | 44.4 | 1262.6 | 307.9 | 802.1 | 636.8 | 4.2 | 743.3 | 81.5 | 9.1 | 3.3 | 2.3 | 1.159 | 0.0 | 3.5 | 22.0 | 9.3 | 0.780 | 0.0 | 0.130 | 0.899 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 1989 | 0.505 |
| energyTrailerWonFromTurn40 | 1967 | 0.373 |
| energyTrailerWonFromTurn60 | 1143 | 0.276 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 1674 | 0.0 | 26.0 | 0.553 |
| Contamination Code | 1113 | 0.0 | -26.3 | 0.326 |
| Mind Scramble | 1694 | 0.0 | 0.0 | 0.421 |
| Position Swap | 2264 | 0.0 | 26.1 | 0.618 |
| Small Snatcher | 1598 | 87.6 | 0.0 | 0.425 |
| Sneaky Thief | 1206 | 175.9 | 0.0 | 0.436 |
| Super Shield | 2735 | 0.0 | 0.0 | 0.446 |
| Total Confusion | 1031 | 0.0 | 0.0 | 0.396 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 2
- longestFinished: 184
- matchesWithThreeOrMoreUnderfundedFinishVisits: 377
