package Workshop;

interface A{
	public void show();
}

interface B{
	public void show();
}

class C implements A,B{
	
	@Override
	public void show() {
		System.out.println("This is how multiple inheritance is handled using default method conflicts.");
	}
}

public class defaultMethodConflicts {

	public static void main(String[] args) {
		
		C c = new C();
		c.show();

	}

}
