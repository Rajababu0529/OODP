package Tutorial;

class Animals {
	String name;
	int weight;
	
	public void makeSound() {
		System.out.println("Animal make sound.");
	}
}

class Cats extends Animals{
	String breed;
	
	public Cats(String name , int weight , String breed) {
		super.name = name;
		super.weight = weight;
		this.breed = breed;
	}
	
	@Override
	public void makeSound() {
		System.out.println("Cats do meow meow.");
		System.out.println("Its name is " + name + " and weight is " + weight + "kg whereas breed is " + breed + ".");
	}
	
}

public class Task7 {

	public static void main(String[] args) {
		
		Cats c = new Cats("Biralo" , 12 , "bengolibreed");
		c.makeSound();

	}

}
