package Workshop;

abstract class Shape{
	
	public abstract void area();
}

class Circle extends Shape{
	int radius;
	
	public Circle(int r) {
		radius = r;
	}
	
	@Override
	public void area() {
		System.out.println("The area of the circle is " + (Math.PI * radius * radius) + " square unit.");
	}
}

class Rectangle extends Shape{
	int length;
	int width;
	
	public Rectangle(int l , int w) {
		length = l;
		width= w;		
	}
	
	
	@Override
	public void area() {
		System.out.println("The area of the rectangle is " + (length * width) + " square unit.");
	}
}

public class abstractMethod {

	public static void main(String[] args) {
		
		Circle c = new Circle(8);
		c.area();
		
		Rectangle r = new Rectangle(4,5);
		r.area();

	}

}
