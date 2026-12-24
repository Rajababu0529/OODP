package Workshop;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Task5 {

	public static void main(String[] args) {
	
		//Checked Exception : It is resolved in compile time and it is necessary to handle this exception while writing program.
		try{
			FileReader fr = new FileReader("data.txt");
		}catch(IOException e1) {
			System.out.println("Invalid filename ! Can't be accessed.");
		}
		
		
		//Unchecked Exception : It is resolved in runtime and whether to handle using try catch depends on user decision.
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter first number: ");
			int a = sc.nextInt();
			
			System.out.println("Enter second number: ");
			int b = sc.nextInt();
			
			int result = a/b;
			System.out.println(result);
		}catch(ArithmeticException e2 ) {
			System.out.println("Cannot be divided by zero." + e2);
		}
		sc.close();

	}

}
