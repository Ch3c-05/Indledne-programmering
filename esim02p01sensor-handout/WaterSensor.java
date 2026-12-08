class WaterSensor {
    // Write your code here
    public static void main(String[] args) {
        var s = new java.util.Scanner(System.in);
    
        var over = 0;
        var count = 0;
        var aboveTreshold = 0;
        var prevTemp = 0;

        boolean hasPrev = false;

        while (s.hasNextInt()) {
            var d = s.nextInt();
            count++;

            if (hasPrev) {
                if (d > prevTemp) {
                    over++;
                }
            }

            if (d != 0) {
                aboveTreshold++;
            }

            prevTemp = d;
            hasPrev = true;
        }

        for (var i = 0; i < args.length; i++){
            if (args[i].equals("overflows")) {
                System.out.println("Number of overflows: " + over);
            } else if (args[i].equals("safety-report")) {
                var safeLevel = count - aboveTreshold; 
                double percentage = (double)(safeLevel) * 100 / count;

                System.out.println("Total sensor readings: " + count);
                System.out.println("Above-threshold sensor readings: " + aboveTreshold);
                System.out.println("Percentage of safe readings: " + (int)(percentage) + "%");
            }
        }

        s.close();
    }
}
