package hotciv.standard;

import hotciv.framework.BattleStrategy;
import hotciv.framework.Game;
import hotciv.framework.Position;

public class AlphaBattleStrategy implements BattleStrategy {
    public boolean battleOutcome(Game game, Position attackP, Position defendP) {
        return true;
    }
}
