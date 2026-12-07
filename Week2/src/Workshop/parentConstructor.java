package Workshop;

class Animall{
	
	public Animall() {
		System.out.println("Animal created.");
	}
}

class Dogg extends Animall{
	
	public Dogg() {
		super();
		System.out.println("Dog created.");
	}
	void display() {
		System.out.println("For no bug.");
	}
}

public class parentConstructor {

	public static void main(String[] args) {
		
		Dogg d = new Dogg();
		d.display();
	}

}
