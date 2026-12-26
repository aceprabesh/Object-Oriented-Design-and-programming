package part1;

public class Main {
    public static void main(String[] args) {
        // Q1 / Q2: encapsulation + validation
        SportCompetitor s = new SportCompetitor(1, new Name("Ram", "Thapa"), "Beginner", "Nepal", 70, 80, 90);
        s.setCountry("India");
        s.setLevel("Intermediate");
        System.out.println(s + " score=" + s.getOverallScore());
        try { s.setLevel("Expert"); } catch (IllegalArgumentException e) { System.out.println("Rejected level: " + e.getMessage()); }
        try { new SportCompetitor(-5, new Name("A", "B"), "Beginner", "X"); }
        catch (IllegalArgumentException e) { System.out.println("Rejected ID: " + e.getMessage()); }

        // Q3: immutable Name
        Name n = new Name("Sita", "Rai");
        // n.firstName = "Gita";      // ERROR: field is private final
        // n.setFirstName("Gita");    // ERROR: no such method
        System.out.println("Name stays: " + n);

        // Q4 / Q5: runtime polymorphism
        SportCompetitor c = new AdvancedCompetitor(2, n, "Nepal", 80, 90, 100);
        System.out.println("Advanced (subclass version): " + c.getOverallScore());
        SportCompetitor[] all = {
            new BeginnerCompetitor(3, new Name("A", "One"), "Nepal", 60, 70),
            new IntermediateCompetitor(4, new Name("B", "Two"), "Nepal", 60, 70),
            c };
        for (SportCompetitor x : all) System.out.println(x.getLevel() + " -> " + x.getOverallScore());

        // Overloaded methods
        System.out.println("Average:  " + s.getOverallScore());
        System.out.println("Weighted: " + s.getOverallScore(true));

        // Q6: final competitorID
        // s.competitorID = 99;   // ERROR: private + final field cannot be assigned
        // Cannot assign a final field; only the constructor sets it once.

        // Q7: final method
        new FinalRulesDemo().displayRules();

        // Q8: upcasting - c is of type SportCompetitor, so the compiler only lets you call
        // methods declared in SportCompetitor. The overridden version still runs at runtime.
        // c.extraTraining();   // ERROR: method undefined for type SportCompetitor

        // Q11: downcasting
        ((AdvancedCompetitor) c).extraTraining();
    }
}
