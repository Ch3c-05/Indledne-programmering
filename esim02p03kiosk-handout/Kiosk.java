// Write your code here
abstract class Kiosk {
    private String location;
    private String manager;
    private String cashier;

    public Kiosk(String location, String manager, String cashier) {
        this.location = location;
        this.manager = manager;
        this.cashier = cashier;
    }

    public static Kiosk[] loadKiosks(String filename) throws java.io.FileNotFoundException {
        var file = new java.io.File(filename);
        var s = new java.util.Scanner(file);

        var n = Integer.parseInt(s.nextLine());

        var kiosks = new Kiosk[n];

        for (var i = 0; i < kiosks.length; i++) {
            var line = s.nextLine();
            var parts = line.split(",");
            
            if (parts[0].equals("small")) {
                kiosks[i] = new SmallKiosk(parts[1], parts[2]);
            } else if (parts[0].equals("large")) {
                    kiosks[i] = new LargeKiosk(parts[1], parts[2], parts[3]);
                }
            
        }
        s.close();
        
        return kiosks;
    }

    public String getLocation() {
        return this.location;
    }

    public String getManager() {
        return this.manager;
    }

    public String getCashier() {
        return this.cashier;
    }
}

class SmallKiosk extends Kiosk {
    public SmallKiosk(String location, String manager) {
        super(location, manager, manager);
    } 
}

class LargeKiosk extends Kiosk {
    public LargeKiosk(String location, String manager, String cashier) {
        super(location, manager, cashier);
    }
}
