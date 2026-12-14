# Balance run · versus-EAGER

SAMPLED design, STANDARD roster, 2000 blocks (seeds 1000001–1002000), CPU against EAGER on both teams and seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (CPU seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 8000 | 8000 | 8000 | 1.0 | 1.000 | 1.000 |
| team SCARER | 4000 | 4000 | 4000 | 1.0 | 0.999 | 1.000 |
| class MultiTasker | 1974 | 1974 | 1974 | 1.0 | 0.998 | 1.000 |
| moving first | 4000 | 4000 | 4000 | 1.0 | 0.999 | 1.000 |
| moving second | 4000 | 4000 | 4000 | 1.0 | 0.999 | 1.000 |
| team LAUGHER | 4000 | 4000 | 4000 | 1.0 | 0.999 | 1.000 |
| class Dynamo | 1966 | 1966 | 1966 | 1.0 | 0.998 | 1.0 |
| class Dasher | 2026 | 2026 | 2026 | 1.0 | 0.998 | 1.000 |
| class Schemer | 2034 | 2034 | 2034 | 1.0 | 0.998 | 1.000 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 4000 | 0 | 0 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
versus-EAGER | 8000 | 90.04 | 100.00 | 72 | 180 | 324 |  50.0  50.0  50.0  50.0 | 50.0 | 50.0 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 2293 | 28.7 |
| 100 | 6178 | 77.2 |
| 150 | 7203 | 90.0 |
| 200 | 7814 | 97.7 |
| 300 | 7998 | 100.0 |
| 500 | 8000 | 100.0 |
| 1000 | 8000 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 85.7 | 72 | 180 | 324 | 72 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 4052 | 2026 | 0 | 0.500 | 0.500 | 0 |
| Dynamo | 2956 | 1478 | 0 | 0.500 | 0.500 | 488 |
| MultiTasker | 2900 | 1450 | 0 | 0.500 | 0.500 | 524 |
| Schemer | 4068 | 2034 | 0 | 0.500 | 0.500 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 2012 | 1006 | 0.500 |
| Fungus (Dasher, LAUGHER, start 50) | 2116 | 1058 | 0.500 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 2072 | 1036 | 0.500 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 1996 | 998 | 0.500 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 1936 | 968 | 0.500 |
| Randall Boggs (Schemer, SCARER, start 20) | 1996 | 998 | 0.500 |
| Roz (MultiTasker, SCARER, start 100) | 1936 | 968 | 0.500 |
| Yeti (Dynamo, LAUGHER, start 100) | 1936 | 968 | 0.500 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 4000 | 0.500 | 0.500 |
| LAUGHER | 4000 | 0.500 | 0.500 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 4000 | 4000 | 0.500 | 0.500 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 4000 | 4000 | 0 | 0 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 1032 | 516 | 516 | 0 | 516 | 0.500 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 488 | 244 | 244 | 0 | 244 | 0.500 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 476 | 238 | 238 | 0 | 238 | 0.500 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 948 | 474 | 474 | 0 | 474 | 0.500 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 464 | 232 | 232 | 0 | 232 | 0.500 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 524 | 262 | 262 | 0 | 262 | 0.500 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 2072 | 1036 | 1036 | 0 | 1036 | 0.500 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 984 | 492 | 492 | 0 | 492 | 0.500 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 1012 | 506 | 506 | 0 | 506 | 0.500 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 8000 | 311.1 | 377.3 | 244.9 |
| turn20 | 7999 | 420.0 | 596.9 | 243.0 |
| turn30 | 7992 | 529.7 | 809.5 | 249.8 |
| turn40 | 7888 | 643.9 | 1027.8 | 260.1 |
| turn50 | 7240 | 736.4 | 1199.1 | 273.7 |
| turn60 | 5856 | 786.4 | 1277.4 | 295.4 |
| turn80 | 3173 | 820.2 | 1262.9 | 377.5 |
| turn100 | 1866 | 856.9 | 1194.5 | 519.2 |
| turn125 | 1185 | 957.4 | 1190.2 | 724.6 |
| turn150 | 810 | 1087.6 | 1290.0 | 885.3 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 4052 | 73.9 | 772.5 | 85.1 | 1441.0 | 3000.2 | 20.0 | 26.2 | 1273.6 | 7.9 | 0.981 | 4.1 | 0.513 | 6.2 | 2.0 | 15.4 | 7.5 | 1.303 | 0.0 | 0.0 | 1.289 |
| Dynamo | 3932 | 201.5 | 1774.1 | 288.1 | 1513.1 | 1694.4 | 11.3 | 49.2 | 818.1 | 11.5 | 3.1 | 4.3 | 1.062 | 0.0 | 3.8 | 24.9 | 11.0 | 0.825 | 0.0 | 0.156 | 1.321 |
| MultiTasker | 3948 | 74.5 | 3188.6 | 267.9 | 2045.1 | 730.5 | 4.9 | 49.1 | 617.8 | 11.5 | 2.9 | 5.8 | 1.126 | 10.5 | 3.9 | 25.6 | 10.7 | 0.471 | 0.0 | 0.146 | 1.372 |
| Schemer | 4068 | 45.5 | 1530.5 | 285.7 | 6892.9 | 2664.5 | 17.8 | 4313.6 | 68.8 | 11.0 | 3.0 | 19.7 | 1.040 | 0.0 | 3.2 | 23.7 | 10.1 | 0.873 | 0.0 | 0.117 | 1.214 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 7976 | 0.250 |
| energyTrailerWonFromTurn40 | 7879 | 0.117 |
| energyTrailerWonFromTurn60 | 5852 | 0.090 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 6400 | 0.0 | 26.0 | 0.522 |
| Contamination Code | 3953 | 0.0 | -26.0 | 0.507 |
| Mind Scramble | 6423 | 0.0 | 0.0 | 0.515 |
| Position Swap | 8723 | 0.0 | 23.2 | 0.519 |
| Small Snatcher | 6490 | 87.7 | 0.0 | 0.530 |
| Sneaky Thief | 4254 | 174.6 | 0.0 | 0.512 |
| Super Shield | 10948 | 0.0 | 0.0 | 0.519 |
| Total Confusion | 4276 | 0.0 | 0.0 | 0.529 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 797
- longestFinished: 324
- matchesWithThreeOrMoreUnderfundedFinishVisits: 1516
