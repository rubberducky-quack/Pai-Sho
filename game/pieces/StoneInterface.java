package game.pieces;

import game_board_movement.Position;


public interface StoneInterface {

    String getColor();
    String getName();
    void display();
    void moveStone(Position newPosition);


}
