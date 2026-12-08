// Do not modify this file!

class Task02Test02 {
    public static void main(String[] args) {
        var board = MiniReversi.createInitialBoard(4);

        System.out.println("Board:");
        TestUtils.displayBoard(board);
        System.out.println("");

        System.out.print("Trying to play a white piece at 0,3... ");
        if (MiniReversi.playWhite(board, 0, 3)) {
            System.out.println("OK.");
        } else {
            System.out.println("Failed!");
        }
        System.out.println("The board is now:");
        TestUtils.displayBoard(board);

        System.out.println("");
        System.out.print("Trying to play a white piece at 0,3... ");
        if (MiniReversi.playWhite(board, 0, 3)) {
            System.out.println("OK.");
        } else {
            System.out.println("Failed!");
        }
        System.out.println("The board is now:");
        TestUtils.displayBoard(board);

        System.out.println("");
        System.out.print("Trying to play a black piece at 1,3... ");
        if (MiniReversi.playBlack(board, 1, 3)) {
            System.out.println("OK.");
        } else {
            System.out.println("Failed!");
        }
        System.out.println("The board is now:");
        TestUtils.displayBoard(board);

        System.out.println("");
        System.out.print("Trying to play a black piece at 1,3... ");
        if (MiniReversi.playBlack(board, 1, 3)) {
            System.out.println("OK.");
        } else {
            System.out.println("Failed!");
        }
        System.out.println("The board is now:");
        TestUtils.displayBoard(board);

        System.out.println("");
        System.out.print("Trying to play a black piece at 1,4... ");
        if (MiniReversi.playBlack(board, 1, 4)) {
            System.out.println("OK.");
        } else {
            System.out.println("Failed!");
        }
        System.out.println("The board is now:");
        TestUtils.displayBoard(board);

        System.out.println("");
        System.out.print("Trying to play a white piece at 1,4... ");
        if (MiniReversi.playWhite(board, 1, 4)) {
            System.out.println("OK.");
        } else {
            System.out.println("Failed!");
        }
        System.out.println("The board is now:");
        TestUtils.displayBoard(board);

        System.out.println("");
        System.out.print("Trying to play a black piece at 4,1... ");
        if (MiniReversi.playBlack(board, 4, 1)) {
            System.out.println("OK.");
        } else {
            System.out.println("Failed!");
        }
        System.out.println("The board is now:");
        TestUtils.displayBoard(board);

        System.out.println("");
        System.out.print("Trying to play a white piece at 4,1... ");
        if (MiniReversi.playWhite(board, 4, 1)) {
            System.out.println("OK.");
        } else {
            System.out.println("Failed!");
        }
        System.out.println("The board is now:");
        TestUtils.displayBoard(board);

        System.out.println("");
        System.out.print("Trying to play a white piece at 3,1... ");
        if (MiniReversi.playWhite(board, 3, 1)) {
            System.out.println("OK.");
        } else {
            System.out.println("Failed!");
        }
        System.out.println("The board is now:");
        TestUtils.displayBoard(board);
    }
}
