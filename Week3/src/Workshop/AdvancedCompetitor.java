package Workshop;

public class AdvancedCompetitor extends RajaCompetitor{
	public AdvancedCompetitor(int competitorID, Name name, String level, String country) {
		super(competitorID, name, "Advanced", country);

	}
	
	@Override
	public double getOverallScore(double p, double c , double b) {
		System.out.println("Overall score for the advanced level of this competitor based on the marks on all three subjects is: ");
		return ((p*0.7) + (c*0.2) + (b*0.1));
	}
	
	public void extraTraining() {
	    System.out.println("\nAdvanced competitor is receiving extra training.");
	}

}
