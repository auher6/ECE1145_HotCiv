package hotciv.standard;

import hotciv.framework.*;

public class BetaWinningStrategy implements WinningStrategy {
    @Override
    public Player getWinner(Game game) {
        Player ownerSoFar = null;
        boolean sawAnyCity = false;

        for (int r = 0; r < GameConstants.WORLDSIZE; r++) {
            for (int c = 0; c < GameConstants.WORLDSIZE; c++) {
                City city = game.getCityAt(new Position(r, c));
                if (city != null) {
                    // if the first city isn't owned by the same player as some city after it, then there is mixed ownership
                    // aka there's no winner
                    if (!sawAnyCity) {
                        ownerSoFar = city.getOwner();
                        sawAnyCity = true;
                    }

                    else if (city.getOwner() != ownerSoFar) {
                        return null;
                    }
                }
            }
        }
        return sawAnyCity ? ownerSoFar : null;
    }
}
