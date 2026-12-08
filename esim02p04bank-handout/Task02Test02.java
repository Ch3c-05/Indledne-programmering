// Do not modify this file!

class Task02Test02 {
    public static void main(String[] args) {
        var debitCards = new String[] {
            "123456781234567",
            "1234567812345678",
            "12345678123456789",
            "123456781234567890",
            "1234567812345678901",
            "12345678123456789012",
            null,
            "",
            " ",
            "blah",
            "123456781234567B",
            "0123123423454567"
         };

        TestUtils.trySetDebitCard(debitCards);
    }
}
