package Week1Workshop;

import java.util.Scanner;

public class qn5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the length of square: ");
		double l = sc.nextDouble();
		
		System.out.println("The area of square is: " + (l*l));
		
		sc.close();
	}

}
