package hotciv.standard;

import hotciv.framework.*;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.junit.Assert.assertThat;

public class TestThetaCiv {
    private GameImpl game;
    private WinningStrategy winStrat;

    /**
     * Fixture for thetaciv testing.
     */
    @Before
    public void setUp() {
        game = new GameImpl(new ThetaCivFactory());
    }

    @Test
    public void ufoReduceCityPop(){
        // Place a city with population > 1
        Position cityPos = new Position(5, 5);
        City city = new CityImpl(Player.RED);
        ((CityImpl)city).setSize(3);
        game.placeCityAt(cityPos, city);

        // Place a UFO at the city
        Unit ufo = new UnitImpl(GameConstants.UFO, Player.RED);
        game.placeUnitAt(cityPos, ufo);

        // Perform UFO action
        game.performUnitActionAt(cityPos);

        // City population should be reduced by 1
        assertThat(game.getCityAt(cityPos).getSize(), is(2));
    }

    @Test
    public void ufoRemoveCity(){
        // Place a city with population = 1
        Position cityPos = new Position(5, 5);
        City city = new CityImpl(Player.RED);
        ((CityImpl)city).setSize(1);
        game.placeCityAt(cityPos, city);

        // Place a UFO at the city
        Unit ufo = new UnitImpl(GameConstants.UFO, Player.RED);
        game.placeUnitAt(cityPos, ufo);

        // Verify city exists before action
        assertThat(game.getCityAt(cityPos), is(notNullValue()));

        // Perform UFO action
        game.performUnitActionAt(cityPos);

        // City should be removed
        assertThat(game.getCityAt(cityPos), is(nullValue()));
    }

    @Test
    public void ufoChangeTerrain(){
        // Place a UFO on a forest tile
        Position forestPos = new Position(5, 5);
        // Assuming the map has a forest at (0,0) or we need to set it up
        // You may need to adjust this based on your ThetaCivFactory map setup

        Unit ufo = new UnitImpl(GameConstants.UFO, Player.RED);
        game.placeUnitAt(forestPos, ufo);

        // Verify it's a forest before action
        assertThat(game.getTileAt(forestPos).getTypeString(), is(GameConstants.FOREST));

        // Perform UFO action
        game.performUnitActionAt(forestPos);

        // Terrain should change to plains
        assertThat(game.getTileAt(forestPos).getTypeString(), is(GameConstants.PLAINS));
    }

    @Test
    public void troopsMoveOnce(){
        // Place a regular unit (archer)
        Position startPos = new Position(2, 2);
        Position endPos = new Position(2, 3);
        Unit archer = new UnitImpl(GameConstants.ARCHER, Player.RED);
        game.placeUnitAt(startPos, archer);

        // Move the unit once - should succeed
        boolean firstMove = game.moveUnit(startPos, endPos);
        assertThat(firstMove, is(true));
        assertThat(game.getUnitAt(endPos), is(notNullValue()));

        // Try to move again in same turn - should fail (no move count left)
        Position thirdPos = new Position(2, 4);
        boolean secondMove = game.moveUnit(endPos, thirdPos);
        assertThat(secondMove, is(false));
    }

    @Test
    public void ufoMovesTwice(){
        // Place a UFO
        Position startPos = new Position(2, 2);
        Position secondPos = new Position(2, 3);
        Position thirdPos = new Position(2, 4);

        Unit ufo = new UnitImpl(GameConstants.UFO, Player.RED);
        game.placeUnitAt(startPos, ufo);

        // UFO should be able to move twice
        boolean firstMove = game.moveUnit(startPos, secondPos);
        assertThat(firstMove, is(true));
        assertThat(game.getUnitAt(secondPos), is(notNullValue()));

        // Second move should also succeed for UFO
        boolean secondMove = game.moveUnit(secondPos, thirdPos);
        assertThat(secondMove, is(true));
        assertThat(game.getUnitAt(thirdPos), is(notNullValue()));
    }

