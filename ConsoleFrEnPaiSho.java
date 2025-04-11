public class ConsoleFrEnPaiSho {
    private static String[] buildInfoRows(Player currentPlayer, int p1Tiles, int p2Tiles,
                                          int p1Captured, int p2Captured) {
        return new String[] {
                "╔═══════════════╗",
                "║ Game Status   ║",
                "╟───────────────╢",
                currentPlayer == Player.ONE ? "║ Current: RED  ║" : "║ Current: BLUE ║",
                "╟───────────────╢",
                "║ RED Player    ║",
                "║ Tiles: " + ANSI_RED + p1Tiles + "    " + ANSI_RESET + "║",
                "║ Captured: " + ANSI_BLUE + p1Captured + " " + ANSI_RESET + "║",
                "╟───────────────╢",
                "║ BLUE Player   ║",
                "║ Tiles: " + ANSI_BLUE + p2Tiles + "    " + ANSI_RESET + "║",
                "║ Captured: " + ANSI_RED + p2Captured + " " + ANSI_RESET + "║",
                "╚═══════════════╝"
        };
    }


}
