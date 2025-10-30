package hotciv.standard;

import hotciv.framework.*;

public class EtaCivFactory implements GameFactory {
    @Override
    public ActionStrategy createActionStrategy() {
        return new AlphaActionStrategy();
    }

    @Override
    public AgingStrategy createAgingStrategy() {
        return new AlphaAgingStrategy();
    }

    @Override
    public BattleStrategy createBattleStrategy() {
        return new AlphaBattleStrategy();
    }

    @Override
    public MapStrategy createMapStrategy() {
        return new AlphaMapStrategy();
    }

    @Override
    public WinningStrategy createWinningStrategy() {
        return new AlphaWinningStrategy();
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
