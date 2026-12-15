#!/usr/bin/env python3
"""Goal 10: combine the final-assessment runs into one machine-readable file and a readable table.

Usage: python3 -I docs/quality/tools/aggregate.py <runs dir> <output dir>
Each run directory holds the simulator's summary.json. Only the Python standard library is used.
Every run is reported; nothing is filtered, and unfinished or anomalous matches stay visible.
"""
import json
import math
import os
import sys

CLASSES = ["Dasher", "Dynamo", "MultiTasker", "Schemer"]
MODES = ["CLASSIC", "STRATEGY", "QUICK"]


def wilson(wins, n, z=1.96):
    if n == 0:
        return [None, None]
    p = wins / n
    d = 1 + z * z / n
    c = (p + z * z / (2 * n)) / d
    h = z * math.sqrt(p * (1 - p) / n + z * z / (4 * n * n)) / d
    return [round(c - h, 4), round(c + h, 4)]


def pct(x):
    return None if x is None else round(100 * x, 2)


def load(runs):
    out = {}
    for name in sorted(os.listdir(runs)):
        path = os.path.join(runs, name, "summary.json")
        if os.path.exists(path):
            with open(path, encoding="utf-8") as f:
                out[name] = json.load(f)
    return out


def row(name, s):
    cfg, comp = s["config"], s["completion"]
    n = comp["matches"]
    within = comp["finishedWithinTurns"]["150"]["finished"]
    lengths = comp["lengthTurns"]
    classes = {c: pct(s["classes"][c]["decisiveWinRate"]) for c in CLASSES}
    economy = s["economyPerAppearance"]
    r = {
        "run": name,
        "mode": cfg["rules"]["name"],
        "strategy": cfg["strategy"],
        "versus": cfg["versus"],
        "seedFirst": cfg["seedFirst"],
        "seedLast": cfg["seedLast"],
        "blocks": cfg["blocks"],
        "roster": cfg["roster"],
        "design": cfg["design"],
        "turnCap": cfg["turnCap"],
        "matches": n,
        "excludedAnomalies": comp["excludedAnomalies"],
        "invariantViolations": s["abnormal"]["invariantViolations"],
        "finished": comp["finished"],
        "unfinishedAtCap": comp["unfinishedAtCap"],
        "within150": within,
        "within150Percent": round(100 * within / n, 2),
        "meanTurns": lengths["finishedMean"],
        "medianTurns": lengths["finishedMedian"],
        "p95Turns": lengths["finishedP95"],
        "maxTurns": lengths["finishedMax"],
        "classDecisivePercent": classes,
        "classSpreadPoints": round(max(classes.values()) - min(classes.values()), 2),
        "scarerPercent": pct(s["teams"]["SCARER"]["decisiveRate"]),
        "firstSeatPercent": pct(s["seats"]["firstSeatDecisiveRate"]),
        "firstSeatCi95": wilson(s["seats"]["firstSeatWins"], s["seats"]["firstSeatWins"] + s["seats"]["secondSeatWins"]),
        "powersBoughtPerAppearance": {c: economy[c]["powersBought"] for c in CLASSES},
        # Strategy counts resolutions including trades instead of draws; both are kept as "uses".
        "cards": {k: {"uses": v.get("draws", v.get("resolutionsIncludingTrades")),
                      "meanEnergySwing": v["meanEnergySwing"], "meanPositionSwing": v["meanPositionSwing"],
                      "drawerDecisivePercent": pct(v["drawerDecisiveWinRate"])}
                  for k, v in s["cards"].items()},
        "energyProgression": {k: v["meanEnergyPerPlayer"] for k, v in s["energyProgression"].items()},
        "comebacks": {k: v["rate"] for k, v in s["comebacks"].items()},
    }
    st = s.get("strategies")
    if st:
        r["focusPercent"] = pct(st["focusDecisiveRate"])
        r["focusCi95"] = [st["rows"]["all"]["ci95Low"], st["rows"]["all"]["ci95High"]]
    return r


