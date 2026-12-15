import csv, math, statistics as st
from collections import Counter
from pathlib import Path

def read(name):
    with Path(name).open() as f:
        return list(csv.DictReader(f))

def stats(a):
    print(len(a), 'mean median p95 max', round(st.mean(a),3), st.median(a),
          sorted(a)[math.ceil(.95*len(a))-1],max(a))

coverage=read('jacoco.csv')
for prefix in ['game.engine','game.gui','game']:
    rows=[r for r in coverage if r['PACKAGE'].startswith(prefix)]
    for key in ['LINE','BRANCH']:
        hit,miss=[sum(int(r[key+'_'+k]) for r in rows) for k in ['COVERED','MISSED']]
        print(prefix,key,hit,hit+miss,round(100*hit/(hit+miss),2))

matches=read('matches.csv')
for policy in ['cpu','roll']:
    rows=[r for r in matches if r['policy']==policy]
    assert [int(r['id']) for r in rows]==list(range(1000))
    won=[r for r in rows if r['winner']!='-']
    print(policy,'unfinished',len(rows)-len(won))
    for r in rows:
        assert len(r['dice'])+int(r['skips'])==int(r['turns'])+int(r['retries'])
        assert (int(r['turns'])==500 if r['winner']=='-' else
                any(int(r['pos'+k])==99 and int(r['end'+k])>=1000 for k in 'AB'))
    for t in [60,100,150,200,500]:
        done=[r for r in won if int(r['turns'])<=t]
        print(t,len(done),len(rows)-len(done),dict(Counter(r['winner'] for r in done)))
        if t!=150:
            values=[int(r['sum'+str(t)])/2 for r in rows if r['sum'+str(t)]]
            print('energy per player reaching checkpoint',len(values),round(st.mean(values),2))
    print('finished turns',end=' ')
    stats([int(r['turns']) for r in won])
    print('seat',Counter(r['seat'] for r in won),'team',Counter(r['team'] for r in won))
    for k in ['turns','paid','skips','retries','occupancyMismatchOnRetry']:
        print(k,sum(int(r[k]) for r in rows))
    print('draws',sum(len(r['cards']) for r in rows))
    for c in sorted(set(r['a'] for r in rows)):
        print(c,'wins / seats',sum(r['winner']==c for r in won),sum([r['a'],r['b']].count(c) for r in rows))
    for pair in sorted(set((r['a'],r['b']) for r in rows)):
        print(*pair,dict(Counter(r['seat'] for r in rows if (r['a'],r['b'])==pair)))
if Path('desktop.txt').exists():
    lines=Path('desktop.txt').read_text().splitlines()
    for p in ['computer','local']:
        a=[int(l.split()[-1])/1e6 for l in lines if l.startswith(p+' action')]
        if a:
            print(p,'roll handler ms',end=' ')
            stats(a)
