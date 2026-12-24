package Tutorial;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Task7 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		try {
			FileReader f = new FileReader("data,txt");
			try {
				
				System.out.println("Enter first number: ");
				int a = sc.nextInt();
				
				System.out.println("Enter second number: ");
				int b = sc.nextInt();
				
				int result = a/b;
				System.out.println(result);
			}catch(ArithmeticException e) {
				System.out.println("Cannot be divided by zero.");
			}
		}catch(IOException e){
			System.out.println("Invalid file name. File can't be accessed !");
		}
		sc.close();
	}

}
