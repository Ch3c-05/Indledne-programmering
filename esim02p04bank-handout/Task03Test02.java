// Do not modify this file!

class Task03Test02 {
    public static void main(String[] args) {
        var ibans = new String[] {
            "DK46ABCD12345612345678",
            "DK46ABCD1234561234567B",
            "DA46ABCD12345612345678",
            "DK46ABCD12345612345578",
            "DK46XYWZ12345612345678",
            "DK47ABCD12345612345679",
            "DK42ABCD12345612345679",
            "DK42ABCD12345644444444",
            "DK08ABCD12345611111111",
            "DK18ABCD12345611111111",
            "DK45ABCD1234562345678",
            "DK45ABCD12345602345678",
            "DK46ABCD123456123456780",
            null,
            "blah",
            "DK4AABCD12345612345678"
         };

        TestUtils.trySetIBAN(ibans);
    }
}
