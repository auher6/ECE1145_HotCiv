package hotciv.framework;

public interface BattleStrategy {
    public boolean battleOutcome(Game game, Position attackP, Position defendP, Unit attackingUnit);
}
