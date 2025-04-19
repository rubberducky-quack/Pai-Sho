package SteineCenk;
import player_package.*;
import game_board_movement.Position;

public abstract class abstractPlayStone implements playStoneMove {
    private String steinName;
    private String farbe;
    private Position position;
    private final Player owner;

    public abstractPlayStone(Player owner,String steinName, String farbe) {
        this.owner = owner;
        this.steinName = steinName;
        this.farbe = farbe;
    }


    @Override
    public String getfarbe() {
        return farbe;
    }

    @Override
    public String getName() {
        return steinName;
    }

    @Override
    public void anzeigen() {
        System.out.println("Stein " + steinName + " farbe: " + farbe);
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
 




