package hotciv.standard;
import hotciv.framework.*;

public class GammaActionStrategy implements ActionStrategy {
    @Override
    public void performUnitAction(Game game, Position p) {
        Unit performativeUnit = game.getUnitAt(p);

        // Check which action has to be completed
        if (performativeUnit.getTypeString().equals(GameConstants.SETTLER)) {
            ((GameImpl)game).removeUnitAt(p);

            City newCity = new CityImpl(performativeUnit.getOwner());
            ((GameImpl)game).placeCityAt(p, newCity);

        }


    }
}
