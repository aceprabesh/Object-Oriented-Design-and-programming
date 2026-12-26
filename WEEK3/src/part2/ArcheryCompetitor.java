package part2;

public class ArcheryCompetitor extends Competitor {
    private String bowType;
    public ArcheryCompetitor(String name, int score, String bowType) { super(name, score); this.bowType = bowType; }
    @Override public double getOverallScore() { return score * 1.1; }
    @Override public String getFullDetails() { return "Archery: " + super.getFullDetails() + " | bow " + bowType; }
    public String getBowType() { return bowType; }
}
