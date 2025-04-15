package SteineCenk;
import game_board_movement.Position;


import player_package.Player;

public class Stone {
    private Position position;
    private final Player owner;
    private boolean placed;
    private boolean win;

    public Stone(Player owner) {
        this.owner = owner;
        this.placed = false;
        this.win = false;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
        this.placed = true;
    }

    public Player getOwner() {
        return owner;
    }

    public boolean isPlaced() {
        return placed;
    }

    public boolean isWin() {
        return win;
    }

    public void setWin(boolean win) {
        this.win = win;
    }
}