package hotciv.standard;

import hotciv.framework.*;

public class ThetaCivFactory implements GameFactory {

    @Override
    public ActionStrategy createActionStrategy() {
        return new ThetaActionStrategy();
    }

    @Override
    public AgingStrategy createAgingStrategy() {
        return new BetaAgingStrategy();
    }

    @Override
    public BattleStrategy createBattleStrategy() {
        return new AlphaBattleStrategy();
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
