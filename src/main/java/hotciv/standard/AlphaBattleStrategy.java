package hotciv.standard;

import hotciv.framework.BattleStrategy;
import hotciv.framework.Game;
import hotciv.framework.Position;
import hotciv.framework.Unit;

public class AlphaBattleStrategy implements BattleStrategy {
    public boolean battleOutcome(Game game, Position attackP, Position defendP, Unit attackingUnit) {
        // After 20th round
        if (game.getAge() > -2000)
            ((GameImpl)game).incrementPlayerWins(attackingUnit.getOwner());

        return true;
    }
}
