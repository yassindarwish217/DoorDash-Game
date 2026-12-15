# Balance run · strategy-EAGER

MATRIX design, BOTH roster, 100 blocks (seeds 1000001–1000100), strategy EAGER on both seats, cap 1000 individual turns.

Rules: `{name=CLASSIC, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
strategy-EAGER | 3600 | 0.00 | 0.50 | >1000 | 366 | 366 |   NaN   0.0   0.0 100.0 | 27.8 | 38.9 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 0 | 0.0 |
| 100 | 0 | 0.0 |
| 150 | 0 | 0.0 |
| 200 | 0 | 0.0 |
| 300 | 10 | 0.278 |
| 500 | 18 | 0.500 |
| 1000 | 18 | 0.500 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 296.3 | 288 | 366 | 366 | >1000 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 0 | 1200 | 0.0 | – | 0 |
| Dynamo | 1600 | 0 | 1589 | 0.0 | 0.0 | 400 |
| MultiTasker | 1600 | 0 | 1593 | 0.0 | 0.0 | 400 |
| Schemer | 1200 | 18 | 1182 | 0.015 | 1.0 | 0 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Celia Mae (MultiTasker, LAUGHER, start 50) | 600 | 0 | 0.0 |
| Celia Mae (MultiTasker, SCARER, start 50) | 600 | 0 | 0.0 |
| Fungus (Dasher, LAUGHER, start 50) | 312 | 0 | – |
| Fungus (Dasher, SCARER, start 50) | 312 | 0 | – |
| Henry J. Waternoose (Schemer, LAUGHER, start 70) | 294 | 3 | 1.0 |
| Henry J. Waternoose (Schemer, SCARER, start 70) | 294 | 5 | 1.0 |
| James P. Sullivan (Dynamo, LAUGHER, start 300) | 600 | 0 | – |
| James P. Sullivan (Dynamo, SCARER, start 300) | 600 | 0 | – |
| Mike Wazowski (Dasher, LAUGHER, start 100) | 288 | 0 | – |
| Mike Wazowski (Dasher, SCARER, start 100) | 288 | 0 | – |
| Randall Boggs (Schemer, LAUGHER, start 20) | 306 | 10 | 1.0 |
| Randall Boggs (Schemer, SCARER, start 20) | 306 | 0 | – |
| Roz (MultiTasker, LAUGHER, start 100) | 600 | 0 | – |
| Roz (MultiTasker, SCARER, start 100) | 600 | 0 | – |
| Yeti (Dynamo, LAUGHER, start 100) | 600 | 0 | 0.0 |
| Yeti (Dynamo, SCARER, start 100) | 600 | 0 | 0.0 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 5 | 0.001 | 0.278 |
| LAUGHER | 13 | 0.004 | 0.722 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 7 | 11 | 0.002 | 0.389 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1800 | 0 | 0 | 0 | 18 | 1782 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 0 | 0 | 200 | 0 | – |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 0 | 0 | 200 | 0 | – |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 0 | 0 | 200 | 0 | – |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 0 | 0 | 200 | 0 | – |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 0 | 0 | 200 | 0 | – |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 0 | 0 | 200 | 0 | – |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 0 | 0 | 200 | 0 | – |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 0 | 0 | 200 | 0 | – |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 0 | 10 | 190 | 3 | 0.0 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 0 | 0 | 200 | 0 | – |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 200 | 0 | 0 | 200 | 0 | – |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 0 | 0 | 200 | 0 | – |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 200 | 0 | 0 | 200 | 0 | – |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 0 | 0 | 200 | 0 | – |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 200 | 0 | 3 | 197 | 1 | 0.0 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 200 | 0 | 0 | 200 | 0 | – |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 200 | 1 | 0 | 199 | 0 | 1.0 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 200 | 4 | 0 | 196 | 3 | 1.0 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 3600 | 239.5 | 222.8 | 271.9 |
| turn20 | 3600 | 231.8 | 261.4 | 224.3 |
| turn30 | 3600 | 231.4 | 289.8 | 223.9 |
| turn40 | 3600 | 239.9 | 290.9 | 237.0 |
| turn50 | 3600 | 244.8 | 254.8 | 216.6 |
| turn60 | 3600 | 257.3 | 305.7 | 220.8 |
| turn80 | 3600 | 295.5 | 317.7 | 205.4 |
| turn100 | 3600 | 333.7 | 419.0 | 249.2 |
| turn125 | 3600 | 371.9 | 606.3 | 266.9 |
| turn150 | 3600 | 402.8 | 759.2 | 334.9 |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1200 | 74.0 | 788.9 | 109.0 | 47423.5 | 62051.8 | 413.7 | 23.9 | 15100.2 | 7.7 | 1.271 | 135.5 | 0.578 | 7.0 | 1.7 | 15.7 | 7.5 | 1.5 | 0.0 | 0.0 | 68.7 |
| Dynamo | 2400 | 200.0 | 1873.4 | 282.4 | 57648.8 | 62270.4 | 415.1 | 56.1 | 6140.3 | 12.1 | 3.2 | 164.7 | 1.206 | 0.0 | 4.2 | 27.3 | 11.8 | 1.236 | 0.0 | 0.192 | 47.6 |
| MultiTasker | 2400 | 75.0 | 3333.9 | 248.8 | 54752.8 | 59194.9 | 394.6 | 59.1 | 7350.8 | 12.0 | 2.9 | 156.4 | 1.252 | 16.3 | 4.5 | 28.2 | 11.6 | 1.193 | 0.0 | 0.168 | 67.7 |
| Schemer | 1200 | 44.5 | 1514.5 | 296.8 | 117710.0 | 64389.5 | 429.3 | 52521.6 | 54.3 | 11.4 | 3.1 | 336.3 | 1.149 | 0.0 | 4.1 | 25.7 | 11.0 | 1.186 | 0.0 | 0.163 | 31.9 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 18 | 0.444 |
| energyTrailerWonFromTurn40 | 18 | 0.389 |
| energyTrailerWonFromTurn60 | 18 | 0.333 |

## Cards (immediate swing for the drawer)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| 2319 Alert | 3638 | 0.0 | 25.6 | 0.483 |
| Contamination Code | 2194 | 0.0 | -26.8 | 0.556 |
| Mind Scramble | 3353 | 0.0 | 0.0 | 0.652 |
| Position Swap | 4661 | 0.0 | 25.3 | 0.538 |
| Small Snatcher | 3709 | 85.1 | 0.0 | 0.357 |
| Sneaky Thief | 2600 | 162.5 | 0.0 | 0.357 |
| Super Shield | 5466 | 0.0 | 0.0 | 0.583 |
| Total Confusion | 2350 | 0.0 | 0.0 | 0.538 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 3582
- longerThan150: 3600
- longestFinished: 366
- matchesWithThreeOrMoreUnderfundedFinishVisits: 1431
