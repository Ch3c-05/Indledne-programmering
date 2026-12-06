class MinMax {
    public static void main(String[] args) {
        // Write your code here
        var s = new java.util.Scanner(System.in);
        s.useLocale(java.util.Locale.ENGLISH);

        
        boolean hasPrev = false;
        var min = 0;

        while (s.hasNextInt()) {
            var d = s.nextInt();

            if (hasPrev) {
                if (d > min) {
                    d = min;
                }
            }
            min = d;
            hasPrev = true;
        }
        
        for (var i = 0; i < args.length; i++) {
            if (args[i].equals("min")){
                System.out.println("Minimum value: " + min);
            }   
        }

        s.close();
    }
}
