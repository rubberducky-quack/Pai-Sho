package game.engine.ui;

import game.board.GameBoard;

import game.player.PlayerCenk;

/**
 * ui to connect front with backend
 */

public interface FrontendInterface {

    GameBoard getGameBoard();
    PlayerCenk getCurrentPlayer();
    void advanceTurn();
    void startGame();

    //void displayBoard();
    void displayPlayer(PlayerCenk player);
    void printScore();
    void printGameBoard(GameBoard gameBoard);

    /**
     *  interface-meth() aufrufen
     *  player
     *  stones
     *  uml
     *
     */

}
