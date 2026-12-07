package Workshop;

interface Flyable{
	public void fly();
}

class Bird implements Flyable{
	
	@Override 
	public void fly() {
		System.out.println("Bird can fly.");
	}
}

class Animals {
	
	public void eat() {
		System.out.println("Animal can eat.");
	}
}

class Eagle extends Animals implements Flyable{
	
	@Override
	public void fly() {
		System.out.println("Eagle can fly higher.");
	}
}

public class hybridInheritance {

	public static void main(String[] args) {
		
		Eagle e = new Eagle();
		e.eat();
		e.fly();
		
	}

}
