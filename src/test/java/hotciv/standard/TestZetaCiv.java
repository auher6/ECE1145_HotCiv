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
        game.getCityMap().put(new Position(0,0), new StubCity(Player.BLUE));
        game.getCityMap().put(new Position(1,1), new StubCity(Player.BLUE));

        Player winner = game.getWinner();
        assertEquals("All cities belong to BLUE", Player.BLUE, winner);
    }

    @Test
    public void mixedCityOwnershipBefore2000BCGivesNoWinner() {
        game.setAge(-3000);
        game.getCityMap().put(new Position(0,0), new StubCity(Player.RED));
        game.getCityMap().put(new Position(1,1), new StubCity(Player.BLUE));

        Player winner = game.getWinner();
        assertNull("Cities are split, so no winner", winner);
    }

    @Test
    public void allCitiesOwnedByRedAfter2000BCNoWinnerYet() {
        game.setAge(-1000);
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




}