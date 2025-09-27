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
        game = new GameImpl(new BetaAgingStrategy(), new BetaWinningStrategy());
        ((GameImpl)game).constructBoard();
    }
    ///////////////////////////////////////////////////////
    // SETTLER TESTS
    ///////////////////////////////////////////////////////

}
