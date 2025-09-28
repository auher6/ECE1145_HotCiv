package hotciv.framework;

public interface ActionStrategy {
    public void performUnitAction(Game game, Position p);
    public boolean canUnitMove(Game game, Position p);
}
