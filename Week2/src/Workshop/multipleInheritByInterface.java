package Workshop;

interface Readable {
	
	public void read();
}

interface Writable{
	
	public void write();
}

class Book implements Readable,Writable{
	
	@Override
	public void read() {
		System.out.println("Can read.");
	}
	
	@Override
	public void write() {
		System.out.println("Can write.");
	}
}


public class multipleInheritByInterface {

	public static void main(String[] args) {
		
		Book b = new Book();
		b.read();
		b.write();

	}

}
