// Do not modify this file!

class Task03Test01 {
    public static void main(String[] args) throws java.io.IOException {
        var filename = "kiosks1.txt";

        System.out.println("Reading kiosks from the file: " + filename + "...");
        var kiosks = Kiosk.loadKiosks(filename);

        TestUtils.displayKiosksWithType(kiosks);
    }
}
