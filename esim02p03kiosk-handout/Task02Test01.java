// Do not modify this file!

class Task02Test01 {
    public static void main(String[] args) {
        var kiosks = new Kiosk[] {
            new LargeKiosk("Amager", "Laura Lautsen", "Bo Bro"),
            new SmallKiosk("Vesterport", "Lars Larsen"),
            new SmallKiosk("Nyhavn", "Astrid Astrup"),
            new LargeKiosk("Nyholm", "Nick Nicolajsen", "Judit Junker")
        };

        TestUtils.displayKiosks(kiosks);
    }

}
