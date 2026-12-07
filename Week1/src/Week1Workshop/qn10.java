package Week1Workshop;

import java.util.Scanner;

public class qn10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the quantity of item: ");
		int quantity = sc.nextInt();
		
		System.out.println("Enter price per item: ");
		double price = sc.nextDouble();
		
		double totalPrice = quantity * price;
		
		System.out.println("The total purchase price is:  $" + totalPrice);
		
		sc.close();
	}

}
