package Tutorial;

import java.util.Scanner;

public class Task9 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter mark of the student: ");
			int mark = sc.nextInt();
			if(mark < 0 || mark > 100) {
				extracted();
			}else {
				System.out.println("Marks obtained: " + mark);
			}
		}catch(IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
		sc.close();
		
	}

	private static void extracted() {
		throw new IllegalArgumentException("Marks Invalid.");
	}

}
