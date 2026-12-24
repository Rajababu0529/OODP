package Tutorial;

public class Task2 {

	public static void main(String[] args) {
		
		try {
			System.out.println(6/0);
		}catch(Exception e) {
			System.out.println(e.getClass());
			System.out.println(e.getClass().getName());
		}

	}

}
