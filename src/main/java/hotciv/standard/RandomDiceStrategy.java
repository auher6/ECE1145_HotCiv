package hotciv.standard;

import hotciv.framework.DiceStrategy;

import java.util.Random;

public class RandomDiceStrategy implements DiceStrategy {
    private Random rand = new Random();

    @Override
    public int roll() {
        return rand.nextInt(6) + 1;
    }
}
