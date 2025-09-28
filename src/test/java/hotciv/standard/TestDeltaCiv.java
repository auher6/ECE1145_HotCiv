package hotciv.standard;

import hotciv.framework.*;

import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestDeltaCiv {
    private Game game;

    /** Fixture for alphaciv testing. */
    @Before
    public void setUp() {
        game = new GameImpl(new AlphaAgingStrategy(), new AlphaWinningStrategy(), new DeltaMapStrategy(), new AlphaActionStrategy());
    }

    //A red city should be places at (8,12) on start
    @Test
    public void redCityAt8_12(){
        assertThat(game.getCityAt(new Position(8,12)).getOwner(), is(Player.RED));
    }

    //A blue city should be places at (4,5) on start
    @Test
    public void blueCityAt4_5(){
        assertThat(game.getCityAt(new Position(4,5)).getOwner(), is(Player.BLUE));
    }

    //Check two mountain spots for delta civ
    @Test
    public void mountainsOnMap(){
        assertThat(game.getTileAt(new Position(0,5)).getTypeString(),is(GameConstants.MOUNTAINS));
        assertThat(game.getTileAt(new Position(2,6)).getTypeString(),is(GameConstants.MOUNTAINS));
    }

    //Check two ocean spots for delta civ
    @Test
    public void oceansOnMap(){
        assertThat(game.getTileAt(new Position(0,0)).getTypeString(),is(GameConstants.OCEANS));
        assertThat(game.getTileAt(new Position(15,15)).getTypeString(),is(GameConstants.OCEANS));
    }

    //Check two hill spots for delta civ
    @Test
    public void hillsOnMap(){
        assertThat(game.getTileAt(new Position(1,3)).getTypeString(),is(GameConstants.HILLS));
        assertThat(game.getTileAt(new Position(5,12)).getTypeString(),is(GameConstants.HILLS));
    }

    //Check two forest spots for delta civ
    @Test
    public void forestsOnMap(){
        assertThat(game.getTileAt(new Position(1,11)).getTypeString(),is(GameConstants.FOREST));
        assertThat(game.getTileAt(new Position(12,8)).getTypeString(),is(GameConstants.FOREST));
    }

    //Check two plains spots for delta civ
    @Test
    public void plainsOnMap(){
        assertThat(game.getTileAt(new Position(2,1)).getTypeString(),is(GameConstants.PLAINS));
        assertThat(game.getTileAt(new Position(14,2)).getTypeString(),is(GameConstants.PLAINS));
    }
}
