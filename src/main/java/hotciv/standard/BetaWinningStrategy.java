package hotciv.standard;

import hotciv.framework.*;
import java.util.Map;

public class BetaWinningStrategy implements WinningStrategy {
    @Override
    public Player getWinner(Game game) {
        Map<Position, City> cities = ((GameImpl)game).getCityMap();

        // Bail Out Early
        if (cities.isEmpty()) {
            return null;
        }

        Player ownerSoFar = null;
        boolean isFirstCity = true;

        // One Level of Abstraction
        for (City city : cities.values()) {
            if (isFirstCity) {
                ownerSoFar = city.getOwner();
                isFirstCity = false;
            } else if (city.getOwner() != ownerSoFar) {
                return null;
            }
        }

        return ownerSoFar;
    }
}