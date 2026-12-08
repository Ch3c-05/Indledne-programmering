// Do not modify this file!

class TestUtils {
    public static void displayKiosks(Kiosk[] kiosks) {
        System.out.println("List of kiosks:");
        for (var k: kiosks) {
            System.out.println(" - " + formatKiosk(k));
        }
    }

    public static void displayKiosksWithType(Kiosk[] kiosks) {
        System.out.println("Array of kiosk objects with their types:");
        for (var i = 0; i < kiosks.length; i++) {
            System.out.println(" - Kiosk " + i + " is of class " + kiosks[i].getClass().getSimpleName());
            System.out.println("       " + formatKiosk(kiosks[i]));
        }
        if (kiosks.length == 0) {
            System.out.println(" (the array is empty)");
        }
    }

    private static String formatKiosk(Kiosk k) {
        return k.getLocation()
                + "; manager: " + k.getManager()
                + "; cashier: " + k.getCashier();
    }
}
