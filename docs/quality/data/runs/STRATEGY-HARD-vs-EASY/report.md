# Balance run · STRATEGY-HARD-vs-EASY

MATRIX design, BOTH roster, 16 blocks (seeds 5000000–5000015), HARD against EASY on both teams and seats, cap 1000 individual turns.

Rules: `{name=STRATEGY, winningEnergy=1800, powerupCost=350, slipPenalty=100, startingEnergy=-1, opposingDoorPenaltyPercent=100, finishRecharge=150, brakeChoice=true, resetSetback=30, dynamoGainPercent=150, multitaskerGainBonus=175, multitaskerMoves=1/2/3/3/4/5, multitaskerBoostDuration=2, schemerGainBonus=30, schemerSteal=125, schemerStationSteal=15, dasherMoves=1/2/3/5/6/7, dasherBoostMoves=3/6/9/12/15/18, dasherBoostDuration=4, extraSteps=0, cardTrade=80}`

- Individual turn: one completed turn (ROLL, plus MOVE or BRAKE when a choice is offered), including frozen skips, finish recharges and blocked rolls. A power purchase is part of the turn.
- Match length: number of the winning individual turn. Unfinished matches reached the cap and have no winner.
- 'of all' rates keep unfinished matches in the denominator; 'decisive' rates use finished matches.
- Mean, p95 and max length use finished matches only. Median over all treats unfinished as longer than the cap.
- Class rates exclude mirror matches. Pairs are the same seed and monsters with the seats swapped.

## Head to head (HARD seat's results)

|  | matches | finished | focusWins | focusDecisiveRate | ci95Low | ci95High |
|---|---:|---:|---:|---:|---:|---:|
| all | 2048 | 2048 | 1722 | 0.841 | 0.824 | 0.856 |
| team SCARER | 1024 | 1024 | 841 | 0.821 | 0.797 | 0.844 |
| class Dasher | 512 | 512 | 406 | 0.793 | 0.756 | 0.826 |
| moving first | 1024 | 1024 | 842 | 0.822 | 0.798 | 0.844 |
| moving second | 1024 | 1024 | 880 | 0.859 | 0.837 | 0.879 |
| team LAUGHER | 1024 | 1024 | 881 | 0.860 | 0.838 | 0.880 |
| class Dynamo | 512 | 512 | 434 | 0.848 | 0.814 | 0.876 |
| class MultiTasker | 512 | 512 | 439 | 0.857 | 0.824 | 0.885 |
| class Schemer | 512 | 512 | 443 | 0.865 | 0.833 | 0.892 |

| Seat swaps | focusWonBoth | split | focusLostBoth |
|---|---:|---:|---:|
| pairs | 732 | 258 | 34 |

## Completion

label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies
STRATEGY-HARD-vs-EASY | 2048 | 100.00 | 100.00 | 61 | 93 | 140 |  47.8  48.3  51.4  52.5 | 48.0 | 48.1 | 0

| Finished within | finished | percentOfAll |
|---|---:|---:|
| 60 | 978 | 47.8 |
| 100 | 2003 | 97.8 |
| 150 | 2048 | 100.0 |
| 200 | 2048 | 100.0 |
| 300 | 2048 | 100.0 |
| 500 | 2048 | 100.0 |
| 1000 | 2048 | 100.0 |

| Length | finishedMean | finishedMedian | finishedP95 | finishedMax | medianOfAll |
|---|---:|---:|---:|---:|---:|
| turns | 64.1 | 61 | 93 | 140 | 61 |

## Classes (mirror matches excluded)

|  | appearances | wins | unfinishedAppearances | winRateOfAll | decisiveWinRate | mirrorMatches |
|---|---:|---:|---:|---:|---:|---:|
| Dasher | 768 | 367 | 0 | 0.478 | 0.478 | 128 |
| Dynamo | 768 | 371 | 0 | 0.483 | 0.483 | 128 |
| MultiTasker | 768 | 395 | 0 | 0.514 | 0.514 | 128 |
| Schemer | 768 | 403 | 0 | 0.525 | 0.525 | 128 |

## Monsters (team as played, mirrors included)

