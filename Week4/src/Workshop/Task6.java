package Workshop;

import java.util.Scanner;

class validNumber extends RuntimeException{
	private static final long serialVersionUID = 1L;

	validNumber(String s){
		super(s);
	}
}

public class Task6 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter a number: ");
			int a = sc.nextInt();
			
			if(a < 0) {
				extracted();
			}else {
				System.out.println("Valid Number: " + a);
			}
		}catch(validNumber e) {
			System.out.println(e);
		}
		sc.close();
	}

	private static void extracted() {
		throw new validNumber("Number cannot be negative. Please enter positive number.");
	}

}
