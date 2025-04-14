public class ConsoleFrontEnd {
    private static final int RADIUS = 6;
    private static final int DIAMETER = RADIUS * 2 + 1;
    private static final int CENTER = RADIUS;

    enum Player { RED, BLUE }

    static class Tile {
        Player owner;
        String symbol;

        Tile(Player owner, String symbol) {
            this.owner = owner;
            this.symbol = symbol;
        }

        String display() {
            return (owner == Player.RED ? "\u001B[31m" : "\u001B[34m") + symbol + "\u001B[0m";
        }
    }

    public static void main(String[] args) {
        Tile[][] board = new Tile[DIAMETER][DIAMETER];
        board[CENTER][CENTER] = new Tile(null, "★");
        board[CENTER+2][CENTER] = new Tile(Player.RED, "⛰");
        board[CENTER-1][CENTER+3] = new Tile(Player.BLUE, "🌊");

        printInterface(board, Player.RED, 7, 5, 2, 3);
    }

    private static void printInterface(Tile[][] board, Player current,
                                       int redTiles, int blueTiles,
                                       int redCaptured, int blueCaptured) {
        String[] infoPanel = createInfoPanel(current, redTiles, blueTiles, redCaptured, blueCaptured);
        String[] boardPanel = createBoardPanel(board);

        for(int i = 0; i < DIAMETER; i++) {
            System.out.println(infoPanel[i] + "  " + boardPanel[i]);
        }
    }

    private static String[] createInfoPanel(Player current, int redTiles,
                                            int blueTiles, int redCaptured,
                                            int blueCaptured) {
        return new String[] {
                "╔══════════════╗",
                "║   PAI SHO    ║",
                "╟──────────────╢",
                "║ Turn: " + (current == Player.RED ? "RED " : "BLUE") + " ║",
                "╟──────────────╢",
                "║ RED          ║",
                "║ Tiles: \u001B[31m" + redTiles + "     \u001B[0m║",
                "║ Captured: \u001B[34m" + blueCaptured + "  \u001B[0m║",
                "╟──────────────╢",
                "║ BLUE         ║",
                "║ Tiles: \u001B[34m" + blueTiles + "     \u001B[0m║",
                "║ Captured: \u001B[31m" + redCaptured + "  \u001B[0m║",
                "╟──────────────╢",
                "║ [Q]uit       ║",
                "╚══════════════╝"
        };
    }

    private static String[] createBoardPanel(Tile[][] board) {
        String[] panel = new String[DIAMETER];
        for(int y = 0; y < DIAMETER; y++) {
            StringBuilder sb = new StringBuilder();
            for(int x = 0; x < DIAMETER; x++) {
                if(isInCircle(x, y)) {
                    Tile t = board[x][y];
                    sb.append(t != null ? t.display() : "◦");
                } else {
                    sb.append(" ");
                }
            }
            panel[y] = sb.toString();
        }
        return panel;
    }

    private static boolean isInCircle(int x, int y) {
        int dx = x - CENTER;
        int dy = y - CENTER;
        return (dx*dx + dy*dy) <= RADIUS*RADIUS;
    }
}