|  | appearances | wins | decisiveWinRate |
|---|---:|---:|---:|
| Cragvolt (Dynamo, LAUGHER, start 300) | 256 | 133 | 0.520 |
| Cragvolt (Dynamo, SCARER, start 300) | 256 | 115 | 0.449 |
| Flintzip (Dasher, LAUGHER, start 50) | 256 | 124 | 0.484 |
| Flintzip (Dasher, SCARER, start 50) | 256 | 120 | 0.469 |
| Mothimble (MultiTasker, LAUGHER, start 100) | 256 | 131 | 0.512 |
| Mothimble (MultiTasker, SCARER, start 100) | 256 | 127 | 0.496 |
| Popcoil (Dynamo, LAUGHER, start 100) | 256 | 128 | 0.500 |
| Popcoil (Dynamo, SCARER, start 100) | 256 | 123 | 0.480 |
| Rusebud (Schemer, LAUGHER, start 70) | 256 | 139 | 0.543 |
| Rusebud (Schemer, SCARER, start 70) | 256 | 130 | 0.508 |
| Skimfin (Dasher, LAUGHER, start 100) | 256 | 131 | 0.512 |
| Skimfin (Dasher, SCARER, start 100) | 256 | 120 | 0.469 |
| Tinkettle (MultiTasker, LAUGHER, start 50) | 256 | 140 | 0.547 |
| Tinkettle (MultiTasker, SCARER, start 50) | 256 | 125 | 0.488 |
| Vesperix (Schemer, LAUGHER, start 20) | 256 | 138 | 0.539 |
| Vesperix (Schemer, SCARER, start 20) | 256 | 124 | 0.484 |

## Teams

|  | wins | rateOfAll | decisiveRate |
|---|---:|---:|---:|
| SCARER | 984 | 0.480 | 0.480 |
| LAUGHER | 1064 | 0.520 | 0.520 |

## First-player advantage

|  | firstSeatWins | secondSeatWins | firstSeatRateOfAll | firstSeatDecisiveRate |
|---|---:|---:|---:|---:|
| seats | 986 | 1062 | 0.481 | 0.481 |

| Seat swaps | pairs | sameMonsterWonBothSeats | firstSeatWonBoth | secondSeatWonBoth | oneUnfinished | bothUnfinished |
|---|---:|---:|---:|---:|---:|---:|
| pairs | 1024 | 766 | 110 | 148 | 0 | 0 |

## Matchups

