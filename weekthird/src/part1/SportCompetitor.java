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

    /** Overload 2: weighted average. Later scores weigh more; the extra weight grows with level. */
    public double getOverallScore(boolean weighted) {
        if (!weighted) return getOverallScore();
        if (scores.length == 0) return 0;
        double factor = level.equals("Beginner") ? 0.0 : level.equals("Intermediate") ? 0.5 : 1.0;
        double sum = 0, weightSum = 0;
        for (int i = 0; i < scores.length; i++) {
            double w = 1 + i * factor;   // Beginner: equal weights, Advanced: later scores count most
            sum += scores[i] * w;
            weightSum += w;
        }
        return sum / weightSum;
    }

    @Override
    public String toString() {
        return competitorID + " " + name + " (" + level + ", " + country + ")";
    }
}
