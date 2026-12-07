package Week1Workshop;

public class rectangle {

	int width ;
	int height;
	
	public rectangle(int width , int height) {
		this.width = width;
		this.height = height;
	}
	
	@Override
	public String toString() {
		return "The width of rectangle is " + width +" and its height is " + height;
	}
}
