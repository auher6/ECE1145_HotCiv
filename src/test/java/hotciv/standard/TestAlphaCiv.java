package hotciv.standard;

import hotciv.framework.*;

import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

/** Skeleton class for AlphaCiv test cases

    Updated Oct 2015 for using Hamcrest matchers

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
public class TestAlphaCiv {
  private Game game;

  /** Fixture for alphaciv testing. */
  @Before
  public void setUp() {
      game = new GameImpl();
      ((GameImpl)game).constructBoard();
  }
  // FRS p. 455 states that 'Red is the first player to take a turn'.
  @Test
  public void shouldBeRedAsStartingPlayer() {
    assertThat(game, is(notNullValue()));
    // TODO: reenable the assert below to get started...
    assertThat(game.getPlayerInTurn(), is(Player.RED));
  }

  /** REMOVE ME. Not a test of HotCiv, just an example of what
      matchers the hamcrest library has... */
  @Test
  public void shouldDefinetelyBeRemoved() {
    // Matching null and not null values
    // 'is' require an exact match
    String s = null;
    assertThat(s, is(nullValue()));
    s = "Ok";
    assertThat(s, is(notNullValue()));
    assertThat(s, is("Ok"));

    // If you only validate substrings, use containsString
    assertThat("This is a dummy test", containsString("dummy"));

    // Match contents of Lists
    List<String> l = new ArrayList<String>();
    l.add("Bimse");
    l.add("Bumse");
    // Note - ordering is ignored when matching using hasItems
    assertThat(l, hasItems(new String[] {"Bumse","Bimse"}));

    // Matchers may be combined, like is-not
    assertThat(l.get(0), is(not("Bumse")));
  }
    //Tile at (1,0) must be of type ocean
    @Test
    public void tileAt_1_0ShouldBeOcean() {
        Position pos = new Position(1,0);
        assertThat(game.getTileAt(pos).getTypeString(),is(GameConstants.OCEANS));
    }

    //Tile at (0,1) must be of type hills
    @Test
    public void tileAt_0_1ShouldBeHills() {
        Position pos = new Position(0,1);
        assertThat(game.getTileAt(pos).getTypeString(),is(GameConstants.HILLS));
    }

    //Tile at (2,2) must be of type mountains
    @Test
    public void tileAt_2_2ShouldBeMountains() {
        Position pos = new Position(2,2);
        assertThat(game.getTileAt(pos).getTypeString(),is(GameConstants.MOUNTAINS));
    }

    //All other tile positions need to be of plains types
    @Test
    public void otherTilesShouldBePlains(){
      Position pos = new Position(5,5);
      assertThat(game.getTileAt(pos).getTypeString(), is((GameConstants.PLAINS)));
      pos = new Position(15,15);
      assertThat(game.getTileAt(pos).getTypeString(), is((GameConstants.PLAINS)));
    }

    //Need to start with a red archer at (2,0)
    @Test
    public void redArcherShouldBeAt_2_0() {
        Position pos = new Position(2,0);
        assertThat(game.getUnitAt(pos).getTypeString(), is(GameConstants.ARCHER));
        assertThat(game.getUnitAt(pos).getOwner(), is(Player.RED));
    }

    //Need to start with a blue legion at (3,2)
    @Test
    public void blueLegionShouldBeAt_3_2() {
        Position pos = new Position(3,2);
        assertThat(game.getUnitAt(pos).getTypeString(), is(GameConstants.LEGION));
        assertThat(game.getUnitAt(pos).getOwner(), is(Player.BLUE));
    }

    //Need to start with a red settler at (4,3)
    @Test
    public void redSettlerShouldBeAt_4_3() {
        Position pos = new Position(4,3);
        assertThat(game.getUnitAt(pos).getTypeString(), is(GameConstants.SETTLER));
        assertThat(game.getUnitAt(pos).getOwner(), is(Player.RED));
    }

    //The game age at start must be 4000 BC
    @Test
    public void gameStartsAt4000BC() {
      assertThat("Game should start at 4000BC (-4000)", game.getAge(), is(-4000));
    }

    //Every round, the game age should increase by 100
    @Test
    public void gameAdvances100YearsPerRound() {
      int ageInit = game.getAge();
      while (game.getAge() < -3900) {
          game.endOfTurn();
      }
      int ageNext = game.getAge();
      int ageDiff = ageNext - ageInit;
      assertThat("Game should advance 100 years per round", ageDiff, is(100));
    }

    //Red should win once the age 3000BC
    @Test
    public void redWinsAt3000BC() {
        while (game.getAge() < -3000) {
            game.endOfTurn();
        }
        assertThat("Year should be 3000 BC (-3000)", game.getAge(), is(-3000));
        assertThat(game.getWinner(), is(Player.RED));
    }

    //The attacker always beats the defender in alphaciv
    @Test
    public void attackerAlwaysWinsCombat() {
      // Move red unit to blue
        Unit redLegion = new UnitImpl(GameConstants.ARCHER, Player.RED);
        Unit blueSettler = new UnitImpl(GameConstants.SETTLER, Player.BLUE);
        ((GameImpl)game).placeUnitAt(new Position(6, 6), blueSettler);
        ((GameImpl)game).placeUnitAt(new Position(6, 7), redLegion);

        assertThat("Unit is Red Legion", game.getUnitAt(new Position(6, 7)), is(redLegion));
        game.moveUnit(new Position(6, 6), new Position(6, 7));
        assertThat("Should be attacking unit (blue settler)", game.getUnitAt(new Position(6, 7)), is(blueSettler));

    }

    //Settlers should not be able to perform actions yet
    @Test
    public void settlerActionsDoNothing() {
        // Settler Action does nothing
        Position pos = new Position(4,3);
        game.performUnitActionAt(pos);
        assertThat("No city should be built", game.getCityAt(pos), is(nullValue()));
    }

    //A red city should be placed at (1,1) on start
    @Test
    public void redCityAt_1_1() {
        assertThat(game.getCityAt(new Position(1,1)).getOwner(), is(Player.RED));
    }

    //A blue city should be places at (4,1) on start
    @Test
    public void blueCityAt_4_1() {
        assertThat(game.getCityAt(new Position(4,1)).getOwner(), is(Player.BLUE));
    }

    //The city population in alphaciv is always one
    @Test
    public void cityPopulationAlwaysOne(){
        Position pos = new Position(1, 1);
        assertThat((game.getCityAt(pos)).getSize(), is(1));
    }

    //Each round, the cities should produce six population
    @Test
    public void citiesProduceSixProductionPerRound(){
        Position pos = new Position(1, 1);
        int treasuryInit = (game.getCityAt(pos)).getTreasury();
        while (game.getAge() < -3900) {
            game.endOfTurn();
        }
        int treasuryNext = (game.getCityAt(pos)).getTreasury();
        int treasuryDiff = treasuryNext - treasuryInit;
        assertThat(treasuryDiff, is(6));
    }

    //Once a city has enough production a settler should be placed
    @Test
    public void cityCanSetProductionAndUnitIsPlacedWhenEnough(){
        Position pos = new Position(1, 1);
        while (game.getAge() < -3900) {
            game.endOfTurn();
        }
        ((CityImpl)(game.getCityAt(pos))).setProduction(GameConstants.SETTLER);

        while (game.getAge() < -3100) {
            game.endOfTurn();
        }

        assertThat(game.getUnitAt(pos).getTypeString(), is(GameConstants.SETTLER));
    }
}
