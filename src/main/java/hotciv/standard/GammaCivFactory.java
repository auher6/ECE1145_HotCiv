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

    @Override
    public PopulationStrategy createPopulationStrategy() {
        return new AlphaPopulationStrategy();
    }

    @Override
    public WorkForceStrategy createWorkForceStrategy() {
        return new AlphaWorkforceStrategy();
    }
}
