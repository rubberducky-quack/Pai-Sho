package game.engine.ui;

import game.board.GameBoard;
import game.board.Position;
import game.engine.game_loop.turns.MovementController;
import game.pieces.AbstractStone;
import game.pieces.StandardStone;

import game.player.PlayerCenk;
import game.engine.game_loop.GameLoopController;
import java.util.InputMismatchException; // handling input exceptions
import java.util.Scanner;


public class ConsoleFrontEnd implements FrontendInterface{

    /** NOTE TO SELF:
     *  implement/ reuse a check for current gamestate
     *  implement a printScore() method a bit like tetris scoreboard
     *  implement a printGameBoard() method visually showing the gameboard, with predef. symbls iirc:
     *  #-unplayable
     *  .-unoccupied
     *  1-player1 occupies this tile
     *  2-player2 occupies this tile
     */
    private final GameBoard gameBoard;
    // private final MovementController movementController;
    private final PlayerCenk player1;
    private final PlayerCenk player2;
    private PlayerCenk currentPlayer;
    private final Scanner scanner;

    private static final char UNPLAYABLE = '#';
    private static final char UNOCCUPIED = '.';
    private static final char PLAYER1 = '1';
    private static final char PLAYER2 = '2';
    private static final char UNDEFINED = '?'; // for DEBUG


    public ConsoleFrontEnd(GameBoard gameBoard, PlayerCenk player1, PlayerCenk player2, Scanner scanner) {
        this.gameBoard = gameBoard;
        this.player1 = player1;
        this.player2 = player2;
        this.scanner = scanner;
    }
    @Override
    public GameBoard getGameBoard() {
        return gameBoard;
    }
    @Override
    public PlayerCenk getCurrentPlayer() {
        return currentPlayer;
    }
    @Override
    public void advanceTurn() {
        currentPlayer = currentPlayer.equals(player1) ? player2 : player1;
        System.out.println("curr player: " + currentPlayer);
    }

    /**
     *
     */
    @Override
    public void startGame() {

    }

    /**
     * @param player
     */
    @Override
    public void displayPlayer(PlayerCenk player) {

    }

    /**
     *
     */
    @Override
    public void printScore() {

    }

    /**
     * @param gameBoard
     */
    @Override
    public void printGameBoard(GameBoard gameBoard) {

    }


}