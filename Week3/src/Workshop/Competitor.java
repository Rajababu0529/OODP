package Workshop;

public class Competitor {

	public double getOverallScore(double a , double b) {
		System.out.println("Score of competitor: ");
		return (a+b);
	}
	
	public String getFullDetails() {
	    return "Overall Score: " + getOverallScore(80, 90);
	}
}
