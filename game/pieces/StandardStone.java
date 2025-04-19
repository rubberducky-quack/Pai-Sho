package game.pieces;
import game_board_movement.Position;
import player_package.Player;
public class StandardStone extends abstractStone {

    public StandardStone(Player owner, String stoneName, String color) {
        super(owner, stoneName, color);
    }

    @Override
    public void display() {
        System.out.println("default stone"+ getName() + ", color: " + getColor() + ", owner: " + getOwner().getName());
    }

   @Override
    public void moveStone(Position newPosition) {
        super.moveStone(newPosition);
       System.out.println("default stone " + getName() + " moved to position: (" + newPosition.x + ", " + newPosition.y + ") by Player#" + getOwner().getId());
    }
}



