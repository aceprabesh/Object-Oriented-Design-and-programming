
package workshop3;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Name n1 = new Name("Anushka", "Bhandari");

        // Runtime polymorphism
        XXXCompetitor c = new AdvancedCompetitor(
                101, n1, "Nepal", 90, 80, 70);

        // Testing upcasting
        System.out.println("\nUpcasting Example:");
        System.out.println("Competitor Name: " + c.getName().getFullName());
        System.out.println("Competitor Level: " + c.getLevel());
        System.out.println("Overall Score: " + c.getOverallScore());

        // Testing downcasting
        AdvancedCompetitor advanced = (AdvancedCompetitor) c;
        advanced.extraTraining();

        // Creating other competitor objects
        BeginnerCompetitor b = new BeginnerCompetitor(
                102, new Name("Ram", "Sharma"),
                "Nepal", 60, 70, 80);

        IntermediateCompetitor i = new IntermediateCompetitor(
                103, new Name("Sita", "Rai"),
                "Nepal", 80, 90, 70);

        System.out.println("Beginner Score: " + b.getOverallScore());
        System.out.println("Intermediate Score: " + i.getOverallScore());

        // Testing method overloading
        System.out.println("\nAverage Score: "
                + c.getOverallScore(90, 80, 70));

        System.out.println("Weighted Score: "
                + c.getOverallScore(90, 80, 70, "Advanced"));

        // Testing Competition Rules
        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();

        // Archery upcasting
        ArcheryCompetitor archer = new ArcheryCompetitor(
                201, "Ram", "Nepal", 88);

        Competitor competitor = archer;

        System.out.println("\nArchery Upcasting:");
        System.out.println("Score: " + competitor.getOverallScore());

        // Creating competitor objects
        ArcheryCompetitor a1 = new ArcheryCompetitor(
                301, "Ram", "Nepal", 88);

        EsportsCompetitor e1 = new EsportsCompetitor(
                302, "Sita", "Nepal", "Valorant", 95);

        ShootingCompetitor s1 = new ShootingCompetitor(
                303, "Hari", "Nepal", 90);

        // Upcasting into Competitor references
        Competitor c1 = a1;
        Competitor c2 = e1;
        Competitor c3 = s1;

        // Storing in ArrayList
        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(c1);
        competitors.add(c2);
        competitors.add(c3);

        // Displaying all competitor details
        System.out.println("\nAll Competitor Details:");

        for (Competitor comp : competitors) {
            comp.getFullDetails();
            System.out.println("----------------");
        }

        // Safe downcasting using instanceof
        System.out.println("\nChild-specific Methods:");

        for (Competitor comp : competitors) {

            if (comp instanceof ArcheryCompetitor) {

                ArcheryCompetitor archeryDown =
                        (ArcheryCompetitor) comp;

                archeryDown.showArcheryDetails();

            } else if (comp instanceof EsportsCompetitor) {

                EsportsCompetitor esports = (EsportsCompetitor) comp;
                esports.showEsportsDetails();

            } else if (comp instanceof ShootingCompetitor) {

                ShootingCompetitor shooter = (ShootingCompetitor) comp;
                shooter.showShootingDetails();
            }
        }

        // Esports upcasting and downcasting
        EsportsCompetitor esports1 = new EsportsCompetitor(
                401, "Anushka", "Nepal", "Minecraft", 92);

        Competitor esportsReference = esports1;

        if (esportsReference instanceof EsportsCompetitor) {

            EsportsCompetitor esportsDown =
                    (EsportsCompetitor) esportsReference;

            System.out.println("\nGame Played: "
                    + esportsDown.getGamePlayed());
        }

        // Testing incorrect downcasting
        Competitor archeryReference = new ArcheryCompetitor(
                501, "Ram", "Nepal", 88);

        try {

            EsportsCompetitor wrongCast =
                    (EsportsCompetitor) archeryReference;

            wrongCast.showEsportsDetails();

        } catch (ClassCastException e) {

            System.out.println("\nClassCastException handled!");
            System.out.println(
                    "ArcheryCompetitor cannot be cast to EsportsCompetitor.");
        }
    }
}
