package part2;

public class EsportsCompetitor extends Competitor {
    private String gamePlayed;
    public EsportsCompetitor(String name, int score, String gamePlayed) { super(name, score); this.gamePlayed = gamePlayed; }
    @Override public double getOverallScore() { return score * 1.2; }
    @Override public String getFullDetails() { return "Esports: " + super.getFullDetails() + " | game " + gamePlayed; }
    public String getGamePlayed() { return gamePlayed; }
}
