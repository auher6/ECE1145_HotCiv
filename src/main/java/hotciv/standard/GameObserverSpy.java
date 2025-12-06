package hotciv.standard;

import hotciv.framework.GameObserver;
import hotciv.framework.Player;
import hotciv.framework.Position;

public class GameObserverSpy implements GameObserver {

    //Fields to track calls
    public int worldChangedCount = 0;
    public Position lastWorldChangedPos = null;

    public int turnEndsCount = 0;
    public Player lastTurnPlayer = null;
    public int lastTurnAge = 0;

    public int tileFocusChangedCount = 0;
    public Position lastTileFocus = null;


    /** Helper so each test starts clean */
    public void reset() {
        worldChangedCount = 0;
        lastWorldChangedPos = null;

        turnEndsCount = 0;
        lastTurnPlayer = null;
        lastTurnAge = 0;

        lastTileFocus = null;
        tileFocusChangedCount = 0;
    }

    @Override
    public void worldChangedAt(Position pos) {
        //Record for testing
        worldChangedCount++;
        lastWorldChangedPos = pos;

        //Console for printing
        System.out.println("worldChangedAt called at " + pos);
    }

    @Override
    public void turnEnds(Player nextPlayer, int age) {
        //Record for test
        turnEndsCount++;
        lastTurnPlayer = nextPlayer;
        lastTurnAge = age;

        //Console print
        System.out.println("turnEnds called, NextPlayer: " + nextPlayer + ", Age: " + age);
    }

    @Override
    public void tileFocusChangedAt(Position position) {
        //Record for test
        tileFocusChangedCount++;
        lastTileFocus = position;

        //Console print
        System.out.println("tileFocusChangedAt called at " + position);
    }
}


