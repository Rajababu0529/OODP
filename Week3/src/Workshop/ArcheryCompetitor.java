package Workshop;

public class ArcheryCompetitor extends Competitor{

	@Override
	public double getOverallScore(double a , double b) {
		System.out.println("Overall score in archery competitor: ");
		return((a*0.6)+(b*0.4));
	}
	
	public void archeryDetails() {
	    System.out.println("This is an Archery competitor.");
	}
}
