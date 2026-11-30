class Movie {
    private String title;
    private String opinion;
    // More private fields can be added here if you like
    private static final String[] OPINIONS = {"rotten", "meh", "legit", "rad", "wicked"};

    public Movie(String title, String opinion) {
        setTitle(title);
        setOpinion(opinion);
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        if (title == null || title.isEmpty()
                || title.startsWith(" ") || title.endsWith(" ")
                || title.contains("  ")) {
            throw new IllegalArgumentException("Invalid title: '" + title + "'");
        }
        this.title = title;
    }

    public String getOpinion() {
        return this.opinion;
    }

    public void setOpinion(String opinion) {
        if (rank(opinion) == -1) {
            throw new IllegalArgumentException("Invalid opinion: '" + opinion + "'");
        }
        this.opinion = opinion;
    }

    public boolean isBetterThan(Movie other) {
        return rank(this.opinion) > rank(other.opinion);
    }

    // Position of the opinion in the worst-to-best order, or -1 if invalid
    private static int rank(String opinion) {
        for (var i = 0; i < OPINIONS.length; i++) {
            if (OPINIONS[i].equals(opinion)) {
                return i;
            }
        }
        return -1;
    }
}