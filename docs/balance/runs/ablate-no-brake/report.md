# Balance run · ablate-no-brake

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=false, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
ablate-no-brake | 3600 | 98.53 | 100.00 | 77 | 128 | 252 |  73.2  45.0  41.6  44.7 | 49.4 | 50.8 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 645 | 17.9 |
| 100 | 2915 | 81.0 |
| 150 | 3547 | 98.5 |
| 200 | 3598 | 99.9 |
| 300 | 3600 | 100.0 |
| 500 | 3600 | 100.0 |
| 1000 | 3600 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 81.7 | 77 | 128 | 252 | 77 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 878 | 0 | 0.732 | 0.732 | 0 |
| Dynamo | 1600 | 720 | 0 | 0.450 | 0.450 | 400 |
| MultiTasker | 1600 | 666 | 0 | 0.416 | 0.416 | 400 |
| Schemer | 1200 | 536 | 0 | 0.447 | 0.447 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 296 | 0.493 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 278 | 0.463 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 230 | 0.737 |
| Fungus (Dasher, SCARER, start 50) | 312 | 236 | 0.756 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 146 | 0.497 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 134 | 0.456 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 263 | 0.438 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 250 | 0.417 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 204 | 0.708 |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 208 | 0.722 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 129 | 0.422 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 127 | 0.415 |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 244 | 0.407 |
| Roz (MultiTasker, SCARER, start 100) | 600 | 248 | 0.413 |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 311 | 0.518 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 296 | 0.493 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1777 | 0.494 | 0.494 |
| LAUGHER | 1823 | 0.506 | 0.506 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1829 | 1771 | 0.508 | 0.508 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 937 | 446 | 417 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 150 | 50 | 0 | 98 | 0.750 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 147 | 53 | 0 | 99 | 0.735 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 147 | 53 | 0 | 109 | 0.735 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 51 | 149 | 0 | 103 | 0.255 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 93 | 107 | 0 | 99 | 0.465 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 99 | 101 | 0 | 97 | 0.495 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 110 | 90 | 0 | 104 | 0.550 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 100 | 100 | 0 | 104 | 0.500 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 93 | 107 | 0 | 111 | 0.465 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 62 | 138 | 0 | 94 | 0.310 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 94 | 106 | 0 | 100 | 0.470 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 90 | 110 | 0 | 104 | 0.450 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 99 | 101 | 0 | 103 | 0.495 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 96 | 104 | 0 | 102 | 0.480 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 85 | 115 | 0 | 97 | 0.425 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 53 | 147 | 0 | 109 | 0.265 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 100 | 100 | 0 | 102 | 0.500 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 108 | 92 | 0 | 94 | 0.540 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 220.9 | 209.5 | 232.4 |
| turn20 | 3600 | 309.6 | 294.5 | 324.6 |
| turn30 | 3600 | 378.4 | 372.2 | 384.6 |
| turn40 | 3588 | 461.4 | 496.9 | 425.9 |
| turn50 | 3448 | 566.7 | 666.1 | 467.2 |
| turn60 | 3021 | 665.7 | 815.9 | 515.4 |
| turn80 | 1654 | 797.9 | 991.9 | 603.8 |
| turn100 | 714 | 873.8 | 1104.1 | 643.5 |
| turn125 | 210 | 870.9 | 1096.1 | 645.7 |
| turn150 | 57 | 743.2 | 946.3 | 540.1 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 507.9 | 364.7 | 225.2 | 1718.1 | 11.5 | 24.7 | 109.9 | 4.9 | 4.3 | 0.643 | 0.623 | 3.3 | 1.8 | 0.0 | 0.0 | 1.223 | 0.0 | 0.299 | 0.730 |
| Dynamo | 2400 | 200.0 | 1064.6 | 766.8 | 369.3 | 1036.3 | 6.9 | 44.5 | 193.2 | 6.9 | 7.9 | 1.055 | 1.025 | 0.0 | 3.5 | 0.0 | 0.0 | 0.840 | 0.0 | 0.664 | 0.677 |
| MultiTasker | 2400 | 75.0 | 1903.0 | 786.8 | 24.1 | 475.6 | 3.2 | 49.6 | 377.8 | 6.9 | 8.0 | 0.069 | 1.108 | 2.3 | 3.8 | 0.0 | 0.0 | 0.560 | 0.0 | 0.744 | 0.689 |
| Schemer | 1200 | 44.5 | 882.7 | 665.3 | 278.8 | 906.9 | 6.0 | 387.9 | 121.6 | 6.6 | 7.2 | 0.797 | 1.023 | 0.0 | 3.5 | 0.0 | 0.0 | 0.783 | 0.0 | 0.662 | 0.686 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3468 | 0.542 |
| energyTrailerWonFromTurn40 | 3523 | 0.451 |
| energyTrailerWonFromTurn60 | 2995 | 0.317 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3176 | 0.0 | 25.7 | 0.557 |
| Contamination Code | 1959 | 0.0 | -27.1 | 0.337 |
| Mind Scramble | 2847 | 0.0 | 0.0 | 0.449 |
| Position Swap | 3920 | 0.0 | 24.5 | 0.624 |
| Small Snatcher | 3187 | 80.3 | 0.0 | 0.422 |
| Sneaky Thief | 2215 | 159.8 | 0.0 | 0.465 |
| Super Shield | 4721 | 0.0 | 0.0 | 0.447 |
| Total Confusion | 1997 | 0.0 | 0.0 | 0.413 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 53
- longestFinished: 252
- matchesWithThreeOrMoreUnderfundedFinishVisits: 509
