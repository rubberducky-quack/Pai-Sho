import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import game.engine.game_loop.GameLoopController;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class); // Initialized properly

    public static void main(String[] args) {
        try {
            logger.info("Starting GameLoopController...");
            new GameLoopController().startGame();
            logger.info("Game finished normally.");
        } catch (Exception e) {
            logger.error("A critical error occurred, terminating the game.", e);
            System.out.println("\nGame terminated unexpectedly. Please see logs for details.");
        } //hello
    }
}
