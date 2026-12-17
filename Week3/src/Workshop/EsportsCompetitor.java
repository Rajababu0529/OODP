package Workshop;

public class EsportsCompetitor extends Competitor{

	@Override
    public double getOverallScore(double a, double b) {
        return (a * 0.7) + (b * 0.3);
    }
	
	public void esportsDetails() {
	    System.out.println("This is an Esports competitor.");
	}
	
	public String getGamePlayed() {
	    return "Valorant";
	}
}
