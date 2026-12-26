package part2;

public class Competitor {
    protected String name;
    protected int score;
    public Competitor(String name, int score) { this.name = name; this.score = score; }
    public double getOverallScore() { return score; }
    public String getFullDetails() { return name + " | score " + getOverallScore(); }
}
