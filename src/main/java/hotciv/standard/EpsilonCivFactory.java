package hotciv.standard;

import hotciv.framework.*;

public class EpsilonCivFactory implements GameFactory {
    @Override
    public ActionStrategy createActionStrategy() {
        return null;
    }

    @Override
    public AgingStrategy createAgingStrategy() {
        return new AlphaAgingStrategy();
    }

    @Override
    public MapStrategy createMapStrategy() { return new AlphaMapStrategy(); }

    @Override
    public WinningStrategy createWinningStrategy() {
        return null;
    }
}
