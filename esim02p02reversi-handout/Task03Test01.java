// Do not modify this file!

class Task03Test01 {
    public static void main(String[] args) {
        var board1 = MiniReversi.createInitialBoard(8);
        board1[1][1] = 'B';
        board1[1][2] = 'B';
        board1[1][3] = 'B';
        board1[2][5] = 'B';
        board1[4][7] = 'B';
        board1[1][0] = 'W';
        board1[1][5] = 'W';
        board1[2][4] = 'W';
        board1[4][5] = 'W';
        board1[4][6] = 'W';

        System.out.println("Board:");
        TestUtils.displayBoard(board1);

        System.out.print("Can we capture horizontally at (8,9)? ");
        if (MiniReversi.capturesHoriz(board1, 8, 9)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (2,2)? ");
        if (MiniReversi.capturesHoriz(board1, 2, 2)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (1,0)? ");
        if (MiniReversi.capturesHoriz(board1, 1, 0)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (1,1)? ");
        if (MiniReversi.capturesHoriz(board1, 1, 1)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (2,1)? ");
        if (MiniReversi.capturesHoriz(board1, 2, 1)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (1,5)? ");
        if (MiniReversi.capturesHoriz(board1, 1, 5)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (3,4)? ");
        if (MiniReversi.capturesHoriz(board1, 3, 4)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (4,3)? ");
        if (MiniReversi.capturesHoriz(board1, 4, 3)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.println("");

        var board2 = MiniReversi.createInitialBoard(4);
        board2[1][0] = 'B';
        board2[1][3] = 'W';
        board2[2][3] = 'B';

        System.out.println("Board:");
        TestUtils.displayBoard(board2);

        System.out.print("Can we capture horizontally at (1,0)? ");
        if (MiniReversi.capturesHoriz(board2, 1, 0)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (1,1)? ");
        if (MiniReversi.capturesHoriz(board2, 1, 1)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (2,1)? ");
        if (MiniReversi.capturesHoriz(board2, 2, 1)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (4,3)? ");
        if (MiniReversi.capturesHoriz(board2, 4, 3)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }

        System.out.print("Can we capture horizontally at (3,4)? ");
        if (MiniReversi.capturesHoriz(board2, 3, 4)) {
            System.out.println("Yes.");
        } else {
            System.out.println("No.");
        }
    }
}
