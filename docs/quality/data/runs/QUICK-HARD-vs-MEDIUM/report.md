# Balance run · QUICK-HARD-vs-MEDIUM

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), HARD against MEDIUM on both teams and seats, cap 1000 individual turns.

Rules: `{name=QUICK, winningEnergy=1100, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=12, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=2/3/5/6/8/9, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=2, cardTrade=0}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (HARD seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2048 | 2048 | 1118 | 0.546 | 0.524 | 0.567 |
| team SCARER | 1024 | 1024 | 524 | 0.512 | 0.481 | 0.542 |
| class Dasher | 512 | 512 | 265 | 0.518 | 0.474 | 0.561 |
| moving first | 1024 | 1024 | 628 | 0.613 | 0.583 | 0.643 |
| moving second | 1024 | 1024 | 490 | 0.479 | 0.448 | 0.509 |
| team LAUGHER | 1024 | 1024 | 594 | 0.580 | 0.550 | 0.610 |
| class Dynamo | 512 | 512 | 288 | 0.563 | 0.519 | 0.605 |
| class MultiTasker | 512 | 512 | 289 | 0.564 | 0.521 | 0.607 |
| class Schemer | 512 | 512 | 276 | 0.539 | 0.496 | 0.582 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 276 | 566 | 182 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
QUICK-HARD-vs-MEDIUM | 2048 | 100.00 | 100.00 | 35 | 47 | 80 |  46.9  52.7  53.3  47.1 | 46.6 | 56.7 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 2044 | 99.8 |
| 100 | 2048 | 100.0 |
| 150 | 2048 | 100.0 |
| 200 | 2048 | 100.0 |
| 300 | 2048 | 100.0 |
| 500 | 2048 | 100.0 |
| 1000 | 2048 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 35.5 | 35 | 47 | 80 | 35 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 768 | 360 | 0 | 0.469 | 0.469 | 128 |
| Dynamo | 768 | 405 | 0 | 0.527 | 0.527 | 128 |
| MultiTasker | 768 | 409 | 0 | 0.533 | 0.533 | 128 |
| Schemer | 768 | 362 | 0 | 0.471 | 0.471 | 128 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 256 | 131 | 0.512 |
| Cragvolt (Dynamo, SCARER, start 300) | 256 | 125 | 0.488 |
| Flintzip (Dasher, LAUGHER, start 50) | 256 | 117 | 0.457 |
| Flintzip (Dasher, SCARER, start 50) | 256 | 96 | 0.375 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 256 | 148 | 0.578 |
| Mothimble (MultiTasker, SCARER, start 100) | 256 | 120 | 0.469 |
| Popcoil (Dynamo, LAUGHER, start 100) | 256 | 147 | 0.574 |
| Popcoil (Dynamo, SCARER, start 100) | 256 | 130 | 0.508 |
| Rusebud (Schemer, LAUGHER, start 70) | 256 | 149 | 0.582 |
| Rusebud (Schemer, SCARER, start 70) | 256 | 114 | 0.445 |
| Skimfin (Dasher, LAUGHER, start 100) | 256 | 140 | 0.547 |
| Skimfin (Dasher, SCARER, start 100) | 256 | 135 | 0.527 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 256 | 141 | 0.551 |
| Tinkettle (MultiTasker, SCARER, start 50) | 256 | 128 | 0.500 |
| Vesperix (Schemer, LAUGHER, start 20) | 256 | 121 | 0.473 |
| Vesperix (Schemer, SCARER, start 20) | 256 | 106 | 0.414 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 954 | 0.466 | 0.466 |
| LAUGHER | 1094 | 0.534 | 0.534 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 1162 | 886 | 0.567 | 0.567 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1024 | 458 | 352 | 214 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 34 | 30 | 0 | 36 | 0.531 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 27 | 37 | 0 | 37 | 0.422 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 27 | 37 | 0 | 39 | 0.422 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 22 | 42 | 0 | 30 | 0.344 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 34 | 0.438 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 21 | 43 | 0 | 35 | 0.328 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 46 | 18 | 0 | 32 | 0.719 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 26 | 38 | 0 | 28 | 0.406 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 36 | 0.500 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 40 | 24 | 0 | 24 | 0.625 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 35 | 0.547 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 44 | 0.438 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 38 | 0.500 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 33 | 31 | 0 | 33 | 0.516 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 25 | 39 | 0 | 45 | 0.391 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 41 | 23 | 0 | 35 | 0.641 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 37 | 0.453 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 34 | 30 | 0 | 40 | 0.531 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 36 | 0.438 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 25 | 39 | 0 | 41 | 0.391 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 29 | 0.484 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 34 | 0.438 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 34 | 0.500 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 40 | 0.500 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 20 | 44 | 0 | 32 | 0.313 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 35 | 0.453 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 39 | 0.484 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 25 | 39 | 0 | 41 | 0.391 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 41 | 0.484 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 40 | 0.438 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 24 | 40 | 0 | 48 | 0.375 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2048 | 302.1 | 323.4 | 280.8 |
| turn20 | 2048 | 528.4 | 592.9 | 464.0 |
| turn30 | 1695 | 757.0 | 869.6 | 644.3 |
| turn40 | 504 | 815.2 | 995.6 | 634.8 |
| turn50 | 45 | 806.2 | 1010.4 | 602.0 |
| turn60 | 4 | 836.4 | 942.3 | 730.5 |
| turn80 | 1 | 1000.0 | 1113.0 | 887.0 |
| turn100 | 0 | – | – | – |
| turn125 | 0 | – | – | – |
| turn150 | 0 | – | – | – |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1024 | 75.0 | 562.2 | 109.3 | 2.1 | 508.3 | 3.4 | 16.3 | 93.3 | 5.5 | 1.142 | 0.006 | 0.513 | 1.7 | 1.5 | 11.2 | 5.1 | 1.001 | 0.0 | 0.0 | 0.420 |
| Dynamo | 1024 | 200.0 | 915.0 | 176.1 | 381.1 | 333.3 | 2.2 | 22.9 | 96.9 | 5.9 | 1.7 | 1.089 | 0.786 | 0.0 | 2.1 | 14.7 | 5.9 | 0.752 | 0.0 | 0.0 | 0.470 |
| MultiTasker | 1024 | 75.0 | 1274.3 | 261.1 | 31.4 | 114.6 | 0.764 | 26.4 | 76.8 | 4.6 | 2.7 | 0.090 | 0.458 | 1.004 | 2.4 | 14.4 | 3.7 | 0.345 | 0.0 | 0.0 | 0.456 |
| Schemer | 1024 | 45.0 | 805.7 | 140.2 | 470.3 | 353.8 | 2.4 | 449.1 | 90.9 | 6.1 | 1.6 | 1.344 | 0.719 | 0.0 | 2.2 | 14.5 | 6.4 | 0.800 | 0.0 | 0.0 | 0.512 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 2035 | 0.369 |
| energyTrailerWonFromTurn40 | 503 | 0.141 |
| energyTrailerWonFromTurn60 | 4 | 0.500 |

## Cards (swing on resolution, including trades)

|  | draws | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 730 | 0.0 | -11.7 | 0.267 |
| Mind Scramble | 1477 | 0.0 | 0.0 | 0.374 |
| Position Swap | 1741 | 0.0 | 20.5 | 0.576 |
| Sludge Alert | 980 | 0.0 | 11.8 | 0.470 |
| Small Snatcher | 447 | 89.2 | 0.0 | 0.333 |
| Sneaky Thief | 858 | 167.9 | 0.0 | 0.529 |
| Super Shield | 1698 | 0.0 | 0.0 | 0.393 |
| Total Confusion | 518 | 0.0 | 0.0 | 0.378 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 0
- longestFinished: 80
- matchesWithThreeOrMoreUnderfundedFinishVisits: 173
