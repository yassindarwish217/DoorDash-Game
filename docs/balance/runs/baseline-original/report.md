# Balance run · baseline-original

MATRIX design, BOTH roster, 300 blocks (seeds 1–300), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=ORIGINAL, winningEnergy=1000, powerupCost=500, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=0, brakeChoice=false, resetSetback=0, dynamoGainPercent=200, multitaskerGainBonus=200, multitaskerMoves=0/1/1/2/2/3, multitaskerBoostDuration=2, schemerGainBonus=10, schemerSteal=10, schemerStationSteal=10, dasherMoves=2/4/6/8/10/12, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=3}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
baseline-original | 10800 | 22.64 | 33.79 | >1000 | 304 | 811 |  16.6  82.3  46.3   9.4 | 50.6 | 50.0 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 586 | 5.4 |
| 100 | 1494 | 13.8 |
| 150 | 2445 | 22.6 |
| 200 | 2998 | 27.8 |
| 300 | 3458 | 32.0 |
| 500 | 3634 | 33.6 |
| 1000 | 3649 | 33.8 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 136.3 | 115 | 304 | 811 | >1000 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 3600 | 137 | 2775 | 0.038 | 0.166 | 0 |
| Dynamo | 4800 | 1585 | 2875 | 0.330 | 0.823 | 1200 |
| MultiTasker | 4800 | 777 | 3122 | 0.162 | 0.463 | 1200 |
| Schemer | 3600 | 66 | 2898 | 0.018 | 0.094 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 1800 | 312 | 0.491 |
| Celia Mae (MultiTasker, SCARER, start 50) | 1800 | 288 | 0.422 |
| Fungus (Dasher, LAUGHER, start 50) | 894 | 15 | 0.071 |
| Fungus (Dasher, SCARER, start 50) | 894 | 51 | 0.248 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 882 | 13 | 0.065 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 882 | 23 | 0.153 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 1800 | 567 | 0.713 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 1800 | 579 | 0.724 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 906 | 21 | 0.101 |
| Mike Wazowski (Dasher, SCARER, start 100) | 906 | 50 | 0.249 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 918 | 13 | 0.070 |
| Randall Boggs (Schemer, SCARER, start 20) | 918 | 17 | 0.102 |
| Roz (MultiTasker, LAUGHER, start 100) | 1800 | 354 | 0.526 |
| Roz (MultiTasker, SCARER, start 100) | 1800 | 319 | 0.470 |
| Yeti (Dynamo, LAUGHER, start 100) | 1800 | 509 | 0.687 |
| Yeti (Dynamo, SCARER, start 100) | 1800 | 518 | 0.677 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1845 | 0.171 | 0.506 |
| LAUGHER | 1804 | 0.167 | 0.494 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1824 | 1825 | 0.169 | 0.500 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 5400 | 471 | 128 | 121 | 2209 | 2471 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 13 | 183 | 404 | 93 | 0.066 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 52 | 110 | 438 | 70 | 0.321 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 36 | 13 | 551 | 33 | 0.735 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 224 | 3 | 373 | 111 | 0.987 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 140 | 159 | 301 | 153 | 0.468 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 150 | 139 | 311 | 157 | 0.519 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 175 | 82 | 343 | 129 | 0.681 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 205 | 79 | 316 | 155 | 0.722 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 203 | 6 | 391 | 103 | 0.971 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 134 | 19 | 447 | 76 | 0.876 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 75 | 225 | 300 | 156 | 0.250 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 76 | 208 | 316 | 143 | 0.268 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 92 | 162 | 346 | 114 | 0.362 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 109 | 133 | 358 | 108 | 0.450 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 121 | 7 | 472 | 69 | 0.945 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 24 | 14 | 562 | 17 | 0.632 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 6 | 162 | 432 | 83 | 0.036 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 10 | 100 | 490 | 54 | 0.091 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 10800 | 224.6 | 309.3 | 221.0 |
| turn20 | 10800 | 325.0 | 461.9 | 330.3 |
| turn30 | 10798 | 398.9 | 586.2 | 414.0 |
| turn40 | 10698 | 445.6 | 669.7 | 463.5 |
| turn50 | 10530 | 474.8 | 727.0 | 497.2 |
| turn60 | 10249 | 487.8 | 760.2 | 515.4 |
| turn80 | 9771 | 495.1 | 811.4 | 529.8 |
| turn100 | 9325 | 488.9 | 848.1 | 522.9 |
| turn125 | 8818 | 460.3 | 866.2 | 487.4 |
| turn150 | 8371 | 433.3 | 890.9 | 477.4 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 3600 | 75.2 | 1536.6 | 1282.3 | 0.139 | 0.0 | 0.0 | 78.7 | 295.5 | 14.9 | 13.8 | 0.000 | 3.6 | 10.6 | 12.3 | 0.0 | 0.0 | 23.4 | 22.7 | 5.0 | 3.4 |
| Dynamo | 7200 | 200.0 | 2406.4 | 1737.8 | 77.5 | 0.0 | 0.0 | 181.5 | 541.5 | 11.7 | 18.1 | 0.155 | 8.9 | 0.0 | 31.5 | 0.0 | 0.0 | 6.5 | 6.3 | 3.9 | 2.6 |
| MultiTasker | 7200 | 75.0 | 2929.5 | 1832.9 | 329.9 | 0.0 | 0.0 | 184.0 | 680.4 | 9.7 | 19.1 | 0.660 | 8.1 | 17.3 | 27.1 | 0.0 | 0.0 | 1.6 | 1.306 | 3.8 | 2.9 |
| Schemer | 3600 | 44.5 | 1386.2 | 1982.4 | 0.417 | 0.0 | 0.0 | 996.5 | 343.8 | 12.3 | 23.0 | 0.001 | 12.1 | 0.0 | 42.5 | 0.0 | 0.0 | 9.4 | 9.2 | 5.2 | 3.5 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3552 | 0.368 |
| energyTrailerWonFromTurn40 | 3507 | 0.347 |
| energyTrailerWonFromTurn60 | 3072 | 0.320 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 77034 | 0.0 | 51.4 | 0.561 |
| Contamination Code | 51412 | 0.0 | -50.4 | 0.461 |
| Mind Scramble | 77013 | 0.0 | 0.0 | 0.511 |
| Position Swap | 103403 | 0.0 | 34.0 | 0.571 |
| Small Snatcher | 77329 | 43.5 | 0.0 | 0.552 |
| Sneaky Thief | 51526 | 81.9 | 0.0 | 0.577 |
| Super Shield | 129419 | 0.0 | 0.0 | 0.537 |
| Total Confusion | 51880 | 0.0 | 0.0 | 0.516 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 7151
- longerThan150: 8355
- longestFinished: 811
- matchesWithThreeOrMoreUnderfundedFinishVisits: 7831
