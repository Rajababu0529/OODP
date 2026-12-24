package Workshop;

import java.util.Scanner;

public class Task4 {

	private static int[] ns;

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int[] ar = {1,2,3,4,5};
		ns = null;
		
		try {
			// Arithmetic Exception
			System.out.println("Enter first number: ");
			int a = sc.nextInt();
			
			System.out.println("Enter second number: ");
			int b = sc.nextInt();
			
			int result = a/b;
			System.out.println(result);
			
			
			// ArrayIndexOutOfBoundsException
			System.out.println(ar[4]);
			
			// NullPointerException
			System.out.println(ns.length);
		}catch(ArithmeticException e1 ) {
			System.out.println("Cannot be divided by zero." + e1);
		}catch(ArrayIndexOutOfBoundsException e2) {
			System.out.println("Invalid index ! Cannot be accessed." + e2);
		}catch(NullPointerException e3) {
			System.out.println("Cannot access null value. Please assign any value to the variable.");
		}
		sc.close();

	}

}
