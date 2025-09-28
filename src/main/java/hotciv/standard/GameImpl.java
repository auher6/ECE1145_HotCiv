package hotciv.standard;
import java.util.HashMap;
import java.util.Map;

import hotciv.framework.*;

/** Skeleton implementation of HotCiv.
 
   This source code is from the book 
     "Flexible, Reliable Software:
       Using Patterns and Agile Development"
     published 2010 by CRC Press.
   Author: 
     Henrik B Christensen 
     Department of Computer Science
     Aarhus University
   
   Please visit http://www.baerbak.com/ for further information.

   Licensed under the Apache License, Version 2.0 (the "License");
   you may not use this file except in compliance with the License.
   You may obtain a copy of the License at
 
       http://www.apache.org/licenses/LICENSE-2.0
 
   Unless required by applicable law or agreed to in writing, software
   distributed under the License is distributed on an "AS IS" BASIS,
   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   See the License for the specific language governing permissions and
   limitations under the License.

*/

public class GameImpl implements Game {

    //Private variables
    private Player playerInTurn = Player.RED;
    private int age = -4000;

    // Maps/Matrices
    private Tile[][] board = new Tile[16][16];
    private Map<Position, Unit> unitMap = new HashMap<>();
    private Map<Position, City> cityMap = new HashMap<>();

    private AgingStrategy agingStrategy;
    private WinningStrategy winningStrategy;
    private MapStrategy mapStrategy;
    private ActionStrategy actionStrategy;

    // Default constructor (defaults to alphaCiv)
    public GameImpl() {
        this(new AlphaAgingStrategy(), new AlphaWinningStrategy(), new AlphaMapStrategy(), new AlphaActionStrategy());
    }

    // New constructor for direct injection
    public GameImpl(AgingStrategy agingStrategy, WinningStrategy winningStrategy, MapStrategy mapStrategy, ActionStrategy actionStrategy) {
        this.agingStrategy = agingStrategy;
        this.winningStrategy = winningStrategy;
        this.mapStrategy = mapStrategy;
        this.actionStrategy = actionStrategy;
        constructBoard();
    }

    //Creates the board we need with settlements and cities in the right spots
    //and of the right type
    public void constructBoard() {
        // AlphaCiv board setup
        int k = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 16; j++) {
                //Certain tiles need to be of different terrain types
                if (i == 0 && j == 1)
                    board[i][j] = new TileImpl(GameConstants.HILLS);
                else if (i == 1 && j == 0)
                    board[i][j] = new TileImpl(GameConstants.OCEANS);
                else if (i == 2 && j == 2)
                    board[i][j] = new TileImpl(GameConstants.MOUNTAINS);
                else
                    board[i][j] = new TileImpl(GameConstants.PLAINS);

            }
        }

        // Adding alphaCiv Units
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        unitMap.put(new Position(2, 0), redArcher);

        Unit blueLegion = new UnitImpl(GameConstants.LEGION, Player.BLUE);
        unitMap.put(new Position(3, 2), blueLegion);

        Unit redSettler = new UnitImpl(GameConstants.SETTLER, Player.RED);
        unitMap.put(new Position(4, 3), redSettler);

        // Adding the alpha civ cities
        City blueCity = new CityImpl(Player.BLUE);
        cityMap.put(new Position(4, 1), blueCity);

        City redCity = new CityImpl(Player.RED);
        cityMap.put(new Position(1, 1), redCity);
    }

    public Tile getTileAt(Position p) {
        return board[p.getRow()][p.getColumn()];
    }

    public Unit getUnitAt(Position p) {
        return unitMap.get(p);
    }

  public City getCityAt( Position p ) {
      return cityMap.get(p); }

  public Player getPlayerInTurn() { return playerInTurn; }
  public Player getWinner() {
      return winningStrategy.getWinner(this);
  }
  public int getAge() { return age; }
    public boolean moveUnit(Position from, Position to) {

        if (actionStrategy.canUnitMove(this, from)) {
            Unit moving_unit = getUnitAt(from);
            unitMap.put(to, moving_unit);
            return true;
        }
        else
            return false;

    }
  public void endOfTurn() {
        //Switch the player turn
      if(playerInTurn == Player.RED)
          playerInTurn = Player.BLUE;
      else if(playerInTurn == Player.BLUE) {
          age = agingStrategy.nextAge(age);
          playerInTurn = Player.RED;

          for (Map.Entry<Position, City> e : cityMap.entrySet()) {
              Position pos = e.getKey();
              City city    = e.getValue();

              // +6 production (treasury) each round
              ((CityImpl)city).setTreasury(city.getTreasury() + 6);

              String prod = city.getProduction();
              int treasury = city.getTreasury();

              // only spawn if the city tile is free (AlphaCiv often does this)
              boolean tileFree = (unitMap.get(pos) == null);

              if ("archer".equals(prod) && treasury >= 10 && tileFree) {
                  ((CityImpl)city).setTreasury(treasury - 10);
                  unitMap.put(pos, new UnitImpl(GameConstants.ARCHER, city.getOwner()));
              }
              else if ("legion".equals(prod) && treasury >= 15 && tileFree) {
                  ((CityImpl)city).setTreasury(treasury - 15);
                  unitMap.put(pos, new UnitImpl(GameConstants.LEGION, city.getOwner()));
              }
              else if ("settler".equals(prod) && treasury >= 30 && tileFree) {
                  ((CityImpl)city).setTreasury(treasury - 30);
                  unitMap.put(pos, new UnitImpl(GameConstants.SETTLER, city.getOwner()));
              }
          }
      }
  }
  public void changeWorkForceFocusInCityAt( Position p, String balance ) {((CityImpl)getCityAt(p)).setWorkforceFocus(balance);}
  public void changeProductionInCityAt( Position p, String unitType ) {((CityImpl)getCityAt(p)).setProduction(unitType);}
  public void performUnitActionAt( Position p ) {
    actionStrategy.performUnitAction(this, p);

  };

    //Utilized to place a unit at a specific position
  public void placeUnitAt(Position p, Unit n) {
        unitMap.put(p, n);
  }

  public void removeUnitAt(Position p) {
      unitMap.remove(p);
  }

  public void placeCityAt(Position p, City c) {
      cityMap.put(p, c);
  }
}