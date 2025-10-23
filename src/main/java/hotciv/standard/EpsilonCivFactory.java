package hotciv.standard;

import hotciv.framework.*;

public class EpsilonCivFactory implements GameFactory {
    @Override
    public ActionStrategy createActionStrategy() {
        return new AlphaActionStrategy();
    }

    @Override
    public AgingStrategy createAgingStrategy() {
        return new AlphaAgingStrategy();
    }

    @Override
    public BattleStrategy createBattleStrategy() { return null; }

    @Override
    public MapStrategy createMapStrategy() {
        return new AlphaMapStrategy();
    }

    @Override
    public WinningStrategy createWinningStrategy() {
        return new EpsilonWinningStrategy();
    }

    @Override
    public BattleStrategy createBattleStrategy() { return new EpsilonBattleStrategy(); }
}
