class WaterTemps {
    public static void main(String[] args) {
        // Write your code here 
        var s = new java.util.Scanner(System.in);
        s.useLocale(java.util.Locale.ENGLISH);

        double sum = 0;
        var count = 0;
        var drops = 0;
        var hasPrev = false;

        var n = s.nextLine();
        

        double prevTemp = 0;

        while (s.hasNextDouble()) {
            var d = s.nextDouble();
            count++;
            sum = sum + d;
            
            if (hasPrev) {
                if (d < prevTemp) {
                    drops++;
                }
            }
            prevTemp = d;
            hasPrev = true;
        }

        var ops = n.split(",");
        
        for (var i = 0; i < ops.length; i++) {
            if (ops[i].equals("average")) {
                var result = sum / count;
                System.out.println("Average temperature: " + result);
            } else if (ops[i].equals("drops")) {
                System.out.println("Number of temperature drops: " + drops);
            }
        }

        s.close();
    }
}
