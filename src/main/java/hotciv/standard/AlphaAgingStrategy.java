package hotciv.standard;

import hotciv.framework.AgingStrategy;

public class AlphaAgingStrategy implements AgingStrategy {
    @Override
    public int nextAge(int currentAge){
        return currentAge + 100;
    }
}
