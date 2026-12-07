package Week1Workshop;

public class Book {

	String title = "Java";
	String author = "Rajababu Yadav";
	int year = 2026;
	
	@Override
	public String toString() {
		return "The title of book is " + title + " whose author is " + author + " which was public in year " + year;
	}
	
}
