package Tutorial;

import java.util.ArrayList;

public class Task1 {

	public static void main(String[] args) {
		
		try {
			System.out.println(4/0);
		}catch(ArithmeticException e) {
			System.out.println("Cannot be divided by zero !");
		}
		
		try {
			ArrayList<int[]> l = new ArrayList<>();
			while(true) {
				l.add(new int[123456]);
			}
		}catch(OutOfMemoryError e) {
			System.out.println("Memory full !");
		}

	}

}
