package hotciv.standard;

import hotciv.framework.*;

import org.junit.*;

import javax.swing.*;

import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestGameObserver {

    private Game game;
    private GameObserverSpy obs;

    /** Fixture for alphaciv testing. */
    @Before
    public void setUp() {
        game = new GameImpl(new AlphaCivFactory());
        obs = new GameObserverSpy();
        game.addObserver(obs);

    }

    @Test
    public void shouldNotifyWhenTileFocusIsChanged(){
        //Change example focus
        Position p = new Position(0,2);
        game.setTileFocus(p);

        //Focus changed count should have increased
        assertEquals(1, obs.tileFocusChangedCount);
        //Tile focus should update
        assertEquals(p, obs.lastTileFocus);

        //Change example focus
        Position p2 = new Position(4,5);
        game.setTileFocus(p2);

        //Focus changed count should have increased
        assertEquals(2, obs.tileFocusChangedCount);
        //Tile focus should update
        assertEquals(p2, obs.lastTileFocus);
    }

    @Test
    public void shouldNotifyWhenTurnEnds(){
        game.endOfTurn();

        //End turn counter increase
        assertEquals(1, obs.turnEndsCount);
        //Last player should update
        assertEquals(Player.BLUE, obs.lastTurnPlayer);
        //Age starts at -4000
        assertEquals(-4000, obs.lastTurnAge);

        game.endOfTurn();

        //End turn counter increase
        assertEquals(2, obs.turnEndsCount);
        //Last player should update
        assertEquals(Player.RED, obs.lastTurnPlayer);
        //Age starts at -4000, 2 turns
        assertEquals(-3900, obs.lastTurnAge);

        game.endOfTurn();

        //End turn counter increase
        assertEquals(3, obs.turnEndsCount);
        //Last player should update
        assertEquals(Player.BLUE, obs.lastTurnPlayer);
        //Age starts at -4000, 2 turns
        assertEquals(-3900, obs.lastTurnAge);
    }

    @Test
    public void shouldNotifyWhenUnitIsMoved() {
        // Arrange: place an archer at (2,2)
        Position from = new Position(2,2);
        Position to = new Position(2,3);

        ((GameImpl)game).placeUnitAt(from, new UnitImpl(GameConstants.ARCHER, Player.RED));
        assertEquals(1, obs.worldChangedCount);
        obs.reset();

        // Act
        game.moveUnit(from, to);

        // Assert
        assertEquals(3, obs.worldChangedCount);  // one for from, one for to
        assertEquals(to, obs.lastWorldChangedPos); // last call should be the 'to' position
    }

    @Test
    public void shouldNotifyWhenUnitIsRemoved() {
        Position p = new Position(3,3);

        ((GameImpl)game).placeUnitAt(p, new UnitImpl(GameConstants.ARCHER, Player.RED));
        assertEquals(1, obs.worldChangedCount);
        obs.reset();

        ((GameImpl)game).removeUnitAt(p);

        assertEquals(1, obs.worldChangedCount);
        assertEquals(p, obs.lastWorldChangedPos);
    }

    @Test
    public void shouldNotifyWhenUnitIsPlaced() {
        Position p = new Position(4,4);
        obs.reset();

        ((GameImpl)game).placeUnitAt(p, new UnitImpl(GameConstants.LEGION, Player.BLUE));

        assertEquals(1, obs.worldChangedCount);
        assertEquals(p, obs.lastWorldChangedPos);
    }

    @Test
    public void shouldNotifyWhenCityIsRemoved() {
        Position p = new Position(5,5);
        ((GameImpl)game).placeCityAt(p, new CityImpl(Player.RED));
        obs.reset();

        ((GameImpl)game).removeCityAt(p);

        assertEquals(1, obs.worldChangedCount);
        assertEquals(p, obs.lastWorldChangedPos);
    }

    @Test
    public void shouldNotifyWhenCityIsPlaced() {
        Position p = new Position(6,6);
        obs.reset();

        ((GameImpl)game).placeCityAt(p, new CityImpl(Player.BLUE));

        assertEquals(1, obs.worldChangedCount);
        assertEquals(p, obs.lastWorldChangedPos);
    }

    @Test
    public void shouldNotifyWhenUnitAction() {
        Position p = new Position(7,7);

        ((GameImpl)game).placeUnitAt(p, new UnitImpl(GameConstants.ARCHER, Player.RED));
        obs.reset();

        game.performUnitActionAt(p);

        assertEquals(1, obs.worldChangedCount);
        assertEquals(p, obs.lastWorldChangedPos);
    }

    @Test
    public void shouldNotifyWhenUnitIsProduced() {
        Position cityPos = new Position(8,8);

        //Create a city that produces an archer
        ((GameImpl)game).placeCityAt(cityPos, new CityImpl(Player.RED));
        City c = game.getCityAt(cityPos);
        ((CityImpl)c).setProduction(GameConstants.ARCHER);
        ((CityImpl)c).setTreasury(10);

        obs.reset();

        //Two endOfTurn calls to trigger production of RED archer
        game.endOfTurn();
        game.endOfTurn();

        assertTrue(obs.worldChangedCount >= 1);
        assertEquals(cityPos, obs.lastWorldChangedPos);
    }

}
