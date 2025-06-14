import game.engine.game_loop.GameLoopController;
import game.engine.ui.SpectatorView;
import game.persistence.GameState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        try {
            logger.info("Starting GameLoopController...");


            GameLoopController controller = new GameLoopController();

            GameState state = controller.getGameState();  // <- make sure this method exists in GameLoopController
            state.registerObserver(new SpectatorView());

            controller.startGame();

            logger.info("Game finished normally.");
        } catch (Exception e) {
            logger.error("A critical error occurred, terminating the game.", e);
            System.out.println("\nGame terminated unexpectedly. Please see logs for details.");
        }
    }
}
