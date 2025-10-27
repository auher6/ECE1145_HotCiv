package hotciv.standard;

import hotciv.framework.*;
import java.util.Map;

public class ZetaWinningStrategy implements WinningStrategy {
    private WinningStrategy currentStrategy;

    @Override
    public Player getWinner(Game game) {
        // Determine which strategy to use based on age
        if (game.getAge() < -2000) {
            currentStrategy = new BetaWinningStrategy();
        } else {
            currentStrategy = new EpsilonWinningStrategy();
        }

        return currentStrategy.getWinner(game);
    }
}