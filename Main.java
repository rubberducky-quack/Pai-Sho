public class Main{
    public static void main(String[] args) {

        GameBoard board = new GameBoard(10, 10);

        Position center = new Position(5, 5);
        System.out.println("Center valid? " + board.isPositionValid(center));
        //true

        Position edge = new Position(0, 0);
        System.out.println("Edge valid? " + board.isPositionValid(edge));
        //false

        if (board.placeStone(center)) {
            System.out.println("Stone placed succesfully!");
        }

        System.out.println("Is center occupied? " + board.isPositionOccupied(center)); //true
    }

}

