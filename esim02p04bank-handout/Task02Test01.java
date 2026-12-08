// Do not modify this file!

class Task02Test01 {
    public static void main(String[] args) {
        var custInfos = new String[][] {
            {"Astrid Astrup", "123456781234567", "DK46ABCD12345612345678"},
            {"Astrid Astrup", "1234567812345678", "DK46ABCD12345612345678"},
            {"Astrid Astrup", "12345678123456789", "DK46ABCD12345612345678"},
            {"Astrid Astrup", "123456781234567890", "DK46ABCD12345612345678"},
            {"Astrid Astrup", "1234567812345678901", "DK46ABCD12345612345678"},
            {"Astrid Astrup", "12345678123456789012", "DK46ABCD12345612345678"},
            {"Astrid Astrup", null, "DK46ABCD12345612345678"},
            {"Astrid Astrup", "", "DK46ABCD12345612345678"},
            {"Astrid Astrup", " ", "DK46ABCD12345612345678"},
            {"Astrid Astrup", "blah", "DK46ABCD12345612345678"},
            {"Astrid Astrup", "123456781234567B", "DK46ABCD12345612345678"},
            {"Astrid Astrup", "0123123423454567", "DK46ABCD12345612345678"}
         };

        TestUtils.tryCreateCustomer(custInfos);
    }
}
