package hotciv.standard;

import hotciv.framework.*;

//import hotciv.utility.GameStubForBattleTesting;
//import hotciv.utility.StubTile;
//import hotciv.utility.StubUnit;
import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestEpsilonCiv {
    private Game game;
    private Game game2;
    private EpsilonBattleStrategy epsilonSetDice;

    /**
     * Fixture for alphaciv testing.
     */
    @Before
    public void setUp() {
        game = new GameImpl(new EpsilonCivFactory());
    }

    @Before
    public void setUp2() {
        game2 = new GameStubForBattleTesting();
    }

    // OUTCOME TESTS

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

    @Test
    public void redWinsAfterThreeVictories() {
        // Dice at 5 and 3
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(5, 3));
        Unit blueLegion = new UnitImpl(GameConstants.LEGION, Player.BLUE);
        Unit redLegion = new UnitImpl(GameConstants.LEGION, Player.RED);

        Position attackP = new Position(10, 10);
        Position defendP = new Position(10, 9);

        ((GameImpl) game).placeUnitAt(attackP, redLegion);
        ((GameImpl) game).placeUnitAt(defendP, blueLegion);

        // First victory
        epsilonSetDice.battleOutcome(game, attackP, defendP, redLegion);
        assertNull(game.getWinner());

        // Second victory
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(5, 3));
        ((GameImpl) game).placeUnitAt(attackP, new UnitImpl(GameConstants.LEGION, Player.RED));
        ((GameImpl) game).placeUnitAt(defendP, new UnitImpl(GameConstants.LEGION, Player.BLUE));
        epsilonSetDice.battleOutcome(game, attackP, defendP, redLegion);
        assertNull(game.getWinner());

        // Third victory
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(5, 3));
        ((GameImpl) game).placeUnitAt(attackP, new UnitImpl(GameConstants.LEGION, Player.RED));
        ((GameImpl) game).placeUnitAt(defendP, new UnitImpl(GameConstants.LEGION, Player.BLUE));
        epsilonSetDice.battleOutcome(game, attackP, defendP, redLegion);
        assertThat(game.getWinner(), is(Player.RED));
    }

    // STUB TESTS /////////////////////////////////////////////////////
    @Test
    public void defenseWinsHighDiceUsingStub() {
        // Dice at 1 and 6
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(1, 6));

        Position attackP = new Position(3, 3);
        Position defendP = new Position(4, 4);
        Unit attacker = game2.getUnitAt(attackP);

        // Red archer attacks blue archer
        assertThat("Defense Wins with High Dice Rolls using stub",
                epsilonSetDice.battleOutcome(game2, attackP, defendP, attacker), is(Boolean.FALSE));
    }

    @Test
    public void attackWinsHighDiceUsingStub() {
        // Dice at 6 and 1 - higher attack dice
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(6, 1));

        Position attackP = new Position(3, 3);
        Position defendP = new Position(4, 4);
        Unit attacker = game2.getUnitAt(attackP);

        // Red archer attacks blue archer
        assertThat("Attack Wins with High Dice using stub",
                epsilonSetDice.battleOutcome(game2, attackP, defendP, attacker), is(Boolean.TRUE));
    }

    @Test
    public void redWinsAfterThreeVictoriesUsingStub() {
        // Dice at 5 and 3
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(5, 3));

        Position attackP = new Position(3, 3);
        Position defendP = new Position(4, 4);
        Unit attacker = game2.getUnitAt(attackP);

        // First victory
        epsilonSetDice.battleOutcome(game2, attackP, defendP, attacker);
        assertNull(game2.getWinner());

        // Second victory
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(5, 3));
        epsilonSetDice.battleOutcome(game2, attackP, defendP, attacker);
        assertNull(game2.getWinner());

        // Third victory
        epsilonSetDice = new EpsilonBattleStrategy(new SetDiceStrategy(5, 3));
        epsilonSetDice.battleOutcome(game2, attackP, defendP, attacker);
        assertThat(game2.getWinner(), is(Player.RED));
    }

    // ================================== TEST STUBS ===
    class TileStub implements Tile {
        private String type;

        public TileStub(String type, int r, int c) {
            this.type = type;
        }

        public String getTypeString() {
            return type;
        }
    }

    class UnitStub implements Unit {
        private String type;
        private Player owner;

        public UnitStub(String type, Player owner) {
            this.type = type;
            this.owner = owner;
        }

        public String getTypeString() {
            return type;
        }

        public Player getOwner() {
            return owner;
        }

        public int getMoveCount() {
            return 0;
        }

        public int getDefensiveStrength() {
            return 0;
        }

        public int getAttackingStrength() {
            return 0;
        }
    }

    class GameStubForBattleTesting extends GameImpl {
        private int redWins = 0;
        private int blueWins = 0;

        public GameStubForBattleTesting() {
            super(new EpsilonCivFactory());
        }

        @Override
        public void incrementPlayerWins(Player player) {
            if (player == Player.RED)
                redWins++;
            else if (player == Player.BLUE)
                blueWins++;
        }

        @Override
        public int getPlayerWins(Player player) {
            if (player == Player.RED)
                return redWins;
            else if (player == Player.BLUE)
                return blueWins;
            return 0;
        }

        @Override
        public Tile getTileAt(Position p) {
            if (p.getRow() == 0 && p.getColumn() == 0) {
                return new TileStub(GameConstants.FOREST, 0, 0);
            }
            if (p.getRow() == 1 && p.getColumn() == 0) {
                return new TileStub(GameConstants.HILLS, 1, 0);
            }
            return new TileStub(GameConstants.PLAINS, 0, 1);
        }

        @Override
        public Unit getUnitAt(Position p) {
            if (p.getRow() == 2 && p.getColumn() == 3 ||
                    p.getRow() == 3 && p.getColumn() == 2 ||
                    p.getRow() == 3 && p.getColumn() == 3) {
                return new UnitStub(GameConstants.ARCHER, Player.RED);
            }
            if (p.getRow() == 4 && p.getColumn() == 4) {
                return new UnitStub(GameConstants.ARCHER, Player.BLUE);
            }
            return null;
        }

        @Override
        public City getCityAt(Position p) {
            if (p.getRow() == 1 && p.getColumn() == 1) {
                return new City() {
                    public Player getOwner() {
                        return Player.RED;
                    }

                    public int getSize() {
                        return 1;
                    }

                    public int getTreasury() {
                        return 0;
                    }

                    public String getProduction() {
                        return null;
                    }

                    public String getWorkforceFocus() {
                        return null;
                    }

                    public void setSize(int size) {}

                    public int getFoodAmount() { return 0;}
                    public void addFoodAmount(int food) {}
                    public void resetFoodAmount() {}
                };
            }
            return null;
        }

        @Override
        public Player getPlayerInTurn() {
            return Player.RED;
        }

        @Override
        public Player getWinner() {
            if (redWins >= 3)
                return Player.RED;
            if (blueWins >= 3)
                return Player.BLUE;
            return null;
        }
    }
}