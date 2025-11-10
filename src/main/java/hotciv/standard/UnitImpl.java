package hotciv.standard;

import hotciv.framework.*;

public class UnitImpl implements Unit{

    //Private variables
    private String unitType;
    private Player owner;
    private int moveCount = 1;
    private int attackStrength;
    private int defensiveStrength = 1;

    //Constructor
    public UnitImpl( String unit, Player user) {
        unitType = unit;
        owner = user;

        if(unit.equals("archer")){
            attackStrength = 2;
            defensiveStrength = 3;
        }
        else if(unit.equals("legion")){
            attackStrength = 4;
            defensiveStrength = 2;
        }
        else if(unit.equals("settler")){
            attackStrength = 0;
            defensiveStrength = 3;
        }
        else if(unit.equals("ufo")){
            attackStrength = 1;
            defensiveStrength = 8;
            moveCount = 2;
        }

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

    public void decrementMoveCount() { moveCount--; }

    public void resetMoveCount() {
        if (unitType.equals(GameConstants.UFO))
            moveCount = 2;
        else
            moveCount = 1;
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
