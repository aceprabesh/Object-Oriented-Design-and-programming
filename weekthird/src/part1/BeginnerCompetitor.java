package part1;

public class BeginnerCompetitor extends SportCompetitor {
    public BeginnerCompetitor(int id, Name n, String country, int... scores) {
        super(id, n, "Beginner", country, scores);
    }
    @Override
    public double getOverallScore() { return super.getOverallScore() * 0.9; }   // 10% beginner penalty
}
