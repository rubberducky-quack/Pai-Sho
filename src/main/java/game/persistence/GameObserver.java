package game.persistence;

import game.persistence.GameState;


public interface GameObserver {
    void onGameStateChanged(GameState state);
}
