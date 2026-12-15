# Balance run · QUICK-self-MEDIUM

MATRIX design, BOTH roster, 64 blocks (seeds 5000000–5000063), strategy MEDIUM on both seats, cap 1000 individual turns.

Rules: `{name=QUICK, winningEnergy=1100, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=12, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=2, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
QUICK-self-MEDIUM | 4096 | 100.00 | 100.00 | 35 | 47 | 91 |  47.7  51.6  50.1  50.7 | 47.1 | 57.8 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 4087 | 99.8 |
| 100 | 4096 | 100.0 |
| 150 | 4096 | 100.0 |
| 200 | 4096 | 100.0 |
| 300 | 4096 | 100.0 |
| 500 | 4096 | 100.0 |
| 1000 | 4096 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 35.8 | 35 | 47 | 91 | 35 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 1536 | 732 | 0 | 0.477 | 0.477 | 256 |
| Dynamo | 1536 | 792 | 0 | 0.516 | 0.516 | 256 |
| MultiTasker | 1536 | 769 | 0 | 0.501 | 0.501 | 256 |
| Schemer | 1536 | 779 | 0 | 0.507 | 0.507 | 256 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 512 | 284 | 0.555 |
| Cragvolt (Dynamo, SCARER, start 300) | 512 | 262 | 0.512 |
| Flintzip (Dasher, LAUGHER, start 50) | 512 | 254 | 0.496 |
| Flintzip (Dasher, SCARER, start 50) | 512 | 206 | 0.402 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 512 | 272 | 0.531 |
| Mothimble (MultiTasker, SCARER, start 100) | 512 | 246 | 0.480 |
| Popcoil (Dynamo, LAUGHER, start 100) | 512 | 262 | 0.512 |
| Popcoil (Dynamo, SCARER, start 100) | 512 | 240 | 0.469 |
| Rusebud (Schemer, LAUGHER, start 70) | 512 | 285 | 0.557 |
| Rusebud (Schemer, SCARER, start 70) | 512 | 251 | 0.490 |
| Skimfin (Dasher, LAUGHER, start 100) | 512 | 282 | 0.551 |
| Skimfin (Dasher, SCARER, start 100) | 512 | 246 | 0.480 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 512 | 267 | 0.521 |
| Tinkettle (MultiTasker, SCARER, start 50) | 512 | 240 | 0.469 |
| Vesperix (Schemer, LAUGHER, start 20) | 512 | 261 | 0.510 |
| Vesperix (Schemer, SCARER, start 20) | 512 | 238 | 0.465 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 1929 | 0.471 | 0.471 |
| LAUGHER | 2167 | 0.529 | 0.529 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 2369 | 1727 | 0.578 | 0.578 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 2048 | 965 | 702 | 381 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 65 | 63 | 0 | 87 | 0.508 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 51 | 77 | 0 | 75 | 0.398 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 51 | 77 | 0 | 69 | 0.398 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 54 | 74 | 0 | 72 | 0.422 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 58 | 70 | 0 | 68 | 0.453 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 56 | 72 | 0 | 64 | 0.438 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 72 | 56 | 0 | 72 | 0.563 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 45 | 83 | 0 | 67 | 0.352 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 63 | 65 | 0 | 75 | 0.492 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 64 | 64 | 0 | 70 | 0.500 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 60 | 68 | 0 | 76 | 0.469 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 71 | 57 | 0 | 83 | 0.555 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 58 | 70 | 0 | 64 | 0.453 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 70 | 58 | 0 | 78 | 0.547 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 59 | 69 | 0 | 77 | 0.461 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 57 | 71 | 0 | 75 | 0.445 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 64 | 64 | 0 | 80 | 0.500 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 59 | 69 | 0 | 79 | 0.461 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 54 | 74 | 0 | 86 | 0.422 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 61 | 67 | 0 | 69 | 0.477 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 63 | 65 | 0 | 67 | 0.492 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 61 | 67 | 0 | 71 | 0.477 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 59 | 69 | 0 | 79 | 0.461 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 65 | 63 | 0 | 71 | 0.508 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 128 | 66 | 62 | 0 | 74 | 0.516 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 128 | 56 | 72 | 0 | 64 | 0.438 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 128 | 63 | 65 | 0 | 67 | 0.492 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 128 | 64 | 64 | 0 | 74 | 0.500 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 128 | 61 | 67 | 0 | 77 | 0.477 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 128 | 58 | 70 | 0 | 80 | 0.453 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 128 | 61 | 67 | 0 | 75 | 0.477 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 128 | 60 | 68 | 0 | 84 | 0.469 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 4096 | 297.8 | 322.5 | 273.0 |
| turn20 | 4096 | 516.2 | 585.9 | 446.6 |
| turn30 | 3392 | 750.7 | 867.5 | 633.9 |
| turn40 | 1076 | 807.1 | 994.5 | 619.7 |
| turn50 | 116 | 829.3 | 1041.6 | 617.0 |
| turn60 | 10 | 914.2 | 1023.5 | 804.8 |
| turn80 | 2 | 940.0 | 997.5 | 882.5 |
| turn100 | 0 | – | – | – |
| turn125 | 0 | – | – | – |
| turn150 | 0 | – | – | – |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 2048 | 75.0 | 553.7 | 111.1 | 0.513 | 520.7 | 3.5 | 19.1 | 99.9 | 5.4 | 1.156 | 0.001 | 0.534 | 1.6 | 1.393 | 11.1 | 5.1 | 1.003 | 0.0 | 0.0 | 0.504 |
| Dynamo | 2048 | 200.0 | 914.4 | 176.0 | 417.5 | 335.3 | 2.2 | 28.0 | 108.2 | 5.9 | 1.8 | 1.193 | 0.821 | 0.0 | 2.1 | 14.8 | 5.9 | 0.811 | 0.0 | 0.0 | 0.490 |
| MultiTasker | 2048 | 75.0 | 1243.0 | 259.8 | 16.4 | 113.6 | 0.757 | 32.4 | 97.2 | 4.5 | 2.7 | 0.047 | 0.386 | 0.791 | 2.4 | 14.8 | 3.9 | 0.353 | 0.0 | 0.0 | 0.503 |
| Schemer | 2048 | 45.0 | 807.6 | 135.6 | 517.0 | 372.5 | 2.5 | 495.8 | 102.5 | 6.1 | 1.5 | 1.477 | 0.774 | 0.0 | 2.1 | 14.6 | 6.3 | 0.840 | 0.0 | 0.0 | 0.497 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 4073 | 0.343 |
| energyTrailerWonFromTurn40 | 1076 | 0.123 |
| energyTrailerWonFromTurn60 | 10 | 0.200 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 1431 | 0.0 | -11.5 | 0.298 |
| Mind Scramble | 2626 | 0.0 | 0.0 | 0.382 |
| Position Swap | 2374 | 0.0 | 23.0 | 0.624 |
| Sludge Alert | 2004 | 0.0 | 11.5 | 0.479 |
| Small Snatcher | 2200 | 86.0 | 0.0 | 0.420 |
| Sneaky Thief | 1471 | 175.4 | 0.0 | 0.449 |
| Super Shield | 2911 | 0.0 | 0.0 | 0.402 |
| Total Confusion | 1322 | 0.0 | 0.0 | 0.401 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 0
- longestFinished: 91
- matchesWithThreeOrMoreUnderfundedFinishVisits: 325
