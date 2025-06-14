package game.persistence;

public interface GameObserver {
    void onGameStateChanged(GameState state);
}
