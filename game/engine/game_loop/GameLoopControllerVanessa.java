package game.engine.game_loop;

import game.board.GameBoard;
import game.board.Position;
import game.player.Player;
import game.pieces.StoneInterface;
import game.pieces.StandardStone;

import java.util.Scanner;

public class GameLoopControllerVanessa {
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    private final GameBoard gameBoard;
    private final int harmonyWinCondition;
    private boolean gameRunning;
    private int turnCounter;

    public GameLoopControllerVanessa(Player p1, Player p2, int boardWidth, int boardHeight, int harmonyWinCondition) {
        this.player1 = p1;
        this.player2 = p2;
        this.gameBoard = new GameBoard(boardWidth, boardHeight); // Initialize board with custom dimensions
        this.harmonyWinCondition = harmonyWinCondition;
        this.currentPlayer = player1;
        this.gameRunning = true;
        this.turnCounter = 0;
    }

    public void startGame() {
        log("Game starts now!");
        Scanner scanner = new Scanner(System.in);

        while (gameRunning) {
            log("Current player: " + currentPlayer.getName());
            gameBoard.printBoard();  // Print the current board state

            int harmonies = gameBoard.calculateHarmonies(currentPlayer);
            currentPlayer.setHarmonyCount(harmonies);

            if (harmonies >= harmonyWinCondition) {
                log(currentPlayer.getName() + " wins with " + harmonies + " harmonies!");
                gameRunning = false;
            } else {
                playerMove(scanner);  // Handle the player's move
                turnCounter++;

                if (turnCounter > 100) {
                    log("It's a tie...! Been too many turns already without a winner.");
                    gameRunning = false;
                } else {
                    advanceTurn();
                }
            }
        }
        log("Game over... Maybe next time!");
    }

    private void playerMove(Scanner scanner) {
        System.out.println("Enter your move (row and column) for " + currentPlayer.getName() + ": ");
        int row = scanner.nextInt();
        int col = scanner.nextInt();

        // Convert the coordinates into a Position object
        Position position = new Position(col, row);

        // Check if the move is valid and if the tile is playable
        if (gameBoard.isValidPosition(position) && gameBoard.isPlayable(position)) {
            // Place the stone manually on the board
            StoneInterface stone = new StandardStone(currentPlayer);  // Assuming StandardStone implements StoneInterface
            gameBoard.getTile(position).setStone(stone);
            log(currentPlayer.getName() + " placed a stone at (" + row + ", " + col + ")");
        } else {
            log("Invalid move! Try again.");
            playerMove(scanner);  // Recursively prompt for a valid move
        }
    }

    private void advanceTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    private void log(String message) {
        System.out.println(message);
    }
}
