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
        this.gameBoard = new GameBoard(); // to be implemented next
        this.harmonyWinCondition = harmonyWinCondition;
        this.currentPlayer = player1;
        this.gameRunning = true;
        this.turnCounter = 0;
    }

    public void startGame() {
        log("Game starts now!");
        Scanner scanner = new Scanner(System.in);

        try {
            while (gameRunning) {
                log("Current player: " + currentPlayer.getName());
                gameBoard.printBoardState();  // to be implemented

                int harmonies = gameBoard.calculateHarmonies(currentPlayer);  // to be implemented
                currentPlayer.setHarmonyCount(harmonies);

                if (harmonies >= harmonyWinCondition) {
                    log(currentPlayer.getName() + " wins with " + harmonies + " harmonies!");
                    gameRunning = false;
                } else {
                    handlePlayerMove(scanner);
                    turnCounter++;

                    if (turnCounter > 100) {
                        log("It's a tie! Too many turns without a winner.");
                        gameRunning = false;
                    } else {
                        switchTurn();
                    }
                }
            }
        } finally {
            scanner.close();
            log("Game over... Maybe next time!");
        }
    }

    private void handlePlayerMove(Scanner scanner) {
        boolean validMove = false;

        while (!validMove) {
            System.out.println("Enter your move (row and column) for " + currentPlayer.getName() + ":");

            int row = readInt(scanner, "Row: ");
            int col = readInt(scanner, "Column: ");

            Position position = new Position(col, row);

            if (gameBoard.isValidPosition(position) && gameBoard.isPlayable(position)) {
                StoneInterface stone = new StandardStone(currentPlayer, "bscStone", currentPlayer.getColor());
                // assumes constructor exists
                gameBoard.getTile(position).setStone(stone);
                log(currentPlayer.getName() + " placed a stone at (" + row + ", " + col + ")");
                validMove = true;
            } else {
                log("Invalid move! That tile is not playable.");
            }
        }
    }

    private int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            } else {
                System.out.println("Please enter a valid number.");
                scanner.next(); // discard invalid input
            }
        }
    }

    private void switchTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    private void log(String message) {
        System.out.println(message);
    }
}
