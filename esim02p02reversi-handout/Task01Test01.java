// Do not modify this file!

class Task01Test01 {
    public static void main(String[] args) {
        var sizes = new int[] {2, 4, 6, 8};

        for (var n: sizes) {
            System.out.println("Board of size " + n + "x" + n + ":");
            var board = MiniReversi.createInitialBoard(n);
            TestUtils.displayBoard(board);
            System.out.println("");
        }
    }
}
