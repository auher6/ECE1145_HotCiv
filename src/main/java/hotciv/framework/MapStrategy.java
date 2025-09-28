package hotciv.framework;
import hotciv.standard.*;
import java.util.HashMap;

public interface MapStrategy {
    //Used to create the hashmap for our tiles
    HashMap<Position, Tile> defineWorld();
    //Used to create the hashmap for our units
    HashMap<Position, Unit> defineUnits();
    //Used to create the hashmap for our cities
    HashMap<Position, City> defineCities();
}
