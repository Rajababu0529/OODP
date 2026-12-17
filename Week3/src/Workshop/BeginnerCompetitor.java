package Workshop;

public class BeginnerCompetitor extends RajaCompetitor{

	public BeginnerCompetitor(int competitorID, Name name, String level, String country){
		super(competitorID, name, "Beginner", country);
	}
	
	@Override
	public double getOverallScore(double p, double c, double b) {
		System.out.println("Overall score of the competitor in science competition based on the marks on three subjects is: ");
		return (p + c + b)/3;
	}
}
