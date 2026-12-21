
package workshop3;

public class Competitor {

    protected int competitorID;
    protected String name;
    protected String country;

    public Competitor(int competitorID, String name, String country) {
        this.competitorID = competitorID;
        this.name = name;
        this.country = country;
    }

    public double getOverallScore() {
        return 0;
    }

    public void getFullDetails() {
        System.out.println("ID: " + competitorID);
        System.out.println("Name: " + name);
        System.out.println("Country: " + country);
        System.out.println("Overall Score: " + getOverallScore());
    }
}
