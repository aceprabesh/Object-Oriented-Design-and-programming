package part1;

public class IntermediateCompetitor extends SportCompetitor {
    public IntermediateCompetitor(int id, Name n, String country, int... scores) {
        super(id, n, "Intermediate", country, scores);
    }
    @Override
    public double getOverallScore() { return super.getOverallScore() + 5; }   // +5 bonus
}
