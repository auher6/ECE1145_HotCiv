package hotciv.standard;

import hotciv.framework.*;

import java.util.HashMap;

public class DeltaMapStrategy implements MapStrategy {

    //Hashmaps to store our structures and their position
    public HashMap<Position, Tile> tileMap;
    public HashMap<Position, Unit> unitMap;
    public HashMap<Position, City> cityMap;
    private String[] layout;

    public DeltaMapStrategy () {
        //Defies te terrain types on 16x16 grid
        this.layout =
                new String[] {
                        "...ooMooooo.....",
                        "..ohhoooofffoo..",
                        ".oooooMooo...oo.",
                        ".ooMMMoooo..oooo",
                        "...ofooohhoooo..",
                        ".ofoofooooohhoo.",
                        "...ooo..........",
                        ".ooooo.ooohooM..",
                        ".ooooo.oohooof..",
                        "offfoooo.offoooo",
                        "oooooooo...ooooo",
                        ".ooMMMoooo......",
                        "..ooooooffoooo..",
                        "....ooooooooo...",
                        "..ooohhoo.......",
                        ".....ooooooooo..",
                };
    }

    //Take the layout and interpret the terrains, store in hashmap
    @Override
    public HashMap<Position,Tile> defineWorld() {
    // Basically we use a 'data driven' approach - code the
    // layout in a simple semi-visual representation, and
    // convert it to the actual Game representation.
        // Conversion...
        HashMap<Position, Tile> theWorld = new HashMap<Position,Tile>();
        String line;
        for ( int r = 0; r < GameConstants.WORLDSIZE; r++ ) {
            line = layout[r];
            for ( int c = 0; c < GameConstants.WORLDSIZE; c++ ) {
                char tileChar = line.charAt(c);
                String type = "error";
                if ( tileChar == '.' ) { type = GameConstants.OCEANS; }
                if ( tileChar == 'o' ) { type = GameConstants.PLAINS; }
                if ( tileChar == 'M' ) { type = GameConstants.MOUNTAINS; }
                if ( tileChar == 'f' ) { type = GameConstants.FOREST; }
                if ( tileChar == 'h' ) { type = GameConstants.HILLS; }
                Position p = new Position(r,c);
                theWorld.put(p, new TileImpl(type) {
                });
            }
        }
        //Returns populated hashmap
        return theWorld;
    }

    //Produces hashmap with the needed units
    @Override
    public HashMap<Position, Unit> defineUnits() {
        HashMap<Position, Unit> units = new HashMap<>();

        units.put(new Position(2, 0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        units.put(new Position(3, 2), new UnitImpl(GameConstants.LEGION, Player.BLUE));
        units.put(new Position(4, 3), new UnitImpl(GameConstants.SETTLER, Player.RED));

        //Returns populated hashmap
        return units;
    }

    //Produces hashmap with the needed cities
    @Override
    public HashMap<Position, City> defineCities() {
        HashMap<Position, City> cities = new HashMap<>();

        cities.put(new Position(4, 5), new CityImpl(Player.BLUE));
        cities.put(new Position(8, 12), new CityImpl(Player.RED));

        //Returns populated hashmap
        return cities;
    }
}
