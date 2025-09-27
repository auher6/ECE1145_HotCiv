package hotciv.framework;
import hotciv.standard.*;
import java.util.HashMap;

public interface MapStrategy {
    HashMap<Position, Tile> defineWorld();
    HashMap<Position, Unit> defineUnits();
    HashMap<Position, City> defineCities();
}
