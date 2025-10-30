package hotciv.standard;

import hotciv.framework.*;
// This is a hotfix for release 2.1
public class CityImpl implements City{

    //Private variables
    private Player owner;
    private int size = 1;
    private int treasury;
    private String production;
    private String workForceFocus;
    private int foodAmount;

    public CityImpl(Player owns)
    {
       owner = owns;
    }
    public Player getOwner() {
        return owner;
    }

    //Set city owner
    public void setOwner(Player newOwner)  { owner = newOwner; }

    public int getSize() {
        return size;
    }
    public void setSize(int s) { size = s;}
    public int getTreasury() {
        return treasury;
    }

    //Set the treasury balance
    public void setTreasury(int balance){treasury = balance;}

    public String getProduction() {
        return production;
    }

    //Set the production type for the city
    public void setProduction(String unitType){production = unitType;}

    public String getWorkforceFocus() {
        return workForceFocus;
    }

    //Set the workforce focus
    public void setWorkforceFocus(String balance){workForceFocus = balance;}

    public void addFoodAmount(int food){ foodAmount+= food;}
    public int getFoodAmount(){return foodAmount;}
    public void resetFoodAmount(){foodAmount = 0;}
}
