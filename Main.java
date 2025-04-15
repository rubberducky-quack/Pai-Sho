import game_board_movement.GameBoard;
import game_board_movement.Position;
import player_package.Player;

public class Main {
    public static void main(String[] args) {

        GameBoard board = new GameBoard(10, 10);

        Position center = new Position(5, 5);
        System.out.println("Center valid? " + board.isPositionValid(center));
        // true

        Position edge = new Position(0, 0);
        System.out.println("Edge valid? " + board.isPositionValid(edge));
        // false

        // Create a dummy player or use your game logic to create one.
        Player player = new Player("Player1", "Red");
        if (board.placeStone(center, new Stone(player))) {
            System.out.println("Stone placed successfully!");
        }

        System.out.println("Is center occupied? " + board.isPositionOccupied(center)); // true

    }
}

