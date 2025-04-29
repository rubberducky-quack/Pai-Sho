package game.engine.game_loop;

import game.ruleset.harmony_check.WinCheck;
import game.player.Player;
import game.board.GameBoard;


public class GameLoopController {
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    private final GameBoard board;
    private final int harmonyWinCondition;
    private boolean gameRunning;

    public GameLoopController(Player p1, Player p2, GameBoard board, int harmonyWinCondition) {
        this.player1 = p1;
        this.player2 = p2;
        this.board = board;
        this.harmonyWinCondition = harmonyWinCondition;
        this.currentPlayer = player1;
        this.gameRunning = true;
    }

    public void startGame() {
        log("Game starts now!");

        while (gameRunning) {
            log("Current player: " + currentPlayer.getName());

            if (!currentPlayer.makeMove(board)) {
                log("Move is invalid, please try again.");
                continue;
            }

            int harmonies = board.calculateHarmonies(currentPlayer);
            currentPlayer.setHarmonyCount(harmonies);

            if (harmonies >= harmonyWinCondition) {
                log(currentPlayer.getName() + " wins with " + harmonies + " harmonies!");
                gameRunning = false;
            } else {
                advanceTurn();
            }
        }

        log("Game over... Maybe next time!");
    }

    private void advanceTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    } // FIXME may be set diff to allow usage for FrontEnd

    private void log(String message) {
        System.out.println(message);
    }
}


