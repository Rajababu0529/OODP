package Week1Workshop;

import java.util.Scanner;

public class qn8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number: ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter second number: ");
		int num2 = sc.nextInt();
		
		System.out.println("The sum of " + num1 + " and " + num2 +" is " + (num1 + num2));
		System.out.println("The difference of " + num1 + " and " + num2 +" is " + (num1 - num2));
		System.out.println("The product of " + num1 + " and " + num2 +" is " + (num1 * num2));
		System.out.println("The quotient of " + num1 + " and " + num2 +" is " + (num1 / num2));
		
		sc.close();
	}

}
