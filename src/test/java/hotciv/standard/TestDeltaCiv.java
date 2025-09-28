package hotciv.standard;

import hotciv.framework.*;

import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestDeltaCiv {
    private Game game;
    private DeltaMapStrategy delta;
    private HashMap<Position, Tile> world;
    private HashMap<Position, Unit> units;
    private HashMap<Position, City> cities;

    /** Fixture for deltaciv testing. */
    @Before
    public void setUp() {
        game = new GameImpl(new AlphaAgingStrategy(), new AlphaWinningStrategy(), new DeltaMapStrategy(), new AlphaActionStrategy());
        delta = new DeltaMapStrategy();
        world = delta.defineWorld();
        units = delta.defineUnits();
        cities = delta.defineCities();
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

    //Check for red archer at (2,0)
    @Test
    public void redArcherAt2_0() {
        assertThat(units.get(new Position(2,0)).getTypeString(), is(GameConstants.ARCHER));
        assertThat(units.get(new Position(2,0)).getOwner(), is(Player.RED));
    }

    //Check for blue legion at (3,2)
    @Test
    public void blueLegionAt3_2() {
        assertThat(units.get(new Position(3,2)).getTypeString(), is(GameConstants.LEGION));
        assertThat(units.get(new Position(3,2)).getOwner(), is(Player.BLUE));
    }

    //Check for red settler at (4,3)
    @Test
    public void redSettlerAt4_3() {
        assertThat(units.get(new Position(4,3)).getTypeString(), is(GameConstants.SETTLER));
        assertThat(units.get(new Position(4,3)).getOwner(), is(Player.RED));
    }

    // --- Unit tests ---
    @Test
    public void unitRedCityAt8_12() {
        assertThat(cities.get(new Position(8,12)).getOwner(), is(Player.RED));
    }

    @Test
    public void unitBlueCityAt4_5() {
        assertThat(cities.get(new Position(4,5)).getOwner(), is(Player.BLUE));
    }

    // --- Terrain tests ---
    @Test
    public void unitMountainsOnMap() {
        assertThat(world.get(new Position(0,5)).getTypeString(), is(GameConstants.MOUNTAINS));
        assertThat(world.get(new Position(2,6)).getTypeString(), is(GameConstants.MOUNTAINS));
    }

    @Test
    public void unitOceansOnMap() {
        assertThat(world.get(new Position(0,0)).getTypeString(), is(GameConstants.OCEANS));
        assertThat(world.get(new Position(15,15)).getTypeString(), is(GameConstants.OCEANS));
    }

    @Test
    public void unitHillsOnMap() {
        assertThat(world.get(new Position(1,3)).getTypeString(), is(GameConstants.HILLS));
        assertThat(world.get(new Position(5,12)).getTypeString(), is(GameConstants.HILLS));
    }

    @Test
    public void unitForestsOnMap() {
        assertThat(world.get(new Position(1,11)).getTypeString(), is(GameConstants.FOREST));
        assertThat(world.get(new Position(12,8)).getTypeString(), is(GameConstants.FOREST));
    }

    @Test
    public void unitPlainsOnMap() {
        assertThat(world.get(new Position(2,1)).getTypeString(), is(GameConstants.PLAINS));
        assertThat(world.get(new Position(14,2)).getTypeString(), is(GameConstants.PLAINS));
    }

    @Test
    public void unitRedArcherAt2_0() {
        assertThat(units.get(new Position(2,0)).getTypeString(), is(GameConstants.ARCHER));
        assertThat(units.get(new Position(2,0)).getOwner(), is(Player.RED));
    }

    @Test
    public void unitBlueLegionAt3_2() {
        assertThat(units.get(new Position(3,2)).getTypeString(), is(GameConstants.LEGION));
        assertThat(units.get(new Position(3,2)).getOwner(), is(Player.BLUE));
    }

    @Test
    public void unitRedSettlerAt4_3() {
        assertThat(units.get(new Position(4,3)).getTypeString(), is(GameConstants.SETTLER));
        assertThat(units.get(new Position(4,3)).getOwner(), is(Player.RED));
    }
}
