package Tutorial;

public class Task8 {

	public static void main(String[] args) {
		
		try {
			System.out.println(6/0);
		}catch(ArithmeticException e){
			System.out.println("Cannot be divided by zero.");
		}finally {
			System.out.println("Operation completed.");
		}

	}

}
