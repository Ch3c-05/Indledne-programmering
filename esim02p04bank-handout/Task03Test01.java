// Do not modify this file!

class Task03Test01 {
    public static void main(String[] args) {
        var custInfos = new String[][] {
            {"Astrid Astrup", "1234565678123446", "DK46ABCD12345612345678"},
            {"Astrid Astrup", "1234565678123446", "DA46ABCD12345612345678"},
            {"Astrid Astrup", "1234565678123446", "DK46ABCD1234561234Z678"},
            {"Astrid Astrup", "1234565678123446", "DK46ABCD12345612345578"},
            {"Astrid Astrup", "1234565678123446", "DK46XYWZ12345612345678"},
            {"Astrid Astrup", "1234565678123446", "DK47ABCD12345612345679"},
            {"Astrid Astrup", "1234565678123446", "DK42ABCD12345612345679"},
            {"Astrid Astrup", "1234565678123446", "DK42ABCD12345644444444"},
            {"Astrid Astrup", "1234565678123446", "DK08ABCD12345611111111"},
            {"Astrid Astrup", "1234565678123446", "DK18ABCD12345611111111"},
            {"Astrid Astrup", "1234565678123446", "DK45ABCD1234562345678"},
            {"Astrid Astrup", "1234565678123446", "DK45ABCD12345602345678"},
            {"Astrid Astrup", "1234565678123446", "DK46ABCD123456123456780"},
            {"Astrid Astrup", "1234565678123446", null},
            {"Astrid Astrup", "1234565678123446", ""},
            {"Astrid Astrup", "1234565678123446", "blah"},
            {"Astrid Astrup", "1234565678123446", "DK4AABCD12345612345678"}
         };

        TestUtils.tryCreateCustomer(custInfos);
    }
}
