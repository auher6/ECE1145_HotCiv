package hotciv.standard;

import hotciv.framework.*;

import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestGammaCiv {
    private Game game;

    /** Fixture for alphaciv testing. */
    @Before
    public void setUp() {
        game = new GameImpl(new BetaAgingStrategy(), new BetaWinningStrategy(), new DeltaMapStrategy(), new GammaActionStrategy());
        ((GameImpl)game).constructBoard();
    }
    ///////////////////////////////////////////////////////
    // SETTLER TESTS
    ///////////////////////////////////////////////////////
    @Test
    public void removeUnitOnAction(){
        // Adding Blue Settler
        Unit blueSettler = new UnitImpl(GameConstants.SETTLER, Player.BLUE);
        ((GameImpl)game).placeUnitAt(new Position(6, 6), blueSettler);

        assertThat("Should be blue settler", game.getUnitAt(new Position(6, 6)), is(blueSettler));
        game.performUnitActionAt(new Position(6, 6));
        assertThat("Settler should be Gone", game.getUnitAt(new Position(6, 6)), is(nullValue()));
    }

    @Test
    public void cityBuiltBySettler(){
        Unit blueSettler = new UnitImpl(GameConstants.SETTLER, Player.BLUE);
        ((GameImpl)game).placeUnitAt(new Position(6, 6), blueSettler);
        game.performUnitActionAt(new Position(6, 6));

        assertNotNull("City Exists", game.getCityAt(new Position(6, 6)));
    }

    @Test
    public void cityOwnerBuiltBySettler(){
        Unit blueSettler = new UnitImpl(GameConstants.SETTLER, Player.BLUE);
        ((GameImpl)game).placeUnitAt(new Position(6, 6), blueSettler);
        game.performUnitActionAt(new Position(6, 6));

        assertThat("City Owned by Blue", game.getCityAt(new Position(6, 6)).getOwner(), is(Player.BLUE));
    }

    @Test
    public void citySizeIsOne(){
        Unit blueSettler = new UnitImpl(GameConstants.SETTLER, Player.BLUE);
        ((GameImpl)game).placeUnitAt(new Position(6, 6), blueSettler);
        game.performUnitActionAt(new Position(6, 6));

        assertThat("City Size is 1", game.getCityAt(new Position(6, 6)).getSize(), is(1));
    }

    ///////////////////////////////////////////////////////
    // ARCHER TESTS
    ///////////////////////////////////////////////////////

    @Test
    public void archerStrengthDoubled(){
        Position p = new Position(10, 10);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        ((GameImpl)game).placeUnitAt(p, redArcher);
        int oldStrength = game.getUnitAt(p).getDefensiveStrength();
        game.performUnitActionAt(p);

        assertThat("Archer has Double Defensive Strength", game.getUnitAt(p).getDefensiveStrength(), is(2*oldStrength));
    }

    @Test
    public void archerActionTwice(){
        Position p = new Position(10, 10);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        ((GameImpl)game).placeUnitAt(p, redArcher);
        int oldStrength = game.getUnitAt(p).getDefensiveStrength();
        game.performUnitActionAt(p);
        game.performUnitActionAt(p);

        assertThat("Archer Fortified and Unfortified", game.getUnitAt(p).getDefensiveStrength(), is(oldStrength));
    }

    @Test
    public void archerCanMove(){
        Position p = new Position(10, 10);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        ((GameImpl)game).placeUnitAt(p, redArcher);

        assertTrue("Archer Can Move", game.moveUnit(p, new Position(11, 11)));
    }

    @Test
    public void archerCantMove(){
        Position p = new Position(10, 10);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        ((GameImpl)game).placeUnitAt(p, redArcher);
        game.performUnitActionAt(p);

        assertFalse("Archer Can't Move", game.moveUnit(p, new Position(11, 11)));
    }

    @Test
    public void archerCanMoveAfterDoubleAction(){
        Position p = new Position(10, 10);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        ((GameImpl)game).placeUnitAt(p, redArcher);
        int oldStrength = game.getUnitAt(p).getDefensiveStrength();
        game.performUnitActionAt(p);
        game.performUnitActionAt(p);

        assertTrue("Archer Can Move After Double Action", game.moveUnit(p, new Position(11, 11)));
    }

}
