
package workshop3;

public class AdvancedCompetitor extends XXXCompetitor {

    private double score1;
    private double score2;
    private double score3;

    public AdvancedCompetitor(int id, Name name, String country,
            double score1, double score2, double score3) {

        super(id, name, "Advanced", country);

        this.score1 = score1;
        this.score2 = score2;
        this.score3 = score3;
    }

    @Override
    public double getOverallScore() {
        return (score1 * 0.6 + score2 * 0.3 + score3 * 0.1);
    }

    public void extraTraining() {
        System.out.println("Advanced competitor is doing extra training.");
        
    }
}
