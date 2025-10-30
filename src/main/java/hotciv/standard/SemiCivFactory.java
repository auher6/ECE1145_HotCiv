package hotciv.standard;

import hotciv.framework.*;

public class SemiCivFactory implements GameFactory {
    @Override
    public ActionStrategy createActionStrategy() {
        return new GammaActionStrategy();
    }

    @Override
    public AgingStrategy createAgingStrategy() {
        return new BetaAgingStrategy();
    }

    @Override
    public BattleStrategy createBattleStrategy() { return new EpsilonBattleStrategy(new RandomDiceStrategy()); }

    @Override
    public MapStrategy createMapStrategy() {
        return new DeltaMapStrategy();
    }

    @Override
    public WinningStrategy createWinningStrategy() {
        return new ZetaWinningStrategy();
    }

    @Override
    public PopulationStrategy createPopulationStrategy() {
        return new EtaPopulationStrategy();
    }

    @Override
    public WorkForceStrategy createWorkForceStrategy() {
        return new EtaWorkforceStrategy();
    }
}
