package hotciv.standard;

import hotciv.framework.DiceStrategy;

import java.util.Random;

public class SetDiceStrategy implements DiceStrategy {
    private int[] rolls;
    private int index = 0;

    public SetDiceStrategy(int attack, int defend) {
        rolls = new int[2];
        rolls[0] = attack;
        rolls[1] = defend;
    }

    @Override
    public int roll() {
        int value = rolls[index];
        index++;
        return  value;
    }
}