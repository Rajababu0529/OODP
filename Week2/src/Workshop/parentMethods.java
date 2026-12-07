package Workshop;

class Vehicles{
	public void start() {
		System.out.println("Vehicle started.");
	}
}

class Cars extends Vehicles{
	
	@Override
	public void start() {
		super.start();
		System.out.println("Car started.");
	}
}



public class parentMethods {

	public static void main(String[] args) {
		
		Cars c = new Cars();
		c.start();
		

	}

}
