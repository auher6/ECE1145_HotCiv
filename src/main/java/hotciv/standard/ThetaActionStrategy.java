package hotciv.standard;
import hotciv.framework.*;

public class ThetaActionStrategy implements ActionStrategy {
    @Override
    public void performUnitAction(Game game, Position p) {
        Unit performativeUnit = game.getUnitAt(p);

        // Check which action has to be completed
        if (performativeUnit.getTypeString().equals(GameConstants.SETTLER)) {
            ((GameImpl)game).removeUnitAt(p);

            City newCity = new CityImpl(performativeUnit.getOwner());
            ((GameImpl)game).placeCityAt(p, newCity);
        }
        else if(performativeUnit.getTypeString().equals(GameConstants.ARCHER)) {
            if (performativeUnit.getDefensiveStrength() == 3)
                ((UnitImpl)performativeUnit).doubleDefensiveStrength();
            else
                ((UnitImpl)performativeUnit).halfDefensiveStrength();
        }
        else if(performativeUnit.getTypeString().equals(GameConstants.UFO)) {
            Tile tile = game.getTileAt(p);
            City city = game.getCityAt(p);

            if (tile.getTypeString().equals(GameConstants.FOREST)) {
                // Convert forest to plains
                ((GameImpl)game).editBoard(p, new TileImpl(GameConstants.PLAINS));
            }
            else if (city != null && city.getSize() > 1) {
                ((CityImpl)city).setSize(city.getSize() - 1);
            }
            else if (city != null && city.getSize() == 1) {
                ((GameImpl)game).removeCityAt(p);
            }
        }
    }

    @Override
    public boolean canUnitMove(Game game, Position p) {
        Unit performativeUnit = game.getUnitAt(p);

        if(((UnitImpl)performativeUnit).getMoveCount() == 1 && !(performativeUnit.getTypeString().equals(GameConstants.UFO)))
            return false;
        else if(((UnitImpl)performativeUnit).getMoveCount() == 2 && (performativeUnit.getTypeString().equals(GameConstants.UFO)))
            return false;

        return !(performativeUnit.getDefensiveStrength() == 6);
    }
}
