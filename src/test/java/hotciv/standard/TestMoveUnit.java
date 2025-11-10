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


    // Stacking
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

    // Terrain Type
    @Test
    public void TileIsMountain() {
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        Position from = new Position(2,1);
        Position to = new Position(2,2);
        ((GameImpl)game).placeUnitAt(from, redArcher);
        assertFalse("Mountain at 2,2", game.moveUnit(from, to));
    }

    @Test
    public void TileIsOcean() {
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        Position from = new Position(0,0);
        Position to = new Position(1,0);
        ((GameImpl)game).placeUnitAt(from, redArcher);
        assertFalse("Ocean at 1, 0", game.moveUnit(from, to));
    }

    @Test
    public void TileIsPassable() {
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        Position from = new Position(0,0);
        Position to = new Position(0,1);
        ((GameImpl)game).placeUnitAt(from, redArcher);
        assertTrue("Passable Tile at 0,1 (Hills)", game.moveUnit(from, to));
    }

    // Borders
    @Test
    public void MovingBeyondBorder() {
        Unit blueSettler = new UnitImpl(GameConstants.SETTLER, Player.BLUE);
        Position from = new Position(15,15);
        Position to = new Position(15,16);
        ((GameImpl)game).placeUnitAt(from, blueSettler);
        assertFalse("Moving out of border", game.moveUnit(from, to));
    }

    @Test
    public void MovingInsideBorder() {
        Unit blueSettler = new UnitImpl(GameConstants.SETTLER, Player.BLUE);
        Position from = new Position(15,15);
        Position to = new Position(15,14);
        ((GameImpl)game).placeUnitAt(from, blueSettler);
        assertTrue("Moving in border", game.moveUnit(from, to));
    }

    // Distance
    @Test
    public void DistanceOver1() {
        Unit redLegion = new UnitImpl(GameConstants.LEGION, Player.RED);
        Position from = new Position(10,10);
        Position to = new Position(10,12);
        ((GameImpl)game).placeUnitAt(from, redLegion);
        assertFalse("Distance over 1", game.moveUnit(from, to));
    }

    @Test
    public void DistanceIs0() {
        Unit redLegion = new UnitImpl(GameConstants.LEGION, Player.RED);
        Position from = new Position(10,10);
        Position to = new Position(10,10);
        ((GameImpl)game).placeUnitAt(from, redLegion);
        assertFalse("Distance is 0", game.moveUnit(from, to));
    }

    @Test
    public void DistanceIs1() {
        Unit redLegion = new UnitImpl(GameConstants.LEGION, Player.RED);
        Position from = new Position(10,10);
        Position to = new Position(11,11);
        ((GameImpl)game).placeUnitAt(from, redLegion);
        assertTrue("Distance is 1", game.moveUnit(from, to));
    }

    @Test
    public void DistanceIsNegative1() {
        Unit redLegion = new UnitImpl(GameConstants.LEGION, Player.RED);
        Position from = new Position(10,10);
        Position to = new Position(9,9);
        ((GameImpl)game).placeUnitAt(from, redLegion);
        assertTrue("Distance is -1", game.moveUnit(from, to));
    }

    // Unit at from tile
    @Test
    public void NoUnitAtFrom() {
        Position from = new Position(8,8);
        Position to = new Position(7,8);
        assertFalse("No Unit at From", game.moveUnit(from, to));
    }

    @Test
    public void UnitAtFrom() {
        Unit blueLegion = new UnitImpl(GameConstants.LEGION, Player.BLUE);
        Position from = new Position(8,8);
        Position to = new Position(7,8);
        ((GameImpl)game).placeUnitAt(from, blueLegion);
        assertTrue("Unit is at From", game.moveUnit(from, to));
    }

    // Unit has moves
    @Test
    public void UnitHasNoMoves() {
        Unit blueArcher = new UnitImpl(GameConstants.ARCHER, Player.BLUE);
        Position from = new Position(12,12);
        Position to = new Position(11,12);
        ((GameImpl)game).placeUnitAt(from, blueArcher);
        assertTrue("Unit moves once", game.moveUnit(from, to));
        assertFalse("Unit can't move again", game.moveUnit(to, from));
    }

    @Test
    public void UnitHasMoves() {
        Unit blueArcher = new UnitImpl(GameConstants.ARCHER, Player.BLUE);
        Position from = new Position(12,12);
        Position to = new Position(11,12);
        ((GameImpl)game).placeUnitAt(from, blueArcher);
        assertTrue("Unit moves once", game.moveUnit(from, to));
        game.endOfTurn();
        game.endOfTurn();
        assertTrue("Unit can move again", game.moveUnit(to, from));
    }

}
