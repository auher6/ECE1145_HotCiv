package hotciv.framework;
import hotciv.standard.*;
import java.util.HashMap;

public interface MapStrategy {
    HashMap<Position, TileImpl> createTileMap();
    HashMap<Position, UnitImpl> createUnitMap();
    HashMap<Position, CityImpl> createCityMap();
}
