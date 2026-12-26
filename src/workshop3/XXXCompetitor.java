
package workshop3;

public class XXXCompetitor {

    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    // Constructor
    public XXXCompetitor(int competitorID, Name name, String level, String country) {

        if (competitorID >= 0) {
            this.competitorID = competitorID;
        } else {
            throw new IllegalArgumentException("Competitor ID cannot be negative.");
        }

        this.name = name;
        setLevel(level);
        this.country = country;
    }

    // Getter for competitorID
    public int getCompetitorID() {
        return competitorID;
    }

    // Getter and setter for name
    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    // Getter and setter for level
    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {

        if (level != null &&
            (level.equals("Beginner") ||
             level.equals("Intermediate") ||
             level.equals("Advanced"))) {

            this.level = level;

        } else {
            System.out.println("Invalid competitor level.");
        }
    }

    // Getter and setter for country
    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Overall score method
    public double getOverallScore() {
        return 0;
    }

    // Method overloading: Normal average
    public double getOverallScore(double s1, double s2, double s3) {
        return (s1 + s2 + s3) / 3;
    }

    // Method overloading: Weighted average
    public double getOverallScore(double s1, double s2, double s3, String level) {

        if (level.equals("Beginner")) {
            return (s1 + s2 + s3) / 3;
        }
        else if (level.equals("Intermediate")) {
            return (s1 * 0.5) + (s2 * 0.3) + (s3 * 0.2);
        }
        else if (level.equals("Advanced")) {
            return (s1 * 0.6) + (s2 * 0.3) + (s3 * 0.1);
        }

        return 0;
    }

}
