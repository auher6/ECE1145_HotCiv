package hotciv.standard;

import hotciv.framework.WinningStrategy;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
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
        assertThat(, is());
    }

    @Test
    public void ufoRemoveCity(){
        assertThat(, is());
    }

    @Test
    public void ufoChangeTerrain(){
        assertThat(, is());
    }

    @Test
    public void troopsMoveOnce(){
        assertThat(, is());
    }

    @Test
    public void ufoMovesTwice(){
        assertThat(, is());
    }
}
