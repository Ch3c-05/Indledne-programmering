// Do not modify this file!

class TestUtils {
    public static void tryCreateCustomer(String[][] customerData) {
        for (var cust: customerData) {
            var name = cust[0];
            var debitCard = cust[1];
            var iban = cust[2];

            System.out.println("Creating new Customer with:");
            System.out.println("         name '" + name + "'");
            System.out.println("         debit card '" + debitCard + "'");
            System.out.println("         IBAN '" + iban + "'...");
            try {
                var c = new Customer(name, debitCard, iban);
                System.out.println("    - OK: name = '" + c.getName() + "'");
                System.out.println("          debit card '" + c.getDebitCard() + "'");
                System.out.println("          IBAN '" + c.getIBAN() + "'");
            } catch (IllegalArgumentException e) {
                System.out.println("    - Failed! " + e.getMessage());
            }
            System.out.println("");
        }
    }

    public static void trySetName(String[] names) {
        var name = "Bo Boesen Borup";
        var iban = "DK46ABCD12345612345678";
        var debitCard = "1234561234567846";
        System.out.println("Creating new Customer with:");
        System.out.println("         name '" + name + "'");
        System.out.println("         debit card '" + debitCard + "'");
        System.out.println("         IBAN '" + iban + "'...");
        var c = new Customer(name, debitCard, iban);
        for (var n: names) {
            System.out.println("");
            System.out.println("Setting the customer name to '" + n + "'...");
            try {
                c.setName(n);
                System.out.println("    - OK");
            } catch (IllegalArgumentException e) {
                System.out.println("    - Failed! " + e.getMessage());
            }
            System.out.println("    - The Customer object now has: ");
            System.out.println("          name '" + c.getName() + "'");
            System.out.println("          debit card '" + c.getDebitCard() + "'");
            System.out.println("          IBAN '" + c.getIBAN() + "'");
        }
    }

    public static void trySetDebitCard(String[] dcards) {
        var name = "Johanna Josefine Jytte Johannesen";
        var iban = "DK54ABCD12345667892345";
        var debitCard = "1234565678923454";
        System.out.println("Creating new Customer with:");
        System.out.println("         name '" + name + "'");
        System.out.println("         debit card '" + debitCard + "'");
        System.out.println("         IBAN '" + iban + "'...");
        var c = new Customer(name, debitCard, iban);
        for (var card: dcards) {
            System.out.println("");
            System.out.println("Setting the customer debit card to '" + card + "'...");
            try {
                c.setDebitCard(card);
                System.out.println("    - OK");
            } catch (IllegalArgumentException e) {
                System.out.println("    - Failed! " + e.getMessage());
            }
            System.out.println("    - The Customer object now has: ");
            System.out.println("          name '" + c.getName() + "'");
            System.out.println("          debit card '" + c.getDebitCard() + "'");
            System.out.println("          IBAN '" + c.getIBAN() + "'");
        }
    }

    public static void trySetIBAN(String[] ibans) {
        var name = "Astrid Astrup";
        var iban = "DK54ABCD12345623456789";
        var debitCard = "1234565678123446";
        System.out.println("Creating new Customer with:");
        System.out.println("         name '" + name + "'");
        System.out.println("         debit card '" + debitCard + "'");
        System.out.println("         IBAN '" + iban + "'...");
        var c = new Customer(name, debitCard, iban);
        for (var i: ibans) {
            System.out.println("");
            System.out.println("Setting the customer IBAN to '" + i + "'...");
            try {
                c.setIBAN(i);
                System.out.println("    - OK");
            } catch (IllegalArgumentException e) {
                System.out.println("    - Failed! " + e.getMessage());
            }
            System.out.println("    - The Customer object now has: ");
            System.out.println("          name '" + c.getName() + "'");
            System.out.println("          debit card '" + c.getDebitCard() + "'");
            System.out.println("          IBAN '" + c.getIBAN() + "'");
        }
    }
}
