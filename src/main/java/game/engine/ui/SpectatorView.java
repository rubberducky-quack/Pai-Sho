package game.engine.ui;

import game.persistence.GameObserver;
import game.persistence.GameState;

/**
 * Observer that automatically updates whenever the GameState changes.
 */
public class SpectatorView implements GameObserver {


    @Override
    public void onGameStateChanged(GameState state) {
        System.out.println("\n🔭 [SpectatorView] --- Game State Update ---");
        System.out.println(state.getBoard()); // shows the board
        System.out.println("🎯 Current player: " + state.getPlayers().get(state.getCurrentPlayerIndex()).getPlayername());
        System.out.println("🔭 -----------------------------------------\n");
    }
}
