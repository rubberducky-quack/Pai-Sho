import game.engine.game_loop.GameLoopController;


public class Main {
    public static void main(String[] args) {

        // Create the controller (which handles all setup internally)
        // and immediately start the game loop.
        try {
            new GameLoopController().startGame();
        } catch (Exception e) {
            // Catch unexpected errors during setup or game loop
            System.err.println("\n#################################");
            System.err.println(" A CRITICAL ERROR OCCURRED:");
            e.printStackTrace(); // Essential for debugging
            System.err.println("#################################");
            System.out.println("\nGame terminated unexpectedly. Please report this error.");
        }
        // FIXME Game starts but breaks instantly, need to check why

    }
}