    // Iteration 7 ThetaCiv Tests
    @Test
    public void troopsMoveOnceMultipleTurns(){
        // Place a regular unit (legion)
        Position startPos = new Position(2, 2);
        Position secondPos = new Position(2, 3);
        Position thirdPos = new Position(2, 4);
        Unit legion = new UnitImpl(GameConstants.LEGION, Player.RED);
        game.placeUnitAt(startPos, legion);

        boolean firstMove = game.moveUnit(startPos, secondPos);
        assertThat(firstMove, is(true));
        assertThat(game.getUnitAt(secondPos), is(notNullValue()));

        boolean secondMove = game.moveUnit(secondPos, thirdPos);
        assertThat(secondMove, is(false));

        game.endOfTurn();
        game.endOfTurn();

        boolean thirdMove = game.moveUnit(secondPos, thirdPos);
        assertThat(thirdMove, is(true));
        assertThat(game.getUnitAt(thirdPos), is(notNullValue()));
    }

    @Test
    public void ufoMoveTwiceMultipleTurns(){
        Position startPos = new Position(2, 2);
        Position secondPos = new Position(2, 3);
        Position thirdPos = new Position(2, 4);
        Position fourthPos = new Position(2, 5);
        Position fifthPos = new Position(2, 6);

        Unit ufo = new UnitImpl(GameConstants.UFO, Player.RED);
        game.placeUnitAt(startPos, ufo);

        boolean firstMove = game.moveUnit(startPos, secondPos);
        assertThat(firstMove, is(true));

        boolean secondMove = game.moveUnit(secondPos, thirdPos);
        assertThat(secondMove, is(true));
        assertThat(game.getUnitAt(thirdPos), is(notNullValue()));

        game.endOfTurn();
        game.endOfTurn();

        boolean thirdMove = game.moveUnit(thirdPos, fourthPos);
        assertThat(thirdMove, is(true));

        boolean fourthMove = game.moveUnit(fourthPos, fifthPos);
        assertThat(fourthMove, is(true));
        assertThat(game.getUnitAt(fifthPos), is(notNullValue()));
    }

    @Test
    public void ufoProducesAt60Production(){
        Position cityPos = new Position(5, 5);
        City city = new CityImpl(Player.RED);
        ((CityImpl)city).setProduction(GameConstants.UFO);
        ((CityImpl)city).setTreasury(60);
        game.placeCityAt(cityPos, city);

        assertThat(game.getUnitAt(cityPos), is(nullValue()));

        game.endOfTurn();
        game.endOfTurn();

        assertThat(game.getUnitAt(cityPos), is(notNullValue()));
        assertThat(game.getUnitAt(cityPos).getTypeString(), is(GameConstants.UFO));
        assertThat(game.getCityAt(cityPos).getTreasury(), is(6)); // 60 - 60 + 6 from turn
    }

    @Test
    public void troopsDontMoveOverMountainOrOcean(){
        Position archerPos = new Position(3, 3);
        Position mountainPos = new Position(3, 4);
        Position oceanPos = new Position(3, 5);

        game.editBoard(mountainPos, new TileImpl(GameConstants.MOUNTAINS));
        game.editBoard(oceanPos, new TileImpl(GameConstants.OCEANS));

        Unit archer = new UnitImpl(GameConstants.ARCHER, Player.RED);
        game.placeUnitAt(archerPos, archer);

        boolean moveToMountain = game.moveUnit(archerPos, mountainPos);
        assertThat(moveToMountain, is(false));
        assertThat(game.getUnitAt(archerPos), is(notNullValue()));

        boolean moveToOcean = game.moveUnit(archerPos, oceanPos);
        assertThat(moveToOcean, is(false));
        assertThat(game.getUnitAt(archerPos), is(notNullValue()));
    }

    @Test
    public void ufoMoveOverMountainOrOcean(){
        Position ufoPos = new Position(3, 3);
        Position mountainPos = new Position(3, 4);
        Position oceanPos = new Position(3, 5);

        game.editBoard(mountainPos, new TileImpl(GameConstants.MOUNTAINS));
        game.editBoard(oceanPos, new TileImpl(GameConstants.OCEANS));

        Unit ufo = new UnitImpl(GameConstants.UFO, Player.RED);
        game.placeUnitAt(ufoPos, ufo);

        boolean moveToMountain = game.moveUnit(ufoPos, mountainPos);
        assertThat(moveToMountain, is(true));
        assertThat(game.getUnitAt(mountainPos), is(notNullValue()));

        boolean moveToOcean = game.moveUnit(mountainPos, oceanPos);
        assertThat(moveToOcean, is(true));
        assertThat(game.getUnitAt(oceanPos), is(notNullValue()));
        assertThat(game.getUnitAt(oceanPos).getTypeString(), is(GameConstants.UFO));
    }
}