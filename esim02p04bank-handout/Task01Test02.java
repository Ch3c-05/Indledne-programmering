// Do not modify this file!

class Task01Test02 {
    public static void main(String[] args) {
        var names = new String[] {
            null,
            "",
            " ",
            "   ",
            "Bob",
            "Astrid Astrup",
            "Astrid  Astrup",
            " Astrid Astrup",
            "Astrid Astrup ",
            "Astrid K Astrup",
            "Astrid Kaj Astrup ",
            "Astrid Kaj Astrup",
            "John Ronald Reuel Tolkien",
            "John Ronald  Reuel Tolkien"
         };

        TestUtils.trySetName(names);
    }
}
