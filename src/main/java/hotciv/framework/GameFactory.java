package hotciv.framework;

public interface GameFactory {
    ActionStrategy createActionStrategy();
    AgingStrategy createAgingStrategy();
    MapStrategy  createMapStrategy();
    WinningStrategy createWinningStrategy();
    BattleStrategy createBattleStrategy();
}
