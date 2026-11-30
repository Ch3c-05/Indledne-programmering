class CowSay {
    // Write your code here
    public static void main(String[] args) throws java.io.FileNotFoundException {
        // Input: terminal if there are no arguments, otherwise the file in args[0]
        java.util.Scanner s;
        if (args.length == 0) {
            s = new java.util.Scanner(System.in);
        } else {
            s = new java.util.Scanner(new java.io.File(args[0]));
        }

        var text = s.nextLine();
        s.close();
        String[] words = text.split(" ");

        String line = "";
        String border1 = "_".repeat(41);
        String border2 = "-".repeat(41);
        String output = " " + border1 + System.lineSeparator();
        String cow = """
                \\   ^__^
                 \\  (oo)\\_______
                    (__)\\       )\\/\\
                        ||----w |
                        ||     ||\
        """;
        for (var i = 0; i < words.length; i++) {
            if (line.length() == 0) {
                line = words[i];
            } else if (line.length() + 1 + words[i].length() <= 39) {
                line = line + " " + words[i];
            } else {
                output = output + format(line) + System.lineSeparator();
                line = words[i];
            }
        }
        output = output + format(line) + System.lineSeparator() + " " + border2;

        // The complete text: the speech bubble followed by the cow
        var result = output + System.lineSeparator() + cow;

        // Output: file if there are two arguments, otherwise the terminal
        if (args.length == 2) {
            var writer = new java.io.PrintWriter(args[1]);
            writer.println(result);
            writer.close();
        } else {
            IO.println(result);
        }
    }

    static String format(String line) {
        var spaces = 39 - line.length();

        String padding = " ".repeat(spaces);
        return "| " + line + padding + " |";
    }
}
