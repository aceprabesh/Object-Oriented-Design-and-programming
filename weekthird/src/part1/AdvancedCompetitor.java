package part1;

public class AdvancedCompetitor extends SportCompetitor {
    public AdvancedCompetitor(int id, Name n, String country, int... scores) {
        super(id, n, "Advanced", country, scores);
    }
    @Override
    public double getOverallScore() { return super.getOverallScore() * 1.1 + 10; }   // 10% + 10 bonus

    // Child-specific method (Q8, Q11)
    public void extraTraining() { System.out.println(getName() + " is doing extra training!"); }
}
