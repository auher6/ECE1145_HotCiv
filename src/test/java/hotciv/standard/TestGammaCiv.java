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
    /////////////////////////////////////////ga//////////////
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

        assertThat("City", game.getUnitAt(new Position(6, 6)), is(nullValue()));
    }


}
