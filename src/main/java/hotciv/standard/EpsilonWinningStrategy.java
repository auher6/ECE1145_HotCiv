package hotciv.standard;

import hotciv.framework.*;
import java.util.Map;

public class EpsilonWinningStrategy implements WinningStrategy {
    @Override
    public Player getWinner(Game game) {
        if (((GameImpl)game).getPlayerWins(Player.RED) >= 3)
            return Player.RED;
        else if (((GameImpl)game).getPlayerWins(Player.BLUE) >= 3)
            return Player.BLUE;
        else
            return null;
    }
}