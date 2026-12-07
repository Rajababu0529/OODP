package Workshop;

interface Runnable{
	public void run();
}

class Carr implements Runnable{
	
	@Override
	public void run() {
		System.out.println("Car is running.");
	}
}

public class basicInterfaceImplementation {

	public static void main(String[] args) {
		
		Carr c = new Carr();
		c.run();

	}

}
