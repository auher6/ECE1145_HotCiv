package hotciv.standard;

import hotciv.framework.*;

public class BetaCivFactory implements GameFactory {
    @Override
    public ActionStrategy createActionStrategy() {
        return new AlphaActionStrategy();
    }

    @Override
    public AgingStrategy createAgingStrategy() {
        return new BetaAgingStrategy();
    }

    @Override
    public BattleStrategy createBattleStrategy() { return null; }

    @Override
    public MapStrategy createMapStrategy() {
        return new AlphaMapStrategy();
    }

    @Override
    public WinningStrategy createWinningStrategy() {
        return new BetaWinningStrategy();
    }

    @Override
    public BattleStrategy createBattleStrategy() { return null; }
}
