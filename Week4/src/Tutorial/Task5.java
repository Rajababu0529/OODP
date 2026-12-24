package Tutorial;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter first number: ");
			int a = sc.nextInt();
			
			System.out.println("Enter second number: ");
			int b = sc.nextInt();
			
			int result = a / b ;
			System.out.println(result);
		}catch(ArithmeticException e1) {
			System.out.println("Cannot be divided by zero.");
		}catch(InputMismatchException e2) {
			System.out.println("Invalid input. Please enter integer only.");
		}
		sc.close();
	}

}
