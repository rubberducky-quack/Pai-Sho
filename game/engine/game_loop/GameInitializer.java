package game.engine.game_loop;
import game.board.GameBoard;

import java.util.Scanner;
/*
// Fixme this may need to be deleted, needs to be investigated if it is still needed
//player 1 and 2 are adressed seperatly, change code so just player is used

public class GameInitializer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Pai Sho!");

        // game.player.Player 1 setup: name and color selection
        System.out.print("game.player.Player 1, please enter your name: ");
        String player1Name = scanner.nextLine();

        System.out.print("game.player.Player 1, choose your color (e.g., Red, Blue, Green): ");
        String player1Color = scanner.nextLine();
        Player player1 = new Player(player1Name, player1Color);

        // game.player.Player 2 setup: name only (color will be assigned automatically)
        System.out.print("game.player.Player 2, please enter your name: ");
        String player2Name = scanner.nextLine();

        // Dynamically assign a color to game.player.Player 2.
        // For simplicity, we ensure game.player.Player 2’s color is different from game.player.Player 1’s.
        String player2Color = "Blue";
        if (player1Color.equalsIgnoreCase("Blue")) {
            player2Color = "Green";
        }
        Player player2 = new Player(player2Name, player2Color);

        // Output the assigned player information
        System.out.println("game.player.Player 1: " + player1.getName() + " - Color: " + player1.getColor());
        System.out.println("game.player.Player 2: " + player2.getName() + " - Color: " + player2.getColor());

        // Now that players are set up, you can initialize the game.board.GameBoard and start your game.
        GameBoard gameBoard = new GameBoard(10, 10);  // example dimensions
        // Continue with further game initialization as required...

        // Remember to close the scanner when done.
        scanner.close();
    }
}*/
