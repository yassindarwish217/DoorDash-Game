#!/bin/sh
# Reproduces every Goal 04 difficulty measurement. Run from the repository root after `mvn compile`
# (or `mvn verify`). Each run writes summary.json and report.md under docs/ai/runs/<name>; the console
# table goes to docs/ai/results.txt. Outputs depend only on these arguments (byte-identical reruns).
# Seeds 1,000,001 onward were never used while designing or tuning the computer players
# (tuning used seeds 1-306 and 3,000,001-3,000,150 belong to the unit tests).
set -eu
SIM="java -cp ${CLASSES:-target/classes} game.sim.BalanceSimulator"
OUT=docs/ai/runs
FRESH=1000001
run() { name=$1; shift; echo "== $name: $*"; $SIM --label "$name" --out "$OUT/$name" "$@"; }

{
# Ladder: paired head-to-heads, desktop monster selection, each side on both teams and both seats.
for pair in "MEDIUM EASY" "HARD MEDIUM" "HARD EASY" "EASY CPU" "MEDIUM CPU" "HARD CPU"; do
  set -- $pair
  run versus-$1-$2 --rules CLASSIC --strategy $1 --versus $2 --design sampled --roster standard --blocks 500 --seed $FRESH --turn-cap 1000
done

# Every class on both teams: Hard against Medium over the class matrix with both rosters.
run matrix-HARD-MEDIUM --rules CLASSIC --strategy HARD --versus MEDIUM --design matrix --roster both --blocks 50 --seed $FRESH --turn-cap 1000

# Balance when both seats play the same level (Goal 03 targets, compare fresh-classic with CPU).
run self-EASY   --rules CLASSIC --strategy EASY   --design matrix --roster both --blocks 100 --seed $FRESH --turn-cap 1000
run self-MEDIUM --rules CLASSIC --strategy MEDIUM --design matrix --roster both --blocks 100 --seed $FRESH --turn-cap 1000
run self-HARD   --rules CLASSIC --strategy HARD   --design matrix --roster both --blocks 50  --seed $FRESH --turn-cap 1000
} | tee docs/ai/results.txt
