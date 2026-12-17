package Workshop;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		
		// **** QN - 1: ****
		
		// Creating Name object
        Name n = new Name("Raja", "Yadav");

        // Creating RajaCompetitor object
        RajaCompetitor r = new RajaCompetitor(11, n, "Beginner", "Nepal");

        // Displaying original details
        System.out.println("----- Original Details -----");
        System.out.println("Competitor ID: " + r.getcompetitorID());
        System.out.println("Name: " + r.getName());
        System.out.println("Level: " + r.getLevel());
        System.out.println("Country: " + r.getCountry());

        // Updating details using setters
        // r.setcompetitorID(20);
        r.setName(new Name("Ram", "Sharma"));
        r.setLevel("Advanced");
        r.setCountry("India");

        // Displaying updated details
        System.out.println("\n----- Updated Details -----");
        System.out.println("Competitor ID: " + r.getcompetitorID());
        System.out.println("Name: " + r.getName());
        System.out.println("Level: " + r.getLevel());
        System.out.println("Country: " + r.getCountry());

        // Testing validation
        System.out.println("\n----- Testing Validation -----");

        //r.setcompetitorID(-5);
        r.setLevel("Expert");

        // Checking that invalid values were not accepted
        System.out.println("");
        System.out.println("Competitor ID: " + r.getcompetitorID());
        System.out.println("Level: " + r.getLevel());


        // **** QN - 2: ****
        System.out.println("");
        System.out.println(n.getFirstName());
        System.out.println(n.getLastName());
        System.out.println(n.toString());
        
        
        //  **** QN - 3: ****
        
        // Beginner competitor
        BeginnerCompetitor b = new BeginnerCompetitor(11, n, "Beginner", "Nepal");

        System.out.println("");
        System.out.println("Beginner Score:");
        System.out.println(b.getOverallScore(12, 13, 14));

        // Intermediate competitor
        IntermediateCompetitor i = new IntermediateCompetitor(12, n, "Intermediate", "India");

        System.out.println("\nIntermediate Score:");
        System.out.println(i.getOverallScore(15, 16, 17));

        // Advanced competitor
        AdvancedCompetitor a = new AdvancedCompetitor(13, n, "Advanced", "Pakistan");

        System.out.println("\nAdvanced Score:");
        System.out.println(a.getOverallScore(22, 23, 24));
		
        
        // **** QN - 4 & 8: ****
        
        // Parent reference storing AdvancedCompetitor object
        System.out.println("\n----- Upcasting -----");
        RajaCompetitor c = new AdvancedCompetitor(15, n, "Advanced", "Nepal");

        /*
        c is a parent class reference holding an AdvancedCompetitor object.
        This is called upcasting. It allows us to access overridden child
        class methods using the parent class reference.
        */
        
        // Calling overridden method
        System.out.println("");
        System.out.println(c.getOverallScore(22, 23, 24));

        
        
        // **** QN - 5: ****
        
        // Calling average method
        System.out.println("");
        System.out.println("Average Score: " + r.getOverallScore(20, 30, 40));

        // Calling weighted average method
        System.out.println("Weighted Average: " + r.getOverallScore(20, 30, 40, true));
        
		
        // **** QN - 6 & 7: ****
        
        System.out.println("\nCompetitor ID: " + r.getcompetitorID());

        // Trying to change competitor ID
        // r.competitorID = 20;
        
        System.out.println("\n----- Competition Rules -----");

        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();

        AdvancedRules advanced = new AdvancedRules();
        advanced.displayRules();
        
        
        // **** QN - 9: ****
        
        Competitor co = new ArcheryCompetitor();

        System.out.println("");
        System.out.println(co.getOverallScore(80, 90));
        System.out.println("");

        // co.archeryDetails(); // This gives an error because
        // the method belongs only to ArcheryCompetitor.

        
        // **** QN - 10: ****

        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(new ArcheryCompetitor());
        competitors.add(new EsportsCompetitor());
        competitors.add(new ShootingCompetitor());

        for (Competitor competitor : competitors) {
            System.out.println(competitor.getFullDetails());
        }
        
        
        // **** QN - 11: ****

        // Downcasting
        AdvancedCompetitor ac = (AdvancedCompetitor) c;
        ac.extraTraining();
        

        // **** QN - 12: ****

        for (Competitor competitor : competitors) {

            if (competitor instanceof ArcheryCompetitor) {
                ArcheryCompetitor ar = (ArcheryCompetitor) competitor;
                System.out.println("\nArchery competitor found.");
                ar.archeryDetails();
            }

            else if (competitor instanceof EsportsCompetitor) {
                EsportsCompetitor es = (EsportsCompetitor) competitor;
                System.out.println("\nEsports competitor found.");
                es.esportsDetails();
            }

            else if (competitor instanceof ShootingCompetitor) {
                ShootingCompetitor sh = (ShootingCompetitor) competitor;
                System.out.println("\nShooting competitor found.");
                sh.shootingDetails();
            }
        }
        
        
        // **** QN - 13: ****
        
        EsportsCompetitor esports = new EsportsCompetitor();

        // Upcasting: child object assigned to parent reference
        Competitor comp = esports;

        // Safely downcasting using instanceof
        if (comp instanceof EsportsCompetitor) {
            EsportsCompetitor es = (EsportsCompetitor) comp;
            System.out.println("\nGame played: " + es.getGamePlayed());
        }
        
        
        // **** QN - 14: ****
        
        System.out.println("");
        Competitor archery = new ArcheryCompetitor();

        try {
            EsportsCompetitor wrongCast = (EsportsCompetitor) archery;
            System.out.println(wrongCast.getGamePlayed());
        }
        catch (ClassCastException e) {
            System.out.println("Cannot cast ArcheryCompetitor to EsportsCompetitor.");
        }
	}

}
