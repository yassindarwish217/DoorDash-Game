#!/bin/sh
# Goal 10 final balance assessment on the tuned rules. Run from the project root after `mvn verify`.
# Fresh seed blocks start at 5000000 (never used for tuning). Every configuration plays the full
# class matrix on both rosters (standard and mirrored teams), with every pairing played from both
# seats on the same seed. Head-to-head runs also swap which team each computer level plays.
# The 1,000-turn cap only stops a runaway match for inspection; capped matches are never wins.
# Results: target/quality/runs/<run>/summary.json, then aggregated into docs/quality/data.
set -eu
SEED=${SEED:-5000000}
SELF_BLOCKS=${SELF_BLOCKS:-64}     # 64 blocks x 64 matches = 4,096 matches per Easy/Medium self-play run
VERSUS_BLOCKS=${VERSUS_BLOCKS:-16} # 16 x 128 = 2,048 matches per Medium-vs-Easy run
HARD_BLOCKS=${HARD_BLOCKS:-16}     # Hard runs: 16 x 64 = 1,024 self-play matches, 16 x 128 = 2,048 head-to-head
OUT=${OUT:-target/quality/runs}
mkdir -p "$OUT"
sim() {
  name=$1; shift
  echo "== $name" >&2
  java -Xmx2g -cp target/classes game.sim.BalanceSimulator --roster both --seed "$SEED" --turn-cap 1000 \
    --label "$name" --out "$OUT/$name" "$@" | tail -1
}
for mode in CLASSIC STRATEGY QUICK
do
  sim "$mode-self-EASY" --rules "$mode" --blocks "$SELF_BLOCKS" --strategy EASY
  sim "$mode-self-MEDIUM" --rules "$mode" --blocks "$SELF_BLOCKS" --strategy MEDIUM
  sim "$mode-self-HARD" --rules "$mode" --blocks "$HARD_BLOCKS" --strategy HARD
  sim "$mode-MEDIUM-vs-EASY" --rules "$mode" --blocks "$VERSUS_BLOCKS" --strategy MEDIUM --versus EASY
  sim "$mode-HARD-vs-EASY" --rules "$mode" --blocks "$HARD_BLOCKS" --strategy HARD --versus EASY
  sim "$mode-HARD-vs-MEDIUM" --rules "$mode" --blocks "$HARD_BLOCKS" --strategy HARD --versus MEDIUM
done
python3 -I docs/quality/tools/aggregate.py "$OUT" docs/quality/data
