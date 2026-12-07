package Workshop;

class Vehicle{
	public void start() {
		System.out.println("Vehicle started.");
	}
}

class Car extends Vehicle{
	@Override
	public void start() {
		System.out.println("Car started.");
	}
}

public class singleInheritence {

	public static void main(String[] args) {
		
		Car c = new Car();
		c.start();

	}

}
