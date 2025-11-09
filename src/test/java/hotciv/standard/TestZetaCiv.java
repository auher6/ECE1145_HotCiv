package hotciv.standard;

import hotciv.framework.*;

import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestZetaCiv {
    private GameImpl game;
    private WinningStrategy winStrat;

    /**
     * Fixture for alphaciv testing.
     */
    @Before
    public void setUp() {
        game = new GameImpl(new ZetaCivFactory());
        winStrat = new ZetaWinningStrategy();
    }

    // Simple StubCity for testing
    private static class StubCity implements City
    {
        private final Player owner;

        StubCity(Player owner) {
            this.owner = owner;
        }

        @Override public Player getOwner() { return owner; }
        @Override public int getSize() { return 1; }
        @Override public int getTreasury() { return 0; }
        @Override public String getProduction() { return null; }
        @Override public String getWorkforceFocus() { return null; }

        @Override
        public void setSize(int size) {}

        @Override
        public int getFoodAmount() {
            return 0;}

        @Override
        public void addFoodAmount(int food) {}

        @Override
        public void resetFoodAmount() {}
    }

    @Test
    public void shouldReturnNullWhenNoCitiesExistAndAgeIsBefore2000BC() {
        // Beginning of game should have no winner
        Player winner = winStrat.getWinner(game);
        assertNull("There should be no winner", winner);
    }

    @Test
    public void allCitiesOwnedByRedBefore2000BCGivesRedWinner() {
        game.setAge(-3000);

        // Clear base cities
        game.getCityMap().clear();

        // Define new stub cities
        game.getCityMap().put(new Position(0,0), new StubCity(Player.RED));
        game.getCityMap().put(new Position(1,1), new StubCity(Player.RED));

        //Check for the winner, should be red
        Player winner = game.getWinner();
        assertEquals("All cities belong to RED", Player.RED, winner);
    }

    @Test
    public void allCitiesOwnedByBlueBefore2000BCGivesBlueWinner() {
        game.setAge(-3000);
        // Clear base cities
        game.getCityMap().clear();
        game.getCityMap().put(new Position(0,0), new StubCity(Player.BLUE));
        game.getCityMap().put(new Position(1,1), new StubCity(Player.BLUE));

        Player winner = game.getWinner();
        assertEquals("All cities belong to BLUE", Player.BLUE, winner);
    }

    @Test
    public void mixedCityOwnershipBefore2000BCGivesNoWinner() {
        game.setAge(-3000);
        // Clear base cities
        game.getCityMap().clear();
        game.getCityMap().put(new Position(0,0), new StubCity(Player.RED));
        game.getCityMap().put(new Position(1,1), new StubCity(Player.BLUE));

        Player winner = game.getWinner();
        assertNull("Cities are split, so no winner", winner);
    }

    @Test
    public void allCitiesOwnedByRedAfter2000BCNoWinnerYet() {
        game.setAge(-1000);
        // Clear base cities
        game.getCityMap().clear();
        game.getCityMap().put(new Position(0,0), new StubCity(Player.RED));
        game.getCityMap().put(new Position(1,1), new StubCity(Player.RED));

        Player winner = game.getWinner();
        assertNull("Win condition only applies before 2000 BC", winner);
    }

    @Test
    public void allCitiesOwnedByRedAt2000BCGivesRedWinner() {
        game.setAge(-2100);
        // Clear base cities
        game.getCityMap().clear();
        game.getCityMap().put(new Position(0,0), new StubCity(Player.RED));
        game.getCityMap().put(new Position(1,1), new StubCity(Player.RED));

        Player winner = game.getWinner();
        assertEquals("At 2000 BC, Red should still win", Player.RED, winner);
    }

    @Test
    public void noWinsAfter2000BCGivesNoWinner() {
        game.setAge(-1900);
        Player winner = winStrat.getWinner(game);
        assertNull("No one has any wins yet", winner);
    }

    @Test
    public void oneWinAfter2000BCStillNoWinner() {
        game.setAge(-1900);
        Unit redUnit = new UnitImpl(GameConstants.ARCHER, Player.RED);
        Unit blueUnit = new UnitImpl(GameConstants.ARCHER, Player.BLUE);
        game.placeUnitAt(new Position(0,0), redUnit);
        game.placeUnitAt(new Position(0,1), blueUnit);

        boolean moved = game.moveUnit(new Position(0,0), new Position(0,1));
        assertTrue("Red should defeat Blue", moved);

        Player winner = winStrat.getWinner(game);
        assertNull("One win is not enough for victory", winner);
    }

    @Test
    public void redWinsThreeBattlesAfter2000BCGivesRedWinner() {
        game.setAge(-1900);
        // First battle
        game.placeUnitAt(new Position(0,0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(0,1), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(0,0), new Position(0,1));

        // Second battle
        game.placeUnitAt(new Position(1,0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(1,1), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(1,0), new Position(1,1));

        // Third battle
        game.placeUnitAt(new Position(2,0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(2,1), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(2,0), new Position(2,1));

        Player winner = winStrat.getWinner(game);
        assertEquals("RED wins after 3 victories", Player.RED, winner);
    }

    @Test
    public void blueWinsThreeBattlesAfter2000BCGivesBlueWinner() {
        game.setAge(-1900);

        // First battle
        game.placeUnitAt(new Position(10,10), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(10,11), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(10,11), new Position(10,10));

        // Second battle
        game.placeUnitAt(new Position(11,10), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(11,11), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(11,11), new Position(11,10));

        // Third battle
        game.placeUnitAt(new Position(12,10), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(12,11), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(12,11), new Position(12,10));

        Player winner = winStrat.getWinner(game);
        assertEquals("BLUE wins after 3 victories", Player.BLUE, winner);
    }

    @Test
    public void bothRedAndBlueThreeWinsRedCheckedFirstWins() {
        game.setAge(-1900);
        // RED's 3 wins
        game.placeUnitAt(new Position(0,0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(0,1), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(0,0), new Position(0,1));

        game.placeUnitAt(new Position(1,0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(1,1), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(1,0), new Position(1,1));

        game.placeUnitAt(new Position(2,0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(2,1), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(2,0), new Position(2,1));

        // BLUE's 3 wins
        game.placeUnitAt(new Position(3,0), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.placeUnitAt(new Position(3,1), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.moveUnit(new Position(3,0), new Position(3,1));

        game.placeUnitAt(new Position(4,0), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.placeUnitAt(new Position(4,1), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.moveUnit(new Position(4,0), new Position(4,1));

        game.placeUnitAt(new Position(5,0), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.placeUnitAt(new Position(5,1), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.moveUnit(new Position(5,0), new Position(5,1));

        Player winner = winStrat.getWinner(game);
        assertEquals("Red is checked first and wins in tie", Player.RED, winner);
    }

    @Test
    public void cityOwnershipIrrelevantAfter2000BC() {
        game.setAge(-1900);
        game.getCityMap().clear();
        game.getCityMap().put(new Position(0,0), new StubCity(Player.BLUE));
        game.getCityMap().put(new Position(1,1), new StubCity(Player.BLUE));

        // RED wins 3 battles
        game.placeUnitAt(new Position(0,0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(0,1), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(0,0), new Position(0,1));

        game.placeUnitAt(new Position(1,0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(1,1), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(1,0), new Position(1,1));

        game.placeUnitAt(new Position(2,0), new UnitImpl(GameConstants.ARCHER, Player.RED));
        game.placeUnitAt(new Position(2,1), new UnitImpl(GameConstants.ARCHER, Player.BLUE));
        game.moveUnit(new Position(2,0), new Position(2,1));

        Player winner = winStrat.getWinner(game);
        assertEquals("After 2000 BC only win count matters", Player.RED, winner);
    }


}