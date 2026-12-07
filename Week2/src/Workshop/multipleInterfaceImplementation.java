package Workshop;

interface Swimable{
	public void swim();
}

interface Flyables{
	public void fly();
}

class Duck implements Swimable,Flyables{
	
	@Override
	public void swim() {
		System.out.println("Can swim.");
	}
	
	@Override
	public void fly() {
		System.out.println("Can fly.");
	}
}

public class multipleInterfaceImplementation {

	public static void main(String[] args) {
		
		Duck d = new Duck();
		d.swim();
		d.fly();

	}

}
