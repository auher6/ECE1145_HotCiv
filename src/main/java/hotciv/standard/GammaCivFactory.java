package hotciv.standard;

import hotciv.framework.*;

public class GammaCivFactory implements GameFactory {

    @Override
    public ActionStrategy createActionStrategy() {
        return new GammaActionStrategy();
    }

    @Override
    public AgingStrategy createAgingStrategy() {
        return new BetaAgingStrategy();
    }

    @Override
    public BattleStrategy createBattleStrategy() {
        return null;
    }

    @Override
    public MapStrategy createMapStrategy() {
        return new DeltaMapStrategy();
    }

    @Override
    public WinningStrategy createWinningStrategy() {
        return new BetaWinningStrategy();
    }
}
