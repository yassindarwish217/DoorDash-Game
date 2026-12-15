set -eu
for mode in STRATEGY QUICK CLASSIC
do
  for pair in MEDIUM:SELF:64 MEDIUM:EASY:12 HARD:EASY:1 HARD:MEDIUM:1
  do
    first=${pair%%:*}
    opponent=${pair#*:}
    opponent=${opponent%:*}
    set --
    if [ "$opponent" != SELF ]; then set -- --versus "$opponent"; fi
    java -Xmx512m -cp target/classes game.sim.BalanceSimulator --rules "$mode" --roster both \
      --blocks "${pair##*:}" --seed 982000 --strategy "$first" "$@" --out "target/modes/$mode-$first-$opponent"
  done
done
