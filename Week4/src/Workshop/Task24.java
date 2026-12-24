package Workshop;

import java.util.Scanner;

public class Task24 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Enter an integer: ");
                int number = Integer.parseInt(sc.nextLine());

                System.out.println("Valid number: " + number);
                break;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Try again.");
            }
        }

        System.out.println("Program completed successfully.");
        sc.close();

	}

}
