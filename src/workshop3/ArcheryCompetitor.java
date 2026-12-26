
package workshop3;

public class ArcheryCompetitor extends Competitor {

    private double score;

    public ArcheryCompetitor(int id, String name, String country, double score) {
        super(id, name, country);
        this.score = score;
    }

    @Override
    public double getOverallScore() {
        return score;
    }

    public void showArcheryDetails() {
        System.out.println(name + " participates in Archery.");
    }
}
