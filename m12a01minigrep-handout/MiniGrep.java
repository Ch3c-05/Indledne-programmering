class MiniGrep {
    // Write your code here
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Error: expected 2 arguments, got " + args.length + " instead");
            return;
        }

        var searchString = args[0];
        var fileName = args[1];

        try {
            var s = new java.util.Scanner(new java.io.File(fileName));
            while (s.hasNextLine()) {
                var line = s.nextLine();
                if (line.contains(searchString)) {
                    System.out.println(line);
                }
            }
            s.close();
        } catch (java.io.FileNotFoundException e) {
            System.out.println("Error: file " + fileName + " not found");
        }
    }
}
