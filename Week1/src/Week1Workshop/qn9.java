package Week1Workshop;

import java.util.Scanner;

public class qn9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the radius of the circle: ");
		int r = sc.nextInt();
		
		double area = Math.PI * r * r;
		System.out.println("The area of the circle is: " + area);
		
		sc.close();
	}

}
