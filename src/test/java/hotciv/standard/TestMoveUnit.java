package hotciv.standard;

import hotciv.framework.*;

import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestMoveUnit {

    private Game game;

    /** Fixture for MoveUnit testing. */
    @Before
    public void setUp() {
        game = new GameImpl(new AlphaCivFactory());
    }


    @Test
    public void UnitAtToTile() {
        Unit redLegion = new UnitImpl(GameConstants.LEGION, Player.RED);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        Position from = new Position(8,8);
        Position to = new Position(7,8);
        ((GameImpl)game).placeUnitAt(to, redLegion);
        ((GameImpl)game).placeUnitAt(from, redArcher);
        assertFalse("Unit is at to", game.moveUnit(from, to));
    }
    @Test
    public void NoUnitAtToTile() {
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        Position from = new Position(8,8);
        Position to = new Position(7,8);
        ((GameImpl)game).placeUnitAt(from, redArcher);
        assertTrue("No Unit at to", game.moveUnit(from, to));
    }

}
