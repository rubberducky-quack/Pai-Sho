package game.engine.ui; // TODO maybe create ui package (?)

import game.board.GameBoard;
import game.player.Player;

/**
 * ui to connect front with/ to backend
 */

public interface FrontendInterface {

    GameBoard getGameBoard();
    Player getCurrentPlayer();
    void advanceTurn();
    void startGame();

    //void displayBoard();
    void displayPlayer(Player player);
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
