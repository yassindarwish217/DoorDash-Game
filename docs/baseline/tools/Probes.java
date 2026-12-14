import game.engine.*;
import game.engine.cells.*;
import game.engine.cards.*;
import game.engine.monsters.*;
import game.engine.exceptions.*;

public class Probes {
    static final Role S=Role.SCARER, L=Role.LAUGHER;
    static void check(String name,boolean ok){
        if(!ok) throw new AssertionError(name);
        System.err.println("observed: "+name);
    }
    public static void main(String[] args) throws Exception {
        Game g=new Game(S);
        Board board=g.getBoard();
        for(int i=0;i<100;i++)
            checkCell(board,i);
        System.err.println("100 serpentine mappings match");
        Monster a=new Schemer("A","",S,100);
        Monster b=new Dasher("B","",L,100);
        // Reproduce occupancy through legal movement: conveyor 6 -> 31.
        Monster mover=new Dynamo("C","",S,100);
        board.moveMonster(b,3,mover);
        DoorCell door=(DoorCell)board.getCellByIndex(31);
        check("transport to 31 leaves fresh door occupied",b.getPosition()==31 && door.getMonster()==b && !door.isActivated());
        mover.setPosition(30);
        mover.setRole(door.getRole());
        try {
            board.moveMonster(mover,1,b);
            throw new AssertionError();
        } catch(InvalidMoveException expected){
            check("rejected 30 -> 31 restores position but energizes 100 -> "+mover.getEnergy()+
                    ", activates and overwrites occupant",mover.getPosition()==30 && mover.getEnergy()==100+2*door.getEnergy()
                    && door.isActivated() && door.getMonster()==mover);
        }
        Monster d=new Dynamo("D","",S,2000), m=new MultiTasker("M","",S,2000);
        g.setCurrent(d);
        g.usePowerup();
        check("Dynamo paid 1000",d.getEnergy()==1000);
        g.setCurrent(m);
        g.usePowerup();
        check("MultiTasker paid 300",m.getEnergy()==1700);
        m.setFrozen(true);
        g.usePowerup();
        check("repeat and frozen power accepted",m.getEnergy()==1400);
        d.alterEnergy(-100);m.alterEnergy(-100);a.alterEnergy(-100);
        check("-100 yields Dynamo -200, MultiTasker +100, Schemer -90",
            d.getEnergy()==800 && m.getEnergy()==1500 && a.getEnergy()==10);
        new EnergyStealCard("","",1,50).performAction(b,m);
        check("50 theft gave recipient 50 AND victim 150",b.getEnergy()==150 && m.getEnergy()==1650);
        var deck=Board.getCards();
        var stationed=Board.getStationedMonsters();
        Board.setLastDrawnCard(Board.drawCard());
        Game second=new Game(L);
        check("new game replaces global deck and roster but retains last draw",
            deck!=Board.getCards() && stationed!=Board.getStationedMonsters() && Board.getLastDrawnCard()!=null);
        int before=Board.getCards().size();
        board.getCellByIndex(4).onLand(a,b);
        check("old board consumes new game's deck",Board.getCards().size()==before-1);
        Monster p=second.getPlayer();
        while(p.getEnergy()<2000) p.setEnergy(2000);
        p.setPosition(99);
        check("winner exists",second.getWinner()==p);
        int initial=p.getEnergy(); second.usePowerup();
        check("accepted power after win",p.getEnergy()<initial);
        p.setFrozen(true);
        second.playTurn();
        check("advanced turn after win",second.getCurrent()!=p);
    }
    static void checkCell(Board board,int i) {
        if(board.getCellByIndex(i)!=board.getBoardCells()[i/10][i/10%2==0?i%10:9-i%10])
            throw new AssertionError(i);
    }
}
