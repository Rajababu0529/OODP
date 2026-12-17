package Workshop;

public class ShootingCompetitor extends Competitor{

	@Override
    public double getOverallScore(double a, double b) {
        return (a * 0.5) + (b * 0.5);
    }
	
	public void shootingDetails() {
	    System.out.println("This is a Shooting competitor.");
	}
}
