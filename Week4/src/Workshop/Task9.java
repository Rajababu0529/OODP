package Workshop;

import java.util.Scanner;

public class Task9 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            if (age < 0) {
                extracted();
            }

            System.out.println("Valid age: " + age);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
	}

	private static void extracted() {
		throw new IllegalArgumentException("Age cannot be negative.");
	}

}
