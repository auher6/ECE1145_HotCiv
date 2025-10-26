package hotciv.standard;
import hotciv.framework.*;
import java.util.Random;





public class EpsilonBattleStrategy implements BattleStrategy {
    private DiceStrategy dice;

    public EpsilonBattleStrategy(DiceStrategy dice) {
        this.dice = dice;
    }

    @Override
    public boolean battleOutcome(Game game, Position attackP, Position defendP, Unit attackingUnit) {
        int attack = calculateAttack(game, attackP, defendP, attackingUnit);
        int defense = calculateDefense(game, defendP);

        // Dice rolls
        int d1 = dice.roll();
        int d2 = dice.roll();

        if ((attack * d1) > (defense * d2)) {
            Player winner = game.getPlayerInTurn();
            ((GameImpl) game).incrementPlayerWins(winner);
            return true;
        }
        else
            return false;
    }

    public int calculateAttack(Game game, Position attackP, Position defendP, Unit attackingUnit) {
        Player attacker = attackingUnit.getOwner();
        int attack = 0;

        // Add attack value based off unit
        switch (attackingUnit.getTypeString()) {
            case GameConstants.ARCHER:
                attack += 2;
                break;
            case GameConstants.LEGION:
                attack += 4;
                break;
            default:
                break;
        }

        attack += Utility2.getFriendlySupport(game, defendP, attacker);
        attack *= Utility2.getTerrainFactor(game, defendP);


        return attack;
    }

    public int calculateDefense(Game game, Position defendP) {
        Unit defendingUnit = game.getUnitAt(defendP);
        Player defender = defendingUnit.getOwner();
        int defense = 0;

        // Add defense value based off unit
        switch (defendingUnit.getTypeString()) {
            case GameConstants.ARCHER:
                defense += 3;
                break;
            case GameConstants.LEGION:
                defense += 2;
                break;
            case GameConstants.SETTLER:
                defense += 3;
                break;
            default:
                break;
        }

        defense += Utility2.getFriendlySupport(game, defendP, defender);
        defense *= Utility2.getTerrainFactor(game, defendP);


        return defense;
    }


}


