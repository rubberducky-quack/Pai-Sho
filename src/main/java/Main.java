import ch.qos.logback.classic.Logger;
import game.engine.game_loop.GameLoopController;

public class Main {
    private static Logger logger;

    public static void main(String[] args) {
        try {
            logger.info("Starting GameLoopController...");
            new GameLoopController().startGame();
            logger.info("Game finished normally.");
        } catch (Exception e) {
            logger.error("A critical error occurred, terminating the game.", e);
            System.out.println("\nGame terminated unexpectedly. Please see logs for details.");
        } //hallo hallo test
    }
}

