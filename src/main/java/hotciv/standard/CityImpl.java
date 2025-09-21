package hotciv.standard;

import hotciv.framework.*;

public class CityImpl implements City{

    //Private variables
    private Player owner;
    private int size = 1;
    private int treasury;
    private String production;
    private String workForceFocus;

    public CityImpl(Player owns)
    {
       owner = owns;
    }
    public Player getOwner() {
        return owner;
    }
    public int getSize() {
        return size;
    }
    public int getTreasury() {
        return treasury;
    }
    public void setTreasury(int balance){treasury = balance;}
    public String getProduction() {
        return production;
    }
    public void setProduction(String unitType){production = unitType;}
    public String getWorkforceFocus() {
        return workForceFocus;
    }
    public void setWorkforceFocus(String balance){workForceFocus = balance;}
}
