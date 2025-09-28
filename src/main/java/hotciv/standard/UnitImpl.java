package hotciv.standard;

import hotciv.framework.*;

public class UnitImpl implements Unit{

    //Private variables
    private String unitType;
    private Player owner;
    private int moveCount;
    private int attackStrength;
    private int defensiveStrength = 1;

    //Constructor
    public UnitImpl( String unit, Player user) {
        unitType = unit;
        owner = user;
    }

    public String getTypeString() {
        return unitType;
    }

    public Player getOwner() {
        return owner;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public int getDefensiveStrength() {
        return defensiveStrength;
    }

    public int getAttackingStrength() {
        return attackStrength;
    }

    public void doubleDefensiveStrength() {
        defensiveStrength *= 2;
    }

    public void halfDefensiveStrength() {
        defensiveStrength /= 2;
    }
}
