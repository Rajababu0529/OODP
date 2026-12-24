package Workshop;

import java.util.Scanner;

public class Task1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		// Exception
		try {
			System.out.println("Enter first number: ");
			int a = sc.nextInt();
			
			System.out.println("Enter second number: ");
			int b = sc.nextInt();
			
			int result = a/b;
			System.out.println(result);
		}catch(ArithmeticException e ) {
			System.out.println("Cannot be divided by zero." + e);
		}
		sc.close();

		//Error
		System.out.println(5/0);
	}

}
