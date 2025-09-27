package hotciv.standard;

import hotciv.framework.MapStrategy;
import hotciv.framework.Position;

import java.util.HashMap;

public class AlphaMapStrategy implements MapStrategy {

    @Override
    public HashMap<Position, TileImpl> createTileMap() {
        return null;
    }

    @Override
    public HashMap<Position, UnitImpl> createUnitMap() {
        return null;
    }

    @Override
    public HashMap<Position, CityImpl> createCityMap() {
        return null;
    }
}
