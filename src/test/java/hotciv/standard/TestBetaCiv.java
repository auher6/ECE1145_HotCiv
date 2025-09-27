package hotciv.standard;

import hotciv.framework.*;

import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestBetaCiv {
    private Game game;

    /** Fixture for alphaciv testing. */
    @Before
    public void setUp() {
        game = new GameImpl(new BetaAgingStrategy(), new BetaWinningStrategy(), new AlphaMapStrategy(), new AlphaActionStrategy());
        ((GameImpl)game).constructBoard();
    }
    ///////////////////////////////////////////////////////
    // AGING TESTS
    ///////////////////////////////////////////////////////
    @Test
    public void ageStrategy4000BC(){
        int ageInit = game.getAge();
        while (game.getAge() < -3900) {
            game.endOfTurn();
        }
        int ageNext = game.getAge();
        int ageDiff = ageNext - ageInit;
        assertThat(ageDiff, is(100));
    }

    @Test
    public void ageStrategy100to1BC(){
        while (game.getAge() < -100) {
            game.endOfTurn();
        }
        int ageInit = game.getAge();
        while (game.getAge() < -1) {
            game.endOfTurn();
        }
        int ageNext = game.getAge();
        int ageDiff = ageNext - ageInit;
        assertThat(ageDiff, is(99));
    }

    @Test
    public void ageStrategy1BCto1AD(){
        while (game.getAge() < -1) {
            game.endOfTurn();
        }
        int ageInit = game.getAge();
        while (game.getAge() < 1) {
            game.endOfTurn();
        }
        int ageNext = game.getAge();
        int ageDiff = ageNext - ageInit;
        assertThat(ageDiff, is(2));
    }

    @Test
    public void ageStrategy50to1750AD(){
        while (game.getAge() < 1700) {
            game.endOfTurn();
        }
        int ageInit = game.getAge();
        while (game.getAge() < 1750) {
            game.endOfTurn();
        }
        int ageNext = game.getAge();
        int ageDiff = ageNext - ageInit;
        assertThat(ageDiff, is(50));
    }

    ///////////////////////////////////////////////////////
    // WIN CONDITION TESTS
    ///////////////////////////////////////////////////////
    @Test
    public void noWinnerinBetaCiv(){
        while (game.getAge() < 2000) {
            game.endOfTurn();
        }

        assertNull(game.getWinner());
    }

    @Test
    public void winnerinBetaCiv(){
        while (game.getAge() < 2500) {
            game.endOfTurn();
        }

        assertNull(game.getWinner());

        while (game.getAge() < 2000) {
            game.endOfTurn();
        }

        City city = game.getCityAt(new Position(4,1));
        ((CityImpl) city).setOwner(Player.RED);

        assertThat(game.getWinner(), is(Player.RED));
    }
}
