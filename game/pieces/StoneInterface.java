package game.pieces;

import game.player.Player;
import game.board.Position;


public interface StoneInterface {

    String getColor();
    String getName();


    Position getPosition();

    void display();
    void moveStone(Position newPosition);
    Player getOwner();


}
