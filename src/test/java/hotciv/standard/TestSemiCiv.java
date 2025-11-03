package hotciv.standard;

import hotciv.framework.*;

import org.junit.*;

import javax.swing.*;

import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestSemiCiv {
    private Game game;
    private WinningStrategy winStrat;
    private EpsilonBattleStrategy epsilonSetDice;

    /** Fixture for SemiCiv testing. */
    @Before
    public void setUp() {
        game = new GameImpl(new SemiCivFactory());
        winStrat = new ZetaWinningStrategy();
    }

    ///////////////////////////////////////////////////////
    // DELTA MAP TESTS
    ///////////////////////////////////////////////////////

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


    ///////////////////////////////////////////////////////
    // GAMMA ACTION TESTS
    ///////////////////////////////////////////////////////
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

        assertNotNull("City Exists", game.getCityAt(new Position(6, 6)));
    }

    @Test
    public void cityOwnerBuiltBySettler(){
        Unit blueSettler = new UnitImpl(GameConstants.SETTLER, Player.BLUE);
        ((GameImpl)game).placeUnitAt(new Position(6, 6), blueSettler);
        game.performUnitActionAt(new Position(6, 6));

        assertThat("City Owned by Blue", game.getCityAt(new Position(6, 6)).getOwner(), is(Player.BLUE));
    }

    @Test
    public void citySizeIsOne(){
        Unit blueSettler = new UnitImpl(GameConstants.SETTLER, Player.BLUE);
        ((GameImpl)game).placeUnitAt(new Position(6, 6), blueSettler);
        game.performUnitActionAt(new Position(6, 6));

        assertThat("City Size is 1", game.getCityAt(new Position(6, 6)).getSize(), is(1));
    }

    @Test
    public void archerStrengthDoubled(){
        Position p = new Position(10, 10);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        ((GameImpl)game).placeUnitAt(p, redArcher);
        int oldStrength = game.getUnitAt(p).getDefensiveStrength();
        game.performUnitActionAt(p);

        assertThat("Archer has Double Defensive Strength", game.getUnitAt(p).getDefensiveStrength(), is(2*oldStrength));
    }

    @Test
    public void archerActionTwice(){
        Position p = new Position(10, 10);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        ((GameImpl)game).placeUnitAt(p, redArcher);
        int oldStrength = game.getUnitAt(p).getDefensiveStrength();
        game.performUnitActionAt(p);
        game.performUnitActionAt(p);

        assertThat("Archer Fortified and Unfortified", game.getUnitAt(p).getDefensiveStrength(), is(oldStrength));
    }

    @Test
    public void archerCanMove(){
        Position p = new Position(10, 10);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        ((GameImpl)game).placeUnitAt(p, redArcher);

        assertTrue("Archer Can Move", game.moveUnit(p, new Position(11, 11)));
    }

    @Test
    public void archerCantMove(){
        Position p = new Position(10, 10);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        ((GameImpl)game).placeUnitAt(p, redArcher);
        game.performUnitActionAt(p);

        assertFalse("Archer Can't Move", game.moveUnit(p, new Position(11, 11)));
    }

    @Test
    public void archerCanMoveAfterDoubleAction(){
        Position p = new Position(10, 10);
        Unit redArcher = new UnitImpl(GameConstants.ARCHER, Player.RED);
        ((GameImpl)game).placeUnitAt(p, redArcher);
        int oldStrength = game.getUnitAt(p).getDefensiveStrength();
        game.performUnitActionAt(p);
        game.performUnitActionAt(p);

        assertTrue("Archer Can Move After Double Action", game.moveUnit(p, new Position(11, 11)));
    }

    ///////////////////////////////////////////////////////
    // BETA AGING TESTS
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
    // ZETA WINNING TESTS
    ///////////////////////////////////////////////////////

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
        ((GameImpl)game).setAge(-3000);

        // Clear base cities
        ((GameImpl)game).getCityMap().clear();

        // Define new stub cities
        ((GameImpl)game).getCityMap().put(new Position(0,0), new TestSemiCiv.StubCity(Player.RED));
        ((GameImpl)game).getCityMap().put(new Position(1,1), new TestSemiCiv.StubCity(Player.RED));

        //Check for the winner, should be red
        Player winner = game.getWinner();
        assertEquals("All cities belong to RED", Player.RED, winner);
    }

    @Test
    public void allCitiesOwnedByBlueBefore2000BCGivesBlueWinner() {
        ((GameImpl)game).setAge(-3000);
        // Clear base cities
        ((GameImpl)game).getCityMap().clear();
        ((GameImpl)game).getCityMap().put(new Position(0,0), new TestSemiCiv.StubCity(Player.BLUE));
        ((GameImpl)game).getCityMap().put(new Position(1,1), new TestSemiCiv.StubCity(Player.BLUE));

        Player winner = game.getWinner();
        assertEquals("All cities belong to BLUE", Player.BLUE, winner);
    }

    @Test
    public void mixedCityOwnershipBefore2000BCGivesNoWinner() {
        ((GameImpl)game).setAge(-3000);
        // Clear base cities
        ((GameImpl)game).getCityMap().clear();
        ((GameImpl)game).getCityMap().put(new Position(0,0), new TestSemiCiv.StubCity(Player.RED));
        ((GameImpl)game).getCityMap().put(new Position(1,1), new TestSemiCiv.StubCity(Player.BLUE));

        Player winner = game.getWinner();
        assertNull("Cities are split, so no winner", winner);
    }

    @Test
    public void allCitiesOwnedByRedAfter2000BCNoWinnerYet() {
        ((GameImpl)game).setAge(-1000);
        // Clear base cities
        ((GameImpl)game).getCityMap().clear();
        ((GameImpl)game).getCityMap().put(new Position(0,0), new TestSemiCiv.StubCity(Player.RED));
        ((GameImpl)game).getCityMap().put(new Position(1,1), new TestSemiCiv.StubCity(Player.RED));

        Player winner = game.getWinner();
        assertNull("Win condition only applies before 2000 BC", winner);
    }

    @Test
    public void allCitiesOwnedByRedAt2000BCGivesRedWinner() {
        ((GameImpl)game).setAge(-2100);
        // Clear base cities
        ((GameImpl)game).getCityMap().clear();
        ((GameImpl)game).getCityMap().put(new Position(0,0), new TestSemiCiv.StubCity(Player.RED));
        ((GameImpl)game).getCityMap().put(new Position(1,1), new TestSemiCiv.StubCity(Player.RED));

        Player winner = game.getWinner();
        assertEquals("At 2000 BC, Red should still win", Player.RED, winner);
    }

    @Test
    public void noWinsAfter2000BCGivesNoWinner() {
        ((GameImpl)game).setAge(-1900);
        Player winner = winStrat.getWinner(game);
        assertNull("No one has any wins yet", winner);
    }

    ///////////////////////////////////////////////////////
    // EPSILON BATTLE TESTS
    ///////////////////////////////////////////////////////
    @Test
    public void defenseWinsHighDice() {
        // Dice at 1 and 6
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(1, 6));
        Unit blueLegion = new UnitImpl(GameConstants.LEGION, Player.BLUE);
        Unit redLegion = new UnitImpl(GameConstants.LEGION, Player.RED);

        Position attackP = new Position(10, 10);
        Position defendP = new Position(10, 9);

        ((GameImpl) game).placeUnitAt(attackP, redLegion);
        ((GameImpl) game).placeUnitAt(defendP, blueLegion);

        // Red archer attacks blue archer
        assertFalse("Defense Wins with High Dice Rolls", epsilonSetDice.battleOutcome(game, attackP, defendP, redLegion));
    }

    @Test
    public void attackWinsEvenDice() {
        // Dice at 3 and 3
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(3, 3));
        Unit blueLegion = new UnitImpl(GameConstants.LEGION, Player.BLUE);
        Unit redLegion = new UnitImpl(GameConstants.LEGION, Player.RED);

        Position attackP = new Position(10, 10);
        Position defendP = new Position(10, 9);

        ((GameImpl) game).placeUnitAt(attackP, redLegion);
        ((GameImpl) game).placeUnitAt(defendP, blueLegion);

        // Red archer attacks blue archer
        assertTrue("Attack Wins with Same Dice (legion better on attack)", epsilonSetDice.battleOutcome(game, attackP, defendP, redLegion));
    }





}
