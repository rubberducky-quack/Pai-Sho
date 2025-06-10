import game.engine.game_loop.GameLoopController;

public class Main {
    public static void main(String[] args) {

        // Create the controller (which handles all setup internally)
        // and immediately start the src.main.game loop.
        try {
            new GameLoopController().startGame();
        } catch (Exception e) {
            // Catch unexpected errors during setup or src.main.game loop
            System.err.println("\n#################################");
            System.err.println(" A CRITICAL ERROR OCCURRED:");
            e.printStackTrace(); // Essential for debugging TODO replace with Logger
            System.err.println("#################################");
            System.out.println("\nGame terminated unexpectedly. Please report this error.");
        }
        // todo add go back logic, hopefully qodana works now lala
        // framework of how to print unicode char o = 0x25A0;
    }

}

