package Week1Workshop;

import java.util.Scanner;

public class qn4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first side of triangle: ");
		int a = sc.nextInt();
		
		System.out.println("Enter second side of triangle: ");
		int b = sc.nextInt();
		
		System.out.println("Enter third side of triangle: ");
		int c = sc.nextInt();
		
		double s = (a+b+c)/2;
		
		double area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
		
		System.out.println("The area of triangle is " +area + "square unit.");
		
		sc.close();
		
	}

}
