# Balance run · fresh-original

MATRIX design, BOTH roster, 300 blocks (seeds 1000001–1000300), strategy CPU on both seats, cap 1000 individual turns.

Rules: `{name=ORIGINAL, winningEnergy=1000, powerupCost=500, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=0, brakeChoice=false, resetSetback=0, dynamoGainPercent=200, multitaskerGainBonus=200, multitaskerMoves=0/1/1/2/2/3, multitaskerBoostDuration=2, schemerGainBonus=10, schemerSteal=10, schemerStationSteal=10, dasherMoves=2/4/6/8/10/12, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=3}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
fresh-original | 10800 | 22.61 | 34.27 | >1000 | 296 | 681 |  15.0  82.7  45.9   8.5 | 50.1 | 50.9 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 514 | 4.8 |
| 100 | 1445 | 13.4 |
| 150 | 2442 | 22.6 |
| 200 | 3013 | 27.9 |
| 300 | 3527 | 32.7 |
| 500 | 3685 | 34.1 |
| 1000 | 3701 | 34.3 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 138.4 | 118 | 296 | 681 | >1000 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 3600 | 117 | 2822 | 0.033 | 0.150 | 0 |
| Dynamo | 4800 | 1601 | 2865 | 0.334 | 0.827 | 1200 |
| MultiTasker | 4800 | 790 | 3080 | 0.165 | 0.459 | 1200 |
| Schemer | 3600 | 60 | 2897 | 0.017 | 0.085 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 1800 | 379 | 0.548 |
| Celia Mae (MultiTasker, SCARER, start 50) | 1800 | 307 | 0.441 |
| Fungus (Dasher, LAUGHER, start 50) | 1068 | 12 | 0.053 |
| Fungus (Dasher, SCARER, start 50) | 1068 | 58 | 0.250 |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 876 | 3 | 0.018 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 876 | 20 | 0.109 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 1800 | 543 | 0.700 |
| James P. Sullivan (Dynamo, SCARER, start 300) | 1800 | 572 | 0.721 |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 732 | 8 | 0.049 |
| Mike Wazowski (Dasher, SCARER, start 100) | 732 | 39 | 0.248 |
| Randall Boggs (Schemer, LAUGHER, start 20) | 924 | 13 | 0.067 |
| Randall Boggs (Schemer, SCARER, start 20) | 924 | 24 | 0.147 |
| Roz (MultiTasker, LAUGHER, start 100) | 1800 | 347 | 0.492 |
| Roz (MultiTasker, SCARER, start 100) | 1800 | 305 | 0.422 |
| Yeti (Dynamo, LAUGHER, start 100) | 1800 | 542 | 0.693 |
| Yeti (Dynamo, SCARER, start 100) | 1800 | 529 | 0.702 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1854 | 0.172 | 0.501 |
| LAUGHER | 1847 | 0.171 | 0.499 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1884 | 1817 | 0.174 | 0.509 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 5400 | 485 | 132 | 123 | 2221 | 2439 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 26 | 155 | 419 | 87 | 0.144 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 39 | 127 | 434 | 86 | 0.235 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 32 | 10 | 558 | 26 | 0.762 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 212 | 5 | 383 | 109 | 0.977 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 134 | 154 | 312 | 150 | 0.465 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 164 | 133 | 303 | 149 | 0.552 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 206 | 70 | 324 | 135 | 0.746 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 196 | 83 | 321 | 137 | 0.703 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 189 | 1 | 410 | 92 | 0.995 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 133 | 5 | 462 | 70 | 0.964 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 600 | 73 | 234 | 293 | 148 | 0.238 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 67 | 234 | 299 | 160 | 0.223 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 600 | 114 | 150 | 336 | 134 | 0.432 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 105 | 179 | 316 | 153 | 0.370 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 600 | 120 | 5 | 475 | 68 | 0.960 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 600 | 24 | 10 | 566 | 15 | 0.706 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 600 | 9 | 175 | 416 | 106 | 0.049 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 600 | 11 | 117 | 472 | 59 | 0.086 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 10800 | 228.5 | 308.6 | 227.6 |
| turn20 | 10800 | 327.6 | 461.4 | 329.3 |
| turn30 | 10794 | 400.4 | 583.7 | 410.7 |
| turn40 | 10742 | 449.6 | 673.1 | 464.3 |
| turn50 | 10581 | 477.6 | 729.8 | 492.9 |
| turn60 | 10316 | 489.9 | 761.7 | 508.8 |
| turn80 | 9845 | 500.6 | 823.6 | 522.6 |
| turn100 | 9377 | 494.5 | 855.1 | 528.4 |
| turn125 | 8813 | 464.8 | 867.9 | 508.9 |
| turn150 | 8372 | 433.8 | 875.9 | 476.1 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 3600 | 70.3 | 1549.0 | 1302.1 | 0.278 | 0.0 | 0.0 | 80.9 | 297.1 | 15.0 | 14.0 | 0.001 | 3.6 | 10.5 | 12.3 | 0.0 | 0.0 | 23.9 | 23.1 | 5.1 | 3.5 |
| Dynamo | 7200 | 200.0 | 2415.1 | 1744.1 | 74.2 | 0.0 | 0.0 | 184.6 | 547.3 | 11.7 | 18.1 | 0.148 | 8.9 | 0.0 | 31.5 | 0.0 | 0.0 | 6.5 | 6.3 | 3.9 | 2.7 |
| MultiTasker | 7200 | 75.0 | 2911.2 | 1810.4 | 328.6 | 0.0 | 0.0 | 179.6 | 664.5 | 9.6 | 18.9 | 0.657 | 7.9 | 16.8 | 26.3 | 0.0 | 0.0 | 1.6 | 1.272 | 3.7 | 2.9 |
| Schemer | 3600 | 44.3 | 1378.4 | 1972.4 | 0.139 | 0.0 | 0.0 | 990.3 | 340.7 | 12.2 | 23.0 | 0.000 | 12.0 | 0.0 | 42.3 | 0.0 | 0.0 | 9.5 | 9.3 | 5.2 | 3.5 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 3625 | 0.363 |
| energyTrailerWonFromTurn40 | 3612 | 0.337 |
| energyTrailerWonFromTurn60 | 3193 | 0.313 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 76171 | 0.0 | 50.9 | 0.559 |
| Contamination Code | 50798 | 0.0 | -50.5 | 0.453 |
| Mind Scramble | 76930 | 0.0 | 0.0 | 0.517 |
| Position Swap | 102069 | 0.0 | 33.3 | 0.581 |
| Small Snatcher | 76451 | 43.8 | 0.0 | 0.550 |
| Sneaky Thief | 51220 | 82.9 | 0.0 | 0.583 |
| Super Shield | 127721 | 0.0 | 0.0 | 0.541 |
| Total Confusion | 51083 | 0.0 | 0.0 | 0.498 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 7099
- longerThan150: 8358
- longestFinished: 681
- matchesWithThreeOrMoreUnderfundedFinishVisits: 7798
