package hotciv.standard;

import hotciv.framework.*;

public class TileImpl implements Tile {

    //Private variables
    private String terrainType;

    //Accessor method
    public String getTypeString() {
        return terrainType;
    }

    //Setter method
    public void setTerrainType(String type){
        terrainType = type;
    }

    //Constructor with String of type in it
    public TileImpl(String type){
        terrainType = type;
    }
}