|  | matches | scarerWins | laugherWins | unfinished | firstSeatWins | scarerDecisiveRate |
|---|---:|---:|---:|---:|---:|---:|
| Dasher (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 31 | 33 | 0 | 33 | 0.484 |
| Dasher (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 28 | 0.500 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 32 | 0.469 |
| Dasher (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 33 | 0.484 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 31 | 0.453 |
| Dasher (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 32 | 0.500 |
| Dasher (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 32 | 0.469 |
| Dasher (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 25 | 39 | 0 | 31 | 0.391 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 36 | 28 | 0 | 26 | 0.563 |
| Dynamo (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 34 | 30 | 0 | 36 | 0.531 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 28 | 36 | 0 | 30 | 0.438 |
| Dynamo (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 30 | 0.438 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 31 | 0.453 |
| Dynamo (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 25 | 39 | 0 | 29 | 0.391 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 30 | 34 | 0 | 34 | 0.469 |
| Dynamo (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 30 | 0.438 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 27 | 0.453 |
| MultiTasker (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 28 | 0.469 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 32 | 0.500 |
| MultiTasker (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 32 | 32 | 0 | 30 | 0.500 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 35 | 29 | 0 | 29 | 0.547 |
| MultiTasker (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 31 | 33 | 0 | 31 | 0.484 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 29 | 0.453 |
| MultiTasker (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 34 | 30 | 0 | 30 | 0.531 |
| Schemer (SCARER) vs Dasher (LAUGHER) [mirrored] | 64 | 36 | 28 | 0 | 30 | 0.563 |
| Schemer (SCARER) vs Dasher (LAUGHER) [standard] | 64 | 29 | 35 | 0 | 33 | 0.453 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [mirrored] | 64 | 33 | 31 | 0 | 27 | 0.516 |
| Schemer (SCARER) vs Dynamo (LAUGHER) [standard] | 64 | 37 | 27 | 0 | 33 | 0.578 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [mirrored] | 64 | 32 | 32 | 0 | 32 | 0.500 |
| Schemer (SCARER) vs MultiTasker (LAUGHER) [standard] | 64 | 28 | 36 | 0 | 32 | 0.438 |
| Schemer (SCARER) vs Schemer (LAUGHER) [mirrored] | 64 | 29 | 35 | 0 | 33 | 0.453 |
| Schemer (SCARER) vs Schemer (LAUGHER) [standard] | 64 | 30 | 34 | 0 | 32 | 0.469 |

## Energy progression (matches still running at each turn)

|  | matchesRunning | meanEnergyPerPlayer | eventualWinnerMean | eventualLoserMean |
|---|---:|---:|---:|---:|
| turn10 | 2048 | 297.2 | 275.2 | 319.2 |
| turn20 | 2048 | 451.0 | 436.8 | 465.3 |
| turn30 | 2046 | 586.2 | 633.4 | 539.0 |
| turn40 | 2017 | 765.4 | 913.0 | 617.8 |
| turn50 | 1727 | 940.7 | 1170.2 | 711.2 |
| turn60 | 1133 | 1019.8 | 1300.8 | 738.8 |
| turn80 | 336 | 1105.9 | 1452.4 | 759.4 |
| turn100 | 51 | 1096.8 | 1459.9 | 733.6 |
| turn125 | 8 | 990.3 | 1533.4 | 447.3 |
| turn150 | 0 | – | – | – |

## Economy per appearance

|  | appearances | startEnergy | doorGain | doorAndSockLoss | powerPayments | finishRecharge | rechargeTurns | stolenIn | stolenOut | rewardingDoors | damagingDoorsAndSocks | powersBought | allyPowers | boostedMoves | cardsDrawn | movementChoices | brakesChosen | underfundedFinishVisits | lapsFromFinish | blockedRolls | frozenSkips |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Dasher | 1024 | 75.0 | 753.7 | 274.1 | 370.5 | 1274.7 | 8.5 | 25.4 | 121.1 | 6.7 | 3.0 | 1.059 | 0.773 | 4.8 | 2.3 | 16.5 | 7.0 | 1.138 | 0.0 | 0.035 | 0.565 |
| Dynamo | 1024 | 200.0 | 1506.0 | 422.5 | 410.8 | 529.5 | 3.5 | 37.7 | 157.8 | 9.2 | 4.3 | 1.174 | 1.037 | 0.0 | 3.3 | 23.8 | 9.4 | 0.742 | 0.0 | 0.079 | 0.544 |
| MultiTasker | 1024 | 75.0 | 2545.6 | 451.4 | 733.8 | 253.9 | 1.7 | 36.9 | 216.0 | 8.9 | 4.7 | 2.1 | 0.794 | 5.3 | 3.3 | 23.9 | 8.0 | 0.476 | 0.0 | 0.092 | 0.535 |
| Schemer | 1024 | 45.0 | 1300.6 | 392.6 | 579.3 | 601.9 | 4.0 | 556.0 | 154.4 | 9.1 | 4.1 | 1.7 | 0.945 | 0.0 | 3.3 | 23.1 | 9.3 | 0.769 | 0.0 | 0.092 | 0.546 |

## Comebacks

|  | matches | rate |
|---|---:|---:|
| energyTrailerWonFromTurn20 | 2033 | 0.507 |
| energyTrailerWonFromTurn40 | 2012 | 0.293 |
| energyTrailerWonFromTurn60 | 1130 | 0.183 |

## Cards (swing on resolution, including trades)

|  | resolutionsIncludingTrades | meanEnergySwing | meanPositionSwing | drawerDecisiveWinRate |
|---|---:|---:|---:|---:|
| Contamination Code | 1117 | 70.5 | -3.5 | 0.534 |
| Mind Scramble | 1949 | 75.1 | 0.0 | 0.491 |
| Position Swap | 2272 | 10.7 | 32.9 | 0.589 |
| Sludge Alert | 1471 | 4.7 | 27.1 | 0.542 |
| Small Snatcher | 867 | 92.1 | 0.0 | 0.463 |
| Sneaky Thief | 1191 | 174.6 | 0.0 | 0.519 |
| Super Shield | 2431 | 4.3 | 0.0 | 0.486 |
| Total Confusion | 1016 | 73.6 | 0.0 | 0.429 |

## Abnormal outcomes

- invariantViolations: 0
- examples: []
- unfinishedAtCap: 0
- longerThan150: 0
- longestFinished: 140
- matchesWithThreeOrMoreUnderfundedFinishVisits: 309
