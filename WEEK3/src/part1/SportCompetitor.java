package part1;

/** Q1, Q2, Q5, Q6: Encapsulation, validation, overloading, final competitorID (the "XXXCompetitor"). */
public class SportCompetitor {
    private final int competitorID;   // Q6: final -> cannot change after construction
    private Name name;
    private String level;
    private String country;
    private int[] scores;

    public SportCompetitor(int competitorID, Name name, String level, String country, int... scores) {
        if (competitorID < 0) throw new IllegalArgumentException("competitorID cannot be negative");
        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
        this.scores = scores;
    }

    public int getCompetitorID() { return competitorID; }
    // No setCompetitorID: the field is final.

    public Name getName() { return name; }
    public void setName(Name name) { this.name = name; }

    public String getLevel() { return level; }
    public void setLevel(String level) {   // Q2 validation
        if ("Beginner".equals(level) || "Intermediate".equals(level) || "Advanced".equals(level)) {
            this.level = level;
        } else {
            throw new IllegalArgumentException("level must be Beginner, Intermediate or Advanced");
        }
    }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public int[] getScores() { return scores.clone(); }

    /** Overload 1: simple average of scores. */
    public double getOverallScore() {
        if (scores.length == 0) return 0;
        double sum = 0;
        for (int s : scores) sum += s;
        return sum / scores.length;
    }

    /** Overload 2: weighted average, weight depends on level. */
    public double getOverallScore(boolean weighted) {
        double avg = getOverallScore();
        if (!weighted) return avg;
        switch (level) {
            case "Beginner":     return avg * 1.0;
            case "Intermediate": return avg * 1.2;
            default:             return avg * 1.5;
        }
    }

    @Override
    public String toString() {
        return competitorID + " " + name + " (" + level + ", " + country + ")";
    }
}
