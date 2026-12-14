import game.engine.*;
import game.engine.cards.Card;
import game.engine.dataloader.DataLoader;
import game.engine.exceptions.InvalidMoveException;
import game.engine.monsters.Monster;
import java.io.*;
import java.util.*;

public class Matches {
    static String type(Monster m) { return m.getClass().getSimpleName(); }
    static String id(Monster m) { return m.getName().split(" ")[0]; }
    // Rebuild the recorded setup only in replay. Use the same player objects
    // as the board and preserve the order of the six stationed monsters.
    static void restore(Game g, String[] row) throws Exception {
        Map<String,Monster> roster = new HashMap<>();
        for (Monster m : DataLoader.readMonsters()) roster.put(id(m),m);
        String[] names=row[3].split("/");
        for (int i=0;i<2;i++) {
            var f=Game.class.getDeclaredField(i==0?"player":"opponent");
            f.setAccessible(true);
            f.set(g,roster.get(names[i]));
        }
        g.setCurrent(g.getPlayer());
        g.getAllMonsters().clear();
        for(int i=2;i<8;i++) g.getAllMonsters().add(roster.get(names[i]));
        g.getBoard().initializeBoard(DataLoader.readCells());
        List<Card> cards=DataLoader.readCards();
        Board.getCards().clear();
        for(char c:row[4].toCharArray()) Board.getCards().add(cards.get(c-'0'));
    }

    static String run(boolean powers,int n,String[] tape) throws Exception {
        Game g=new Game(Role.values()[n%2]);
        if(tape!=null) restore(g,tape);
        Monster a=g.getPlayer(), b=g.getOpponent();
        StringJoiner roster=new StringJoiner("/");
        roster.add(id(a)).add(id(b));
        for(Monster m:g.getAllMonsters()) roster.add(id(m));
        List<String> names=DataLoader.readCards().stream().map(Card::getName).toList();
        StringBuilder rolls=new StringBuilder(), cards=new StringBuilder();
        int turn=0,invalid=0,paid=0,frozen=0,stale=0;
        boolean used=false;
        StringJoiner energy=new StringJoiner(",");
        while(turn<500) {
            Monster m=g.getCurrent(), other=m==a?b:a;
            boolean skip=m.isFrozen();
            if(powers && !skip && !used && m.getEnergy()>=Constants.WINNING_ENERGY+Constants.POWERUP_COST) {
                g.usePowerup();
                paid++;
                used=true;
            }
            Board.setLastDrawnCard(null);
            boolean failed=false;
            int roll=0;
            try {
                if(tape==null || skip) g.playTurn();
                else {
                    // playTurn has no dice injection. Replay its two post-roll calls.
                    roll=tape[5].charAt(rolls.length())-'0';
                    g.getBoard().moveMonster(m,roll,other);
                    g.setCurrent(other);
                }
            } catch(InvalidMoveException ex) { failed=true; }
            if(skip) frozen++;
            else rolls.append(tape==null?g.getLastDiceRoll():roll);
            if(Board.getLastDrawnCard()!=null) cards.append(names.indexOf(Board.getLastDrawnCard().getName()));
            if(failed) {
                if(++invalid>10000) throw new AssertionError("retry limit");
                for(Monster p:List.of(a,b))
                    if(g.getBoard().getCellByIndex(p.getPosition()).getMonster()!=p) { stale++; break; }
                continue;
            }
            used=false;
            turn++;
            if(turn==60 || turn==100 || turn==200 || turn==500) energy.add(""+(a.getEnergy()+b.getEnergy()));
            if(g.getWinner()!=null) break;
        }
        Monster w=g.getWinner();
        String result=String.join(",",powers?"cpu":"roll",""+n,a.getOriginalRole().name(),roster.toString(),
            cards.toString(),rolls.toString(),type(a),type(b),""+turn,w==null?"-":type(w),
            w==null?"-":w.getOriginalRole().name(),w==null?"-":w==a?"1":"2",""+paid,""+invalid,
            ""+stale,""+frozen,""+a.getPosition(),""+b.getPosition(),""+a.getEnergy(),""+b.getEnergy());
        String[] checkpoints=energy.toString().split(",");
        for(int i=0;i<4;i++) result+=","+(i<checkpoints.length?checkpoints[i]:"");
        return result;
    }
    public static void main(String[] args) throws Exception {
        PrintStream out=System.out;
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));
        if(args.length>0) {
            try(var in=new BufferedReader(new FileReader(args[0]))) {
                in.readLine();
                int count=0;
                for(String line;(line=in.readLine())!=null;) {
                    String[] row=line.split(",",-1);
                    if(!run(row[0].equals("cpu"),Integer.parseInt(row[1]),row).equals(line))
                        throw new AssertionError(row[0]+row[1]);
                    count++;
                }
                out.println("Matched rows: "+count);
            }
            return;
        }
        out.println("policy,id,first,roster,cards,dice,a,b,turns,winner,team,seat,paid,retries,occupancyMismatchOnRetry,skips,posA,posB,endA,endB,sum60,sum100,sum200,sum500");
        for(boolean power:new boolean[]{true,false}) {
            long start=System.nanoTime();
            for(int n=0;n<1000;n++) out.println(run(power,n,null));
            System.err.println("powers="+power+" elapsed_ns="+(System.nanoTime()-start));
        }
    }
}
