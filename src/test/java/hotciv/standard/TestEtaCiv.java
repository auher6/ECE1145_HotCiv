package hotciv.standard;

import hotciv.framework.*;

import org.junit.*;

import javax.swing.*;

import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import java.util.*;

public class TestEtaCiv {
    Game game;
    PopulationStrategy popStrat = new EtaPopulationStrategy();
    WorkForceStrategy wfStrat = new EtaWorkforceStrategy();
    private CityImpl city;

    @Before
    public void setUp() {
        game = new GameImpl(new EtaCivFactory());
        city = new CityImpl(Player.RED);
    }


    /// //////////////////////////
    /// Workforce strategy helpers
    /// /////////////////////////
    @Test
    public void plainsIs3Food() {
        Tile plains = new TileImpl(GameConstants.PLAINS);
        assertThat(EtaWorkforceStrategy.getFoodForTile(plains), is(3));
    }

    @Test
    public void oceansIs1Food() {
        Tile ocean = new TileImpl(GameConstants.OCEANS);
        assertThat(EtaWorkforceStrategy.getFoodForTile(ocean), is(1));
    }

    @Test
    public void mountainsIs0Food() {
        Tile mountains = new TileImpl(GameConstants.MOUNTAINS);
        assertThat(EtaWorkforceStrategy.getFoodForTile(mountains), is(0));
    }

    @Test
    public void forestIs3Population() {
        Tile forest = new TileImpl(GameConstants.FOREST);
        assertThat(EtaWorkforceStrategy.getProductionForTile(forest), is(3));
    }

    @Test
    public void mountainsIs1Population() {
        Tile mountains = new TileImpl(GameConstants.MOUNTAINS);
        assertThat(EtaWorkforceStrategy.getProductionForTile(mountains), is(1));
    }

    @Test
    public void hillsIs2Population() {
        Tile hills = new TileImpl(GameConstants.HILLS);
        assertThat(EtaWorkforceStrategy.getProductionForTile(hills), is(2));
    }

    /// /////////////////////////////////////
    /// Test EtaWorkforceStrategy with the factory
    /// City at 1,1 has an ocean, hill, and mountain
    /// ////////////////////////////////////


    @Test
    public void foodProductionFocus()
    {
        //Alpha Map configuration
        Position cityPos = new Position(1, 1);
        City city = game.getCityAt(cityPos);

        //Set city size and workforce focus
        ((CityImpl) city).setSize(3);
        ((CityImpl) city).setWorkforceFocus("food");

        //Reset food and treasury
        ((CityImpl) city).resetFoodAmount();
        ((CityImpl) city).setTreasury(0);

        //Function to test
        wfStrat.cityProduce(game, cityPos);

        //Food is at 1(city)+3(plains)+3(plains) = 7
        assertThat(((CityImpl) city).getFoodAmount(), is(7));
        //City worker increases treasury by 1
        assertThat(city.getTreasury(), is(1));
    }

    @Test
    public void produceBothFocuses() {
        //Alpha Map configuration
        Position cityPos = new Position(1, 1);
        City city = game.getCityAt(cityPos);

        //Set city size
        ((CityImpl) city).setSize(3);

        //Reset food and treasury
        ((CityImpl) city).setTreasury(0);
        ((CityImpl) city).resetFoodAmount();

        //Set focus to population and run function
        ((CityImpl) city).setWorkforceFocus("production");
        wfStrat.cityProduce(game, cityPos);

        //Treasury is increased by 1(city)+1(mountain)+2(hill) = 4
        assertThat(city.getTreasury(), is(4)); // 3 from tiles + 1 city worker
        //Food increases by 1 from city worker
        assertThat(((CityImpl) city).getFoodAmount(), is(1));

        //Set focus to food and produce
        ((CityImpl) city).setWorkforceFocus("food");
        wfStrat.cityProduce(game, cityPos);


        //Get new food amount, 1(city) + 3(plains) + 3(plains) +1(before) = 8
        assertThat(((CityImpl) city).getFoodAmount(), is(8));
        //Treasury should now include previous + 1 from city worker
        assertThat(city.getTreasury(), is(5));
    }

    //Test the strategy for a focus on population
    @Test
    public void populationProductionFocus()
    {
        //Alpha Map configuration
        Position cityPos = new Position(1, 1);
        City city = game.getCityAt(cityPos);

        //Set city size and workforce focus
        ((CityImpl) city).setSize(3);
        ((CityImpl) city).setWorkforceFocus("production");

        //Reset food and treasury
        ((CityImpl) city).resetFoodAmount();
        ((CityImpl) city).setTreasury(0);

        //Produce function to test
        wfStrat.cityProduce(game, cityPos);

        //Worker on city produced food
        assertThat(((CityImpl) city).getFoodAmount(), is(1));
        //Treasury is increased by 1(city)+1(mountain)+2(hill) = 4
        assertThat(city.getTreasury(), is(4));
    }

    /// /////////////////////////////////////
    //Test just the EtaPopulationStrategy now
    /// ////////////////////////////////////

    //Increase population with sufficient food
    @Test
    public void populationIncreasesWhenEnoughFood() {
        //Small enough size
        city.setSize(3);
        //Large enough food
        city.addFoodAmount(20);
        popStrat.increasePopulation(city);
        //Size increases by 1
        assertThat(city.getSize(), is(4));
        //Food is reset
        assertThat(city.getFoodAmount(), is(0));
    }

    //Lack of food, no population increase
    @Test
    public void populationDoesNotIncreaseWhenNotEnoughFood() {
        //Small enough size
        city.setSize(3);
        //We would need 14, 10<14
        city.addFoodAmount(10);
        popStrat.increasePopulation(city);
        //Size does not change
        assertThat(city.getSize(), is(3));
        //Food was not reset
        assertThat(city.getFoodAmount(), is(10));
    }

    //Test to make sure that at a size above 9 we do not increase
    @Test
    public void populationDoesNotIncreaseAboveMaxSize() {
        //Size above 8
        city.setSize(9);
        //Arbitrary food to ensure production
        city.addFoodAmount(50);
        popStrat.increasePopulation(city);
        //Size doesn't change
        assertThat(city.getSize(), is(9));
        //Food doesn't reset
        assertThat(city.getFoodAmount(), is(50));
    }

    //Check edge case of being at exactly enough food
    @Test
    public void populationIncreasesExactlyAtThreshold() {
        //Low enough size
        city.setSize(2);
        //Exactly the amount (5+(size*3))
        city.addFoodAmount(5 + (2 * 3));
        popStrat.increasePopulation(city);
        //Population increased by 1
        assertThat(city.getSize(), is(3));
        //Food is reset
        assertThat(city.getFoodAmount(), is(0));
    }
}
