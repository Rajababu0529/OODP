package Tutorial;

class AreaCalculator{
	public void calculateArea() {
		System.out.println("This methods calculates area.");
	}
}

class Rectangle extends AreaCalculator{
	int length;
	int width;
	
	public Rectangle(int l, int w) {
		this.length = l;
		this.width = w;
	}
	
	@Override
	public void calculateArea() {
		System.out.println("Area of the rectangle is: " + (length*width) + " square unit.");
	}
}

class Square extends AreaCalculator{
	int length;
	
	public Square(int length) {
		this.length = length;
	}
	
	@Override
	public void calculateArea() {
		System.out.println("Area of the square is: " + (length * length) + " sqaure unit.");
	}
}

class Triangle extends AreaCalculator{
	int base;
	int height;
	
	public Triangle(int b, int h) {
		this.base = b;
		this.height = h;
	}
	
	@Override
	public void calculateArea() {
		System.out.println("Area of the triangle is: " + (base * height)/2 + " square unit.");
	}
}

public class Task2 {

	
	
	public static void main(String[] args) {
		

		Rectangle r = new Rectangle(12,13);
		r.calculateArea();
		
		Square s = new Square(12);
		s.calculateArea();
		
		Triangle t = new Triangle(12,8);
		t.calculateArea();

	}

}
