package game.ruleset.harmony_check;
import game.board.GameBoard;
import game.board.Position;
import game.pieces.AbstractStone;
import game.player.PlayerCenk;


public class WinCheck {

    private static final int WIN_LENGTH = 5;

    public static boolean checkWin(GameBoard board, PlayerCenk player) {
        for (int x = 0; x < board.getWidth(); x++) {
            for (int y = 0; y < board.getHeight(); y++) {
                Position pos = new Position(x, y);
                if (board.isValidPosition(pos)) {
                    if (isWinningLine(board, pos, player)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean isWinningLine(GameBoard board, Position pos, PlayerCenk player) {
        return countInDirection(board, pos, 1, 0, player) >= WIN_LENGTH || // horizontal
                countInDirection(board, pos, 0, 1, player) >= WIN_LENGTH || // vertical
                countInDirection(board, pos, 1, 1, player) >= WIN_LENGTH || // diagonal ↘
                countInDirection(board, pos, 1, -1, player) >= WIN_LENGTH;  // diagonal ↗
    }

    private static int countInDirection(GameBoard board, Position pos, int dx, int dy, PlayerCenk player) {
        int count = 0;
        int x = pos.getX();
        int y = pos.getY();

        for (int i = 0; i < WIN_LENGTH; i++) {
            Position current = new Position(x + i * dx, y + i * dy);
            if (!board.isValidPosition(current)) break;

            AbstractStone stone = board.getTile(current).getStone();
            if (stone != null && stone.getOwner().equals(player)) {
                count++;
            } else {
                break;
            }
        }

        return count;
    }
}
    // set or move
    //check for linear
    //check for circular/ square
    //setHarmonyGoal(); //method

