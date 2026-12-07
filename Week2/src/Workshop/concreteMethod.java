package Workshop;

abstract class Appliance{
	
	public void turnOn() {
		System.out.println("Appliance are turned on.");
	}
	
	public abstract void operate();
}

class WashingMachine extends Appliance{
	
	@Override
	public void operate() {
		System.out.println("Washing Machine is operating nicely.");
	}
}

public class concreteMethod {

	public static void main(String[] args) {

		WashingMachine w = new WashingMachine();
		w.turnOn();
		w.operate();


	}

}
