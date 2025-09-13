package hotciv.standard;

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

    private Player playerInTurn = Player.RED;
    private int age = -4000;

    // Board construction variables
    private Tile[][] board = new Tile[16][16];
    private final String[] tileType = {
            GameConstants.PLAINS,
            GameConstants.OCEANS,
            GameConstants.FOREST,
            GameConstants.HILLS,
            GameConstants.MOUNTAINS
    };

  public void constructBoard(){
      // Board Constructor
      int k = 0;
      for (int i = 0; i < 16; i++) {
          for (int j = 0; j < 16; j++) {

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
  }
  public Tile getTileAt( Position p ) { return null; }
  public Unit getUnitAt( Position p ) { return null; }
  public City getCityAt( Position p ) { return null; }
  public Player getPlayerInTurn() { return playerInTurn; }
  public Player getWinner() {
      if(age >= -3000)
          return Player.RED;
      else
          return null;
  }
  public int getAge() { return age; }
  public boolean moveUnit( Position from, Position to ) {return false;}
  public void endOfTurn() {
      if(playerInTurn == Player.RED)
          playerInTurn = Player.BLUE;
      else if(playerInTurn == Player.BLUE) {
          age += 100;
          playerInTurn = Player.RED;
      }
  }
  public void changeWorkForceFocusInCityAt( Position p, String balance ) {getCityAt(p).setWorkforceFocus(balance);}
  public void changeProductionInCityAt( Position p, String unitType ) {getCityAt(p).setProduction(unitType);}
  public void performUnitActionAt( Position p ) {}
}
