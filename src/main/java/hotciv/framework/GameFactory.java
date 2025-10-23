package hotciv.framework;

public interface GameFactory {
    ActionStrategy createActionStrategy();
    AgingStrategy createAgingStrategy();
    BattleStrategy createBattleStrategy();
    MapStrategy  createMapStrategy();
    WinningStrategy createWinningStrategy();
    BattleStrategy createBattleStrategy();
}
