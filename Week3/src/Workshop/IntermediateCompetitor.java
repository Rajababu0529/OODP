package Workshop;

public class IntermediateCompetitor extends RajaCompetitor{

	public IntermediateCompetitor(int competitorID, Name name, String level, String country) {
		super(competitorID, name, "Intermediate", country);
	}
	
	@Override
	public double getOverallScore(double p, double c, double b) {
		System.out.println("Overall score for this candidate as intermediate level competitor based on the score on the three subjects is: ");
		return ((p*0.5)+(c*0.3)+(b*0.2));
	}

}
