package hotciv.standard;

import hotciv.framework.*;

import java.util.HashMap;

public class AlphaMapStrategy implements MapStrategy {

    public HashMap<Position, Tile> tileMap;
    public HashMap<Position, Unit> unitMap;
    public HashMap<Position, City> cityMap;
    private String[] layout;

    public AlphaMapStrategy () {
        this.layout =
                new String[]{
                "ohoooooooooooooo",  // row 0 (0,1) = h, others plains
                ".ooooooooooooooo", // row 1 (1,0) = ocean
                "ooMooooooooooooo", // row 2 (2,2) = mountains
                "oooooooooooooooo", // row 3
                "oooooooooooooooo", // row 4
                "oooooooooooooooo", // row 5
                "oooooooooooooooo", // row 6
                "oooooooooooooooo", // row 7
                "oooooooooooooooo", // row 8
                "oooooooooooooooo", // row 9
                "oooooooooooooooo", // row10
                "oooooooooooooooo", // row11
                "oooooooooooooooo", // row12
                "oooooooooooooooo", // row13
                "oooooooooooooooo", // row14
                "oooooooooooooooo"  // row15
        };
    }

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
        return theWorld;
    }


    @Override
    public HashMap<Position, Unit> defineUnits() {
        HashMap<Position, Unit> units = new HashMap<>();

        units.put(new Position(2, 0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        units.put(new Position(3, 2), new UnitImpl(GameConstants.LEGION, Player.BLUE));
        units.put(new Position(4, 3), new UnitImpl(GameConstants.SETTLER, Player.RED));

        return units;
    }

    @Override
    public HashMap<Position, City> defineCities() {
        HashMap<Position, City> cities = new HashMap<>();

        cities.put(new Position(4, 1), new CityImpl(Player.BLUE));
        cities.put(new Position(1, 1), new CityImpl(Player.RED));

        return cities;
    }
}
