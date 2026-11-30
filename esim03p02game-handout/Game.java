// Write your code here
class Game {
    // Task 2.1
    public static char[][] createPlayfield(int rows, int columns) {
        var playfield = new char[rows][columns];
        for (var r = 0; r < rows; r++) {
            for (var c = 0; c < columns; c++) {
                playfield[r][c] = '.';
            }
        }
        return playfield;
    }

    // Tasks 2.2 and 2.3
    public static boolean move(char[][] playfield, String direction) {
        int dr, dc;
        switch (direction) {
            case "up":    dr = -1; dc = 0;  break;
            case "down":  dr = 1;  dc = 0;  break;
            case "left":  dr = 0;  dc = -1; break;
            case "right": dr = 0;  dc = 1;  break;
            default: return false;
        }

        // find the player
        int pr = -1, pc = -1;
        for (var r = 0; r < playfield.length; r++) {
            for (var c = 0; c < playfield[r].length; c++) {
                if (playfield[r][c] == 'X') {
                    pr = r;
                    pc = c;
                }
            }
        }
        if (pr == -1) {
            return false;
        }
        int tr = pr + dr, tc = pc + dc;
        if (!inside(playfield, tr, tc)) {
            return false;
        }

        if (playfield[tr][tc] == '#') {
            int br = tr + dr, bc = tc + dc;
            if (!inside(playfield, br, bc) || playfield[br][bc] != '.') {
                return false;
            }
            playfield[br][bc] = '#';
        }

        playfield[tr][tc] = 'X';
        playfield[pr][pc] = '.';
        return true;
    }

    private static boolean inside(char[][] playfield, int r, int c) {
        return r >= 0 && r < playfield.length && c >= 0 && c < playfield[r].length;
    }
}