def pooled(summaries, names):
    """Pool class, team and seat results over several runs, weighting by their finished appearances."""
    wins = {c: 0 for c in CLASSES}
    games = {c: 0 for c in CLASSES}
    n = within = finished = scarer = first = 0
    for name in names:
        s = summaries[name]
        for c in CLASSES:
            x = s["classes"][c]
            wins[c] += x["wins"]
            games[c] += x["appearances"] - x["unfinishedAppearances"]
        comp = s["completion"]
        n += comp["matches"]
        finished += comp["finished"]
        within += comp["finishedWithinTurns"]["150"]["finished"]
        scarer += s["teams"]["SCARER"]["wins"]
        first += s["seats"]["firstSeatWins"]
    return {
        "runs": names,
        "matches": n,
        "finished": finished,
        "within150Percent": round(100 * within / n, 2) if n else None,
        "classDecisivePercent": {c: pct(wins[c] / games[c]) if games[c] else None for c in CLASSES},
        "classCi95": {c: wilson(wins[c], games[c]) for c in CLASSES},
        "scarerPercent": pct(scarer / finished) if finished else None,
        "firstSeatPercent": pct(first / finished) if finished else None,
        "firstSeatCi95": wilson(first, finished),
    }


def main(runs, out_dir):
    summaries = load(runs)
    rows = [row(k, v) for k, v in summaries.items()]
    total = sum(r["matches"] for r in rows)
    self_play = {m: [r["run"] for r in rows if r["mode"] == m and r["versus"] == "none"] for m in MODES}
    result = {
        "description": "Goal 10 final assessment. Fresh seeds, never used for tuning. Self-play runs use the full"
                       " class matrix on both rosters with paired seat swaps; head-to-head runs also swap which"
                       " team each strategy plays. Rates exclude mirror matches; unfinished matches are never wins.",
        "totalMatches": total,
        "totalUnfinished": sum(r["unfinishedAtCap"] for r in rows),
        "totalAnomalies": sum(r["excludedAnomalies"] + r["invariantViolations"] for r in rows),
        "pooledSelfPlay": {m: pooled(summaries, names) for m, names in self_play.items() if names},
        "runs": rows,
    }
    os.makedirs(out_dir, exist_ok=True)
    with open(os.path.join(out_dir, "assessment.json"), "w", encoding="utf-8") as f:
        json.dump(result, f, indent=2)
        f.write("\n")
    lines = ["| Run | Matches | Within 150 | Mean | Median | P95 | Max | Dasher | Dynamo | MultiTasker | Schemer"
             " | Scarer | First seat | Focus win (95% CI) | Unfinished | Anomalies |",
             "| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: |"]
    for r in rows:
        c = r["classDecisivePercent"]
        focus = "" if "focusPercent" not in r else "%.1f%% (%.1f–%.1f)" % (
            r["focusPercent"], 100 * r["focusCi95"][0], 100 * r["focusCi95"][1])
        lines.append("| %s | %d | %.2f%% | %.1f | %d | %d | %d | %.1f%% | %.1f%% | %.1f%% | %.1f%% | %.1f%% | %.1f%% | %s | %d | %d |" % (
            r["run"], r["matches"], r["within150Percent"], r["meanTurns"], r["medianTurns"], r["p95Turns"],
            r["maxTurns"], c["Dasher"], c["Dynamo"], c["MultiTasker"], c["Schemer"], r["scarerPercent"],
            r["firstSeatPercent"], focus, r["unfinishedAtCap"], r["excludedAnomalies"] + r["invariantViolations"]))
    lines.append("")
    lines.append("Pooled self-play (Easy, Medium and Hard together):")
    lines.append("")
    for m, p in result["pooledSelfPlay"].items():
        c = p["classDecisivePercent"]
        lines.append("- %s: %d matches, %.2f%% within 150, classes %s, Scarer %.1f%%, first seat %.1f%%" % (
            m, p["matches"], p["within150Percent"], " / ".join("%s %.1f%%" % (k, v) for k, v in c.items()),
            p["scarerPercent"], p["firstSeatPercent"]))
    lines.append("")
    lines.append("Total: %d matches, %d unfinished, %d anomalies." % (
        total, result["totalUnfinished"], result["totalAnomalies"]))
    with open(os.path.join(out_dir, "assessment.md"), "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")
    print("\n".join(lines))


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
