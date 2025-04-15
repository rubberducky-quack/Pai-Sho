package SteineCenk;

import game_board_movement.Position;


public interface playStoneMove {

    String getfarbe();
    String getName();
    void anzeigen();
    void moveStone(Position newPosition);


}
