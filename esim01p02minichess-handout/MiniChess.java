class MiniChess {
    // Write your code here
    public static char[][] createEmptyBoard(int size) {
        var board = new char[size][size];

        for (var i = 0; i < board.length; i++) {
            for (var j = 0; j < board[i].length; j++ ) {
                board[i][j] = '.';
            }
        }

        return board;
    }

    public static boolean moveRook(char[][] board, int r, int c, int r2, int c2) {
        if ((r < 0 || r >= board.length) || (c < 0 || c >= board.length) ||
            (r2 < 0 || r2 >= board.length) || (c2 < 0 || c2 >= board.length)) {
            return false;
        } else if (board[r][c] != 'R' || board[r2][c2] != '.' ||
                   (r != r2 && c != c2)) {
            return false;
        } else {
            board[r][c] = '.';
            board[r2][c2] = 'R';
            return true;
        }
    }

    public static boolean moveBishop(char[][] board, int r, int c, int r2, int c2) {
        if ((r < 0 || r >= board.length) || (c < 0 || c >= board.length) ||
            (r2 < 0 || r2 >= board.length) || (c2 < 0 || c2 >= board.length)) {
            return false;
        } else if (board[r][c] != 'B' || board[r2][c2] != '.' ||
                   (Math.abs(r - r2) != Math.abs(c - c2))) {
            return false;
        } else {
            board[r][c] = '.';
            board[r2][c2] = 'B';
            return true;
        }
    }
}