package Tutorial;

class Animal{
	String name;
	int weight;
	String color;
	int age;
}

class Dog extends Animal{
	String breed;
	boolean isIndoor;
	
	public Dog (String n , int w , String c , int a , String b , boolean isInd) {
		name = n;
		weight = w;
		color = c;
		age = a;
		breed = b;
		isIndoor = isInd;
	}
	public void display() {
		System.out.println("The name of the dog is " + name + "."
				+ " Its weight is " + weight + " kg and it is of " + color + " color. It is " + age +
				" years old. It is of " + breed + " breed. Is it indoor: " + isIndoor);
	}
}

class Cat extends Animal{
	int height;
	
	public Cat (String n, int w , String c , int a , int h) {
		name = n;
		weight = w;
		color = c;
		age = a;
		height = h;
	}
	
	public void display () {
		System.out.println("The name of the dog is " + name +
				". Its weight is " + weight + " kg and it is of " + color + " color. It is "
				+ age + " years old and its height is " + height + " cm.");
	}
}

public class Task5 {

	public static void main(String[] args) {

		Dog d = new Dog("Tommy" , 12 , "Black" , 8 , "Bulldozer" , false);
		d.display();
		
		Cat c = new Cat("Meaw" , 6 , "White" , 4 , 42);
		c.display();

	}

}
