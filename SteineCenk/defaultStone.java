package SteineCenk;
import game_board_movement.Position;

public class defaultStone extends abstractPlayStone {

    public defaultStone(String steinName, String farbe) {
        super(steinName, farbe);
    }

    @Override
    public void anzeigen() {
        System.out.println("default stein"+ getName() + ", Farbe: " + getfarbe());
    }

   @Override
    public void moveStone(Position newPosition) {
        super.moveStone(newPosition);
       System.out.println("default stein " + getName() + " moved to position: (" + newPosition.x + ", " + newPosition.y + ")");
 }
}



