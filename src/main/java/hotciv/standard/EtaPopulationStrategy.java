package hotciv.standard;

import hotciv.framework.City;
import hotciv.framework.PopulationStrategy;

public class EtaPopulationStrategy implements PopulationStrategy {

    @Override
    public void increasePopulation(City c) {
        int currentPopulation = c.getSize();

        if ((((CityImpl)c).getFoodAmount() >= (5 + (currentPopulation * 3)) && currentPopulation <= 8)) {
            ((CityImpl)c).setSize(currentPopulation + 1);
            ((CityImpl)c).resetFoodAmount();
        }
    }
}
