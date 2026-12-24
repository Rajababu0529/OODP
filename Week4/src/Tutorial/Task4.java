package Tutorial;

public class Task4 {

	public static void main(String[] args) {
		
		String[] ar = {"a","b","c","d","e"};
		try {
			System.out.println(ar[5]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid index. Can't be accessed !");
		}

	}

}
