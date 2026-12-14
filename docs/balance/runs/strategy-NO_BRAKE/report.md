# Balance run · strategy-NO_BRAKE

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy NO_BRAKE on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
strategy-NO_BRAKE | 3600 | 98.64 | 100.00 | 77 | 128 | 237 |  73.7  43.3  42.4  45.4 | 49.9 | 50.2 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 685 | 19.0 |
| 100 | 2913 | 80.9 |
| 150 | 3551 | 98.6 |
| 200 | 3595 | 99.9 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 81.5 | 77 | 128 | 237 | 77 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 884 | 0 | 0.737 | 0.737 | 0 |
| Dynamo | 1600 | 692 | 0 | 0.433 | 0.433 | 400 |
| MultiTasker | 1600 | 679 | 0 | 0.424 | 0.424 | 400 |
| Schemer | 1200 | 545 | 0 | 0.454 | 0.454 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 296 | 0.493 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 297 | 0.495 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 236 | 0.756 |
| Fungus (Dasher, SCARER, start 50) | 312 | 235 | 0.753 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 143 | 0.486 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 137 | 0.466 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 262 | 0.437 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 259 | 0.432 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 199 | 0.691 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 214 | 0.743 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 129 | 0.422 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 136 | 0.444 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 244 | 0.407 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 242 | 0.403 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 295 | 0.492 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 276 | 0.460 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1796 | 0.499 | 0.499 |
| LAUGHER | 1804 | 0.501 | 0.501 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1808 | 1792 | 0.502 | 0.502 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 942 | 433 | 425 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 143 | 57 | 0 | 95 | 0.715 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 151 | 49 | 0 | 97 | 0.755 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 155 | 45 | 0 | 103 | 0.775 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 58 | 142 | 0 | 102 | 0.290 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 92 | 108 | 0 | 92 | 0.460 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 97 | 103 | 0 | 97 | 0.485 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 102 | 98 | 0 | 108 | 0.510 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 104 | 96 | 0 | 108 | 0.520 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 82 | 118 | 0 | 104 | 0.410 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 56 | 144 | 0 | 94 | 0.280 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 103 | 97 | 0 | 105 | 0.515 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 95 | 105 | 0 | 103 | 0.475 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 103 | 97 | 0 | 109 | 0.515 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 91 | 109 | 0 | 101 | 0.455 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 91 | 109 | 0 | 97 | 0.455 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 51 | 149 | 0 | 101 | 0.255 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 113 | 87 | 0 | 101 | 0.565 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 109 | 91 | 0 | 91 | 0.545 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 225.5 | 215.4 | 235.7 |
| turn20 | 3600 | 315.7 | 304.2 | 327.1 |
| turn30 | 3600 | 383.3 | 380.7 | 385.9 |
| turn40 | 3585 | 469.7 | 504.2 | 435.1 |
| turn50 | 3436 | 579.2 | 682.9 | 475.6 |
| turn60 | 2980 | 676.0 | 831.8 | 520.1 |
| turn80 | 1634 | 802.4 | 991.4 | 613.4 |
| turn100 | 715 | 869.6 | 1074.5 | 664.8 |
| turn125 | 224 | 894.4 | 1127.1 | 661.6 |
| turn150 | 50 | 968.1 | 1118.9 | 817.3 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 507.3 | 365.9 | 243.8 | 1738.1 | 11.6 | 25.7 | 115.4 | 4.9 | 4.3 | 0.697 | 0.598 | 3.3 | 1.9 | 18.7 | 0.0 | 1.229 | 0.0 | 0.0 | 0.678 |
| Dynamo | 2400 | 200.0 | 1069.5 | 770.2 | 428.2 | 1078.8 | 7.2 | 44.7 | 192.4 | 6.9 | 7.9 | 1.223 | 1.013 | 0.0 | 3.5 | 26.9 | 0.0 | 0.868 | 0.0 | 0.150 | 0.741 |
| MultiTasker | 2400 | 75.0 | 1914.0 | 791.7 | 27.1 | 500.8 | 3.3 | 51.1 | 385.0 | 6.9 | 8.1 | 0.078 | 1.124 | 2.3 | 3.9 | 29.7 | 0.0 | 0.594 | 0.0 | 0.139 | 0.740 |
| Schemer | 1200 | 44.5 | 897.9 | 670.8 | 291.4 | 929.4 | 6.2 | 404.0 | 124.7 | 6.8 | 7.3 | 0.833 | 1.070 | 0.0 | 3.5 | 26.4 | 0.0 | 0.787 | 0.0 | 0.148 | 0.815 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3474 | 0.526 |
| energyTrailerWonFromTurn40 | 3513 | 0.456 |
| energyTrailerWonFromTurn60 | 2943 | 0.318 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3229 | 0.0 | 25.4 | 0.574 |
| Contamination Code | 1945 | 0.0 | -27.3 | 0.357 |
| Mind Scramble | 2925 | 0.0 | 0.0 | 0.437 |
| Position Swap | 3996 | 0.0 | 22.6 | 0.618 |
| Small Snatcher | 3233 | 80.1 | 0.0 | 0.444 |
| Sneaky Thief | 2253 | 159.4 | 0.0 | 0.453 |
| Super Shield | 4699 | 0.0 | 0.0 | 0.446 |
| Total Confusion | 2037 | 0.0 | 0.0 | 0.418 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 49
- longestFinished: 237
- matchesWithThreeOrMoreUnderfundedFinishVisits: 566
