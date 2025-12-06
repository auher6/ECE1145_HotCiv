package hotciv.standard;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
    private int redWins = 0;
    private int blueWins = 0;

    // Maps/Matrices
    private Map<Position, Tile> board = new HashMap<>();
    private Map<Position, Unit> unitMap = new HashMap<>();
    private Map<Position, City> cityMap = new HashMap<>();

    //Array list
    private List<GameObserver> observers = new ArrayList<>();

    //Different strategies
    private AgingStrategy agingStrategy;
    private WinningStrategy winningStrategy;
    private MapStrategy mapStrategy;
    private ActionStrategy actionStrategy;
    private BattleStrategy battleStrategy;
    private PopulationStrategy populationStrategy;
    private WorkForceStrategy workForceStrategy;

    // Default constructor (defaults to alphaCiv)
    //public GameImpl(AlphaCivFactory alphaCivFactory) {
    //    this(new AlphaAgingStrategy(), new AlphaWinningStrategy(), new AlphaMapStrategy(), new AlphaActionStrategy());
    //}

    // New constructor for direct injection
    public GameImpl(GameFactory gameFactory) {
        this.agingStrategy = gameFactory.createAgingStrategy();
        this.winningStrategy = gameFactory.createWinningStrategy();
        this.mapStrategy = gameFactory.createMapStrategy();
        this.actionStrategy = gameFactory.createActionStrategy();
        this.battleStrategy = gameFactory.createBattleStrategy();
        this.populationStrategy = gameFactory.createPopulationStrategy();
        this.workForceStrategy = gameFactory.createWorkForceStrategy();
        //constructBoard();
        this.board = mapStrategy.defineWorld();
        this.unitMap = mapStrategy.defineUnits();
        this.cityMap = mapStrategy.defineCities();
    }

    public Tile getTileAt(Position p) {
        return board.get(p);
    }

    public Unit getUnitAt(Position p) {
        return unitMap.get(p);
    }

    public City getCityAt( Position p ) { return cityMap.get(p); }

    public Map<Position, City> getCityMap() {
        return cityMap;
    }

    public int getPlayerWins(Player player){
        if(player == Player.RED)
            return redWins;
        else if(player == Player.BLUE)
            return blueWins;
        else
            return 0;
    }

    public void incrementPlayerWins(Player player){
        if(player == Player.RED)
            redWins++;
        else if(player == Player.BLUE)
            blueWins++;
    }

    public Player getPlayerInTurn() { return playerInTurn; }
  public Player getWinner() {
      return winningStrategy.getWinner(this);
  }
  public int getAge() { return age; }
    public boolean moveUnit(Position from, Position to) {
        Unit movingUnit = getUnitAt(from);
        Tile destinationTile = getTileAt(to);

        boolean isPassable = true;
        if (destinationTile != null && movingUnit != null) {
            String tileType = destinationTile.getTypeString();
            String unitType = movingUnit.getTypeString();

            if (!unitType.equals(GameConstants.UFO)) {
                if (tileType.equals(GameConstants.OCEANS) || tileType.equals(GameConstants.MOUNTAINS)) {
                    return false;
                }
            }
        }

        // Check to tile
        Unit to_unit = unitMap.get(to);
        Unit from_unit = unitMap.get(from);
        if (to_unit != null && (to_unit.getOwner() == from_unit.getOwner()))
            return false;

        // Checking Border
        if (to.getColumn() > 15 || to.getRow() > 15)
            return false;

        // Check Distance
        int x_dist = Math.abs(to.getColumn() - from.getColumn());
        int y_dist = Math.abs(to.getRow() - from.getRow());
        if (x_dist > 1 || y_dist > 1)
            return false;

        // Check for from unit
        if (from_unit == null)
                return false;

        // Check moveCount
        if (from_unit.getMoveCount() == 0)
            return false;

        if (actionStrategy.canUnitMove(this, from) ) {
            removeUnitAt(from);

            // Check for battle
            if (getUnitAt(to) != null) {
                boolean outcome = battleStrategy.battleOutcome(this, from, to, movingUnit);

                if (!outcome)
                    return false;
            }
            // Can move
            unitMap.put(to, movingUnit);
            ((UnitImpl)movingUnit).decrementMoveCount();
            //Observer notification
            notifyWorldChangedAt(from);
            notifyWorldChangedAt(to);
            return true;
        } else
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
              populationStrategy.increasePopulation(city);

              String prod = city.getProduction();
              int treasury = city.getTreasury();

              // only spawn if the city tile is free (AlphaCiv often does this)
              boolean tileFree = (unitMap.get(pos) == null);

              if ("archer".equals(prod) && treasury >= 10 && tileFree) {
                  ((CityImpl)city).setTreasury(treasury - 10);
                  unitMap.put(pos, new UnitImpl(GameConstants.ARCHER, city.getOwner()));
                  notifyWorldChangedAt(pos);
              }
              else if ("legion".equals(prod) && treasury >= 15 && tileFree) {
                  ((CityImpl)city).setTreasury(treasury - 15);
                  unitMap.put(pos, new UnitImpl(GameConstants.LEGION, city.getOwner()));
                  notifyWorldChangedAt(pos);
              }
              else if ("settler".equals(prod) && treasury >= 30 && tileFree) {
                  ((CityImpl)city).setTreasury(treasury - 30);
                  unitMap.put(pos, new UnitImpl(GameConstants.SETTLER, city.getOwner()));
                  notifyWorldChangedAt(pos);
              }
              else if ("ufo".equals(prod) && treasury >= 60 && tileFree) {
                  ((CityImpl)city).setTreasury(treasury - 60);
                  unitMap.put(pos, new UnitImpl(GameConstants.UFO, city.getOwner()));
                  notifyWorldChangedAt(pos);
              }
          }

          for(Map.Entry<Position, Unit> e : unitMap.entrySet()){
              Position p = e.getKey();
              Unit u = e.getValue();

              ((UnitImpl)u).resetMoveCount();
          }
      }
      //Observer notification
      notifyTurnEnds();
  }
  public void changeWorkForceFocusInCityAt( Position p, String balance ) {((CityImpl)getCityAt(p)).setWorkforceFocus(balance);}
  public void changeProductionInCityAt( Position p, String unitType ) {((CityImpl)getCityAt(p)).setProduction(unitType);}
  public void performUnitActionAt( Position p ) {
    actionStrategy.performUnitAction(this, p);
    notifyWorldChangedAt(p);

  }

  //Add a new observer our list for the game
  public void addObserver(GameObserver observer) {observers.add(observer);}

  //Notify observers when a focus is changed
  public void setTileFocus(Position position){notifyTileFocusChangedAt(position);}


    //Utilized to place a unit at a specific position
  public void placeUnitAt(Position p, Unit n) {
        unitMap.put(p, n);
        notifyWorldChangedAt(p);
  }

  public void removeUnitAt(Position p) {
      unitMap.remove(p);
      notifyWorldChangedAt(p);
  }

  public void placeCityAt(Position p, City c) {
      cityMap.put(p, c);
      notifyWorldChangedAt(p);
  }

  public void removeCityAt(Position p) { cityMap.remove(p);
      notifyWorldChangedAt(p);}

  public void setAge(int newAge) {
      this.age = newAge;
  }

  public void editBoard(Position p, Tile t) {
        board.put(p, t);
  }

  private void notifyWorldChangedAt(Position p) {
     for (GameObserver o : observers) {
         o.worldChangedAt(p);
     }
  }

  private void notifyTurnEnds() {
     for (GameObserver o : observers) {
          o.turnEnds(playerInTurn, age);
     }
  }

 private void notifyTileFocusChangedAt(Position p) {
     for (GameObserver o : observers) {
          o.tileFocusChangedAt(p);
        }
    }
 }