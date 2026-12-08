// Do not modify this file!

class Task01Test01 {
    public static void main(String[] args) {
        var custInfos = new String[][] {
            {null, "1234565678123446", "DK46ABCD12345612345678"},
            {"", "1234565678123446", "DK46ABCD12345612345678"},
            {" ", "1234565678123446", "DK46ABCD12345612345678"},
            {"   ", "1234565678123446", "DK46ABCD12345612345678"},
            {"Bob", "1234565678123446", "DK46ABCD12345612345678"},
            {"Astrid Astrup", "1234565678123446", "DK46ABCD12345612345678"},
            {"Astrid  Astrup", "1234565678123446", "DK46ABCD12345612345678"},
            {" Astrid Astrup", "1234565678123446", "DK46ABCD12345612345678"},
            {"Astrid Astrup ", "1234565678123446", "DK46ABCD12345612345678"},
            {"Astrid K Astrup", "1234565678123446", "DK46ABCD12345612345678"},
            {"Astrid Kaj Astrup ", "1234565678123446", "DK46ABCD12345612345678"},
            {"Astrid Kaj Astrup", "1234565678123446", "DK46ABCD12345612345678"},
            {"John Ronald Reuel Tolkien", "1234565678123446", "DK46ABCD12345612345678"},
            {"John Ronald  Reuel Tolkien", "1234565678123446", "DK46ABCD12345612345678"}
         };

        TestUtils.tryCreateCustomer(custInfos);
    }
}
