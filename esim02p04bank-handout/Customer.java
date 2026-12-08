class Customer {
    private String name;
    private String debitCard;
    private String iban;

    public Customer(String name, String debitCard, String iban) {
        this.setName(name);
        this.setDebitCard(debitCard);
        this.setIBAN(iban);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (isValidName(name)) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Invalid customer name: '" + name + "'");
        }

    }

    public String getDebitCard() {
        return this.debitCard;
    }

    public void setDebitCard(String debitCard) {
        this.debitCard = debitCard;
    }

    public String getIBAN() {
        return this.iban;
    }

    public void setIBAN(String iban) {
        this.iban = iban;
    }

    private static boolean isValidName(String name) {
        if (name == null) {
            return false;
        }

        var parts = name.split(" ");
        if (parts.length < 2) {
            return false;
        }

        for (var i = 0; i < parts.length; i++) {
            if (parts[i].length() < 2) {
                return false;
            }
        }
        return true;
    }

    // Is the given character a digit?
    private static boolean isDigit(char c) {
        if ((c >= '0') && (c <= '9')) {
            return true;
        } else {
            return false;
        }
    }
}
