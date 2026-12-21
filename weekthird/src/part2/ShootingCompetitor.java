package part2;

public class ShootingCompetitor extends Competitor {
    private int targetsHit;
    public ShootingCompetitor(String name, int score, int targetsHit) { super(name, score); this.targetsHit = targetsHit; }
    @Override public double getOverallScore() { return score + targetsHit; }
    @Override public String getFullDetails() { return "Shooting: " + super.getFullDetails() + " | hits " + targetsHit; }
    public int getTargetsHit() { return targetsHit; }
}
