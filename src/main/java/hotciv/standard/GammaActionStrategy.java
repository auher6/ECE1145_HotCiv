package hotciv.standard;
import hotciv.framework.*;

public class GammaActionStrategy implements ActionStrategy {
    @Override
    public void performUnitAction(Game game, Position p) {
        Unit performative_unit = game.getUnitAt(p);

        // Check which action has to be completed
        if (performative_unit.getTypeString().equals(GameConstants.SETTLER)) {
            ((GameImpl)game).removeUnitAt(p);
        }


    }
}
