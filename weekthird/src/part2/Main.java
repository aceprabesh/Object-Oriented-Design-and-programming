package part2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Q9: upcast + overridden method
        Competitor c = new ArcheryCompetitor("Arjun", 80, "Recurve");
        System.out.println("Q9 score: " + c.getOverallScore());
        // c.getBowType();   // ERROR: undefined for type Competitor (reference type decides what you can call)

        // Q10: ArrayList<Competitor>
        ArrayList<Competitor> list = new ArrayList<>();
        list.add(new ArcheryCompetitor("Arjun", 80, "Recurve"));
        list.add(new EsportsCompetitor("Nova", 70, "Valorant"));
        list.add(new ShootingCompetitor("Sam", 60, 9));
        System.out.println("\nQ10:");
        for (Competitor x : list) System.out.println(x.getFullDetails());

        // Q12: instanceof + safe downcast for each type
        System.out.println("\nQ12:");
        for (Competitor x : list) {
            if (x instanceof ArcheryCompetitor a) System.out.println("Bow: " + a.getBowType());
            else if (x instanceof EsportsCompetitor e) System.out.println("Game: " + e.getGamePlayed());
            else if (x instanceof ShootingCompetitor s) System.out.println("Targets hit: " + s.getTargetsHit());
        }

        // Q13: upcast then safely downcast
        Competitor ec = new EsportsCompetitor("Pro", 90, "Dota 2");
        if (ec instanceof EsportsCompetitor) {
            System.out.println("\nQ13 game played: " + ((EsportsCompetitor) ec).getGamePlayed());
        }

        // Q14: wrong downcast -> ClassCastException
        Competitor archer = new ArcheryCompetitor("Arjun", 80, "Recurve");
        try {
            EsportsCompetitor bad = (EsportsCompetitor) archer;
            System.out.println(bad.getGamePlayed());
        } catch (ClassCastException ex) {
            System.out.println("\nQ14 caught ClassCastException: " + ex.getMessage());
        }
    }
}
