package game.engine;

import java.util.List;

import static game.engine.GameEvent.Kind.*;

/** Nonnegative integer balances. Only generated rewards receive class bonuses. */
final class Energy {
    private final List<GameEvent> events;

    Energy(List<GameEvent> events) { this.events = events; }

    private void change(Player player, int balance, GameEvent.Kind kind, String reason) {
        events.add(new GameEvent(kind, player.getName(), player.getEnergy(), balance, reason));
        player.setEnergy(balance);
    }

    void pay(Player player) {
        change(player, player.getEnergy() - Constants.POWERUP_COST, PAYMENT, "Powerup");
    }

    void reward(Player player, int base, String reason) {
        if (base <= 0) throw new IllegalArgumentException("Expected a positive reward");
        long total = player.getEnergy() + player.getMonster().reward(base);
        change(player, (int) Math.min(Integer.MAX_VALUE, total), REWARD, reason);
    }

    private boolean blocked(Player target, String reason) {
        if (!target.shielded) return false;
        target.shielded = false;
        events.add(new GameEvent(BLOCK, target.getName(), 1, 0, reason));
        return true;
    }

    boolean lose(Player player, int amount, String reason) {
        if (amount <= 0) throw new IllegalArgumentException("Expected a positive penalty");
        if (blocked(player, reason)) return false;
        change(player, Math.max(0, player.getEnergy() - amount), LOSS, reason);
        return true;
    }

    /** Move only what can actually be debited and credited, with no gain bonus. */
    void transfer(Player from, Player to, int requested) {
        if (requested < 0 || from == to) throw new IllegalArgumentException("Invalid transfer");
        int amount = Math.min(requested, Math.min(from.getEnergy(), Integer.MAX_VALUE - to.getEnergy()));
        if (amount == 0 || blocked(from, "Transfer to " + to.getName())) return;
        change(from, from.getEnergy() - amount, TRANSFER, "To " + to.getName());
        change(to, to.getEnergy() + amount, TRANSFER, "From " + from.getName());
    }
}
