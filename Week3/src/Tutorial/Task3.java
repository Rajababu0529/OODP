package Tutorial;

class Competitor{
	public double getOverallScore() {
		System.out.println("I m competitor.");
		return 1.1;
	}
}
class Shooter extends Competitor{
	double score;
	
	public Shooter(double score) {
		this.score = score;
	}
	
	@Override
	public double getOverallScore() {
		System.out.println("I m shooter.");
		return score;
	}
}


public class Task3 {

	public static void main(String[] args) {
		

		Competitor c = new Shooter(12);
		System.out.println(c.getOverallScore());

	}

}
