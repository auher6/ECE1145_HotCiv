package hotciv.standard;

import hotciv.framework.City;
import hotciv.framework.*;
import hotciv.framework.WorkForceStrategy;

import java.util.*;

public class EtaWorkforceStrategy implements WorkForceStrategy {
    @Override
    public void cityProduce(Game game, Position p) {
        City city = game.getCityAt(p);
        String focus = city.getWorkforceFocus();

        //City worker produces one of each
        int populationTotal = 1;
        int foodTotal = 1;

        int size = city.getSize();

        //One must be on the city
        int workers = size - 1;

        //Get all the tiles around the city
        Iterator<Position> posIterator = Utility.get8neighborhoodIterator(p);
        List<Tile> adjacentTiles = new ArrayList<>();
        while (posIterator.hasNext()) {
            Position pos = posIterator.next();
            Tile tile = game.getTileAt(pos);
            adjacentTiles.add(tile);
        }

        //Find the most optimal tiles for workers left
        if ("production".equals(focus)) {
            // Sort descending by production
            adjacentTiles.sort((t1, t2) -> Integer.compare(getProductionForTile(t2), getProductionForTile(t1)));
        } else if ("food".equals(focus)) {
            // Sort descending by food
            adjacentTiles.sort((t1, t2) -> Integer.compare(getFoodForTile(t2), getFoodForTile(t1)));
        }

        //Only assign as many workers as we have
        if (workers < adjacentTiles.size()) {
            adjacentTiles = adjacentTiles.subList(0, workers);
        }

        //Only add production for the focus selected
        for (Tile t : adjacentTiles) {
            if ("production".equals(focus)) {
                populationTotal += getProductionForTile(t);
            } else if ("food".equals(focus)) {
                foodTotal += getFoodForTile(t);
            }
        }

        //Update the population for the city
        ((CityImpl)city).addTreasury(populationTotal);
        ((CityImpl) city).addFoodAmount(foodTotal);
    }

    //Uses set values for tile food production
    private static int getFoodForTile(Tile t) {
        return switch (t.getTypeString()) {
            case GameConstants.PLAINS -> 3;
            case GameConstants.OCEANS -> 1;
            default -> 0;
        };
    }

    //Uses set values for tile population production
    private static int getProductionForTile(Tile t) {
        return switch (t.getTypeString()) {
            case GameConstants.FOREST -> 3;
            case GameConstants.MOUNTAINS -> 1;
            case GameConstants.HILLS -> 2;
            default -> 0;
        };
    }
}
