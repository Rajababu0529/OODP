package Week1Workshop;

import java.util.Scanner;

public class qn6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the temperature in Celsius: ");
		double C = sc.nextDouble();
		
		System.out.println("The given temperature in degree fahrenheit is: " + (C * 9/5 + 32 ));
		
		sc.close();
	}

}
