#!/bin/sh
# Reproduces every Goal 03 balance run. Run from the repository root after `mvn compile`
# (or `mvn verify`). Each run writes summary.json and report.md under docs/balance/runs/<name>;
# the console table goes to docs/balance/results.txt (timings go to stderr only). Outputs depend only on the
# arguments below: the same command always writes byte-identical summary.json files.
set -eu
SIM="java -cp target/classes game.sim.BalanceSimulator"
OUT=docs/balance/runs
TRAIN=1            # seeds 1..300 were used while designing the Classic rules
FRESH=1000001      # validation seeds, never used for tuning
run() { name=$1; shift; echo "== $name: $*"; $SIM --label "$name" --out "$OUT/$name" "$@"; }

{
# Before: the Goal 02 rules on the training seeds and on the fresh seeds.
run baseline-original      --rules ORIGINAL --design matrix  --roster both --blocks 300  --seed $TRAIN --turn-cap 1000
run fresh-original         --rules ORIGINAL --design matrix  --roster both --blocks 300  --seed $FRESH --turn-cap 1000
run fresh-original-sampled --rules ORIGINAL --design sampled --roster standard --blocks 5000 --seed $FRESH --turn-cap 1000

# After: the Classic rules on the training seeds, then the fresh validation seeds.
run training-classic       --rules CLASSIC  --design matrix  --roster both --blocks 300  --seed $TRAIN --turn-cap 1000
run fresh-classic          --rules CLASSIC  --design matrix  --roster both --blocks 300  --seed $FRESH --turn-cap 1000
run fresh-classic-standard --rules CLASSIC  --design matrix  --roster standard --blocks 300 --seed $FRESH --turn-cap 1000
run fresh-classic-sampled  --rules CLASSIC  --design sampled --roster standard --blocks 5000 --seed $FRESH --turn-cap 1000

# Ablation: remove one Classic change at a time (fresh seeds).
run ablate-no-recharge     --rules CLASSIC --set finishRecharge=0 --design matrix --roster both --blocks 100 --seed $FRESH --turn-cap 1000
run ablate-no-brake        --rules CLASSIC --set brakeChoice=false --design matrix --roster both --blocks 100 --seed $FRESH --turn-cap 1000
run ablate-no-setback      --rules CLASSIC --set resetSetback=0 --design matrix --roster both --blocks 100 --seed $FRESH --turn-cap 1000
run ablate-original-classes --rules CLASSIC --set dynamoGainPercent=200 --set multitaskerGainBonus=200 --set multitaskerMoves=0/1/1/2/2/3 --set schemerGainBonus=10 --set schemerSteal=10 --set schemerStationSteal=10 --set dasherMoves=2/4/6/8/10/12 --set dasherBoostDuration=3 --design matrix --roster both --blocks 100 --seed $FRESH --turn-cap 1000
run ablate-recharge-sweep  --rules CLASSIC --sweep finishRecharge=50,100,150,200,300 --design matrix --roster both --blocks 100 --seed $FRESH --turn-cap 1000

# Robustness: every seat plays the same other strategy (fresh seeds).
for s in ROLL_ONLY ORIGINAL_CPU NO_BRAKE EAGER; do
  run strategy-$s --rules CLASSIC --strategy $s --design matrix --roster both --blocks 100 --seed $FRESH --turn-cap 1000
done

# Decisions matter: the CPU against simpler strategies, each on both teams and seats.
for s in ROLL_ONLY ORIGINAL_CPU NO_BRAKE EAGER; do
  run versus-$s --rules CLASSIC --strategy CPU --versus $s --design sampled --roster standard --blocks 2000 --seed $FRESH --turn-cap 1000
done
} | tee docs/balance/results.txt
