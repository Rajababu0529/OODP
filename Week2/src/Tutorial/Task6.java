package Tutorial;

class Shape {
	String color;
	
	void printArea() {
		System.out.println("The is area of Shape is not available.");
	};
}

class Rectangle extends Shape{
	int length;
	int width;
	
	public Rectangle (String color , int length , int width) {
		super.color = color;
		this.length = length;
		this.width = width;
	}
	 @Override
	 void printArea() {
		 System.out.println("The area of the rectangle is: " + (length * width) + " cm square.");
	 }
}

public class Task6 {

	public static void main(String[] args) {

		Rectangle a = new Rectangle("Blue" , 12 ,14);
		a.printArea();

	}

}
