package hotciv.standard;

import hotciv.framework.Game;
import hotciv.framework.Player;
import hotciv.framework.WinningStrategy;

public class AlphaWinningStrategy implements WinningStrategy {
    @Override
    public Player getWinner(Game game) {
        return (game.getAge() >= -3000) ? Player.RED : null;
    }
}
