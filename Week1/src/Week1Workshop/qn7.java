package Week1Workshop;

import java.util.Scanner;
public class qn7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter principal amount: ");
		double P = sc.nextDouble();
		
		System.out.println("Enter rate of interest: ");
		int R = sc.nextInt();
		
		System.out.println("Enter time period: ");
		int T = sc.nextInt();
		
		double SI = (P*T*R)/100;
		
		System.out.println("The calculated interest amount is: " + SI);
		
		sc.close();
		
	}

}
