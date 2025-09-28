package hotciv.standard;

import hotciv.framework.ActionStrategy;
import hotciv.framework.Game;
import hotciv.framework.Position;

public class AlphaActionStrategy implements ActionStrategy {
    @Override
    public void performUnitAction(Game game, Position p) {
        return;
    }

    public boolean canUnitMove(Game game, Position p) {
        return true;
    }
}
