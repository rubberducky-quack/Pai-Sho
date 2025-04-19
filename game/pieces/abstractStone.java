package game.pieces;
import player_package.*;
import game_board_movement.Position;

public abstract class abstractStone implements StoneInterface {
    private String stoneName;
    private String color;
    private Position position;
    private final Player owner;

    public abstractStone(Player owner, String stoneName, String color) {
        this.owner = owner;
        this.stoneName = stoneName;
        this.color = color;
    }


    @Override
    public String getColor() {
        return color;
    }

    @Override
    public String getName() {
        return stoneName;
    }

    @Override
    public void display() {
        System.out.println("Stone " + stoneName + " color: " + color);
    }


    @Override
 public void moveStone(Position newPosition) {
 this.position = newPosition;
 }

 public Position getPosition() {
 return position;
 }

 public Player getOwner() {
 return owner;
 }

}
 




