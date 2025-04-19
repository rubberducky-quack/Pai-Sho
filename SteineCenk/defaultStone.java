package SteineCenk;
import game_board_movement.Position;
import player_package.Player;
public class defaultStone extends abstractPlayStone {

    public defaultStone(Player owner,String steinName, String farbe) {
        super(owner, steinName, farbe);
    }

    @Override
    public void anzeigen() {
        System.out.println("default stein"+ getName() + ", Farbe: " + getfarbe() + ",Besitzer: " + getOwner().getName());   
    }

   @Override
    public void moveStone(Position newPosition) {
        super.moveStone(newPosition);
       System.out.println("default stein " + getName() + " moved to position: (" + newPosition.x + ", " + newPosition.y + ") by Player#" + getOwner().getId());
    }
}



