class MiniReversi {
    // Write your code here
    public static char[][] createInitialBoard(int n) {
        var board = new char[n][n];

        for (var i = 0; i < board.length; i++) {
            for (var j = 0; j < board[i].length; j++) {
                board[i][j] = '.';
            }
        }
        var lo = n/2 - 1;
        var hi = n/2;

        board[lo][lo] = 'W';
        board[hi][hi] = 'W';
        board[lo][hi] = 'B';
        board[hi][lo] = 'B';

        return board;
    }

    public static boolean playBlack(char[][] board, int r, int c) {
        return play(board, r, c, 'B');
    }

    public static boolean playWhite(char[][] board, int r, int c) {
        return play(board, r, c, 'W');
    }

    public static boolean play(char[][] board, int r, int c, char color) {
        if ((r < 0 || r >= board.length) || (c < 0 || c >= board.length)) {
            return false;
        }

        if (board[r][c] != '.') {
            return false;
        }

        char opponent = (color == 'B') ? 'W' : 'B';

        for (var dr = -1; dr <= 1; dr++) {
            for (var dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) {
                    continue;
                }
            
            var nr = r + dr;
            var nc = c + dc;
            if (nr >= 0 && nr < board.length && nc >= 0 && nc < board.length
                    && board[nr][nc] == opponent) {
                board[r][c] = color;
                return true;
            }
            }
        }
        return false;
    }
}
