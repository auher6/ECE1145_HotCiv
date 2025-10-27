package hotciv.standard;

import hotciv.framework.*;


import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestEpsilonCiv {
    private Game game;
    private EpsilonBattleStrategy epsilonSetDice;

    /**
     * Fixture for alphaciv testing.
     */
    @Before
    public void setUp() {
        game = new GameImpl(new EpsilonCivFactory());
    }

    @Test
    public void defenseWinsHighDice(){
        // Dice at 1 and 6
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(1, 6));
        Unit blueLegion = new UnitImpl(GameConstants.LEGION, Player.BLUE);
        Unit redLegion = new UnitImpl(GameConstants.LEGION, Player.RED);

        Position attackP = new Position(10, 10);
        Position defendP = new Position(10, 9);

        ((GameImpl)game).placeUnitAt(attackP, redLegion);
        ((GameImpl)game).placeUnitAt(defendP, blueLegion);

        // Red archer attacks blue archer
        assertFalse("Defense Wins with High Dice Rolls", epsilonSetDice.battleOutcome(game, attackP, defendP, redLegion));
    }

    @Test
    public void attackWinsEvenDice(){
        // Dice at 1 and 6
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(3, 3));
        Unit blueLegion = new UnitImpl(GameConstants.LEGION, Player.BLUE);
        Unit redLegion = new UnitImpl(GameConstants.LEGION, Player.RED);

        Position attackP = new Position(10, 10);
        Position defendP = new Position(10, 9);

        ((GameImpl)game).placeUnitAt(attackP, redLegion);
        ((GameImpl)game).placeUnitAt(defendP, blueLegion);

        // Red archer attacks blue archer
        assertTrue("Attack Wins with Same Dice (legion better on attack)", epsilonSetDice.battleOutcome(game, attackP, defendP, redLegion));
    }
}
