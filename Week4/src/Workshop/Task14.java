package Workshop;

import java.util.Scanner;

public class Task14 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter choice (1 or 2): ");
            int choice = sc.nextInt();

            if (choice == 1) {
                int result = 10 / 0;
                System.out.println(result);
            } else if (choice == 2) {
                int[] arr = {10, 20, 30};
                System.out.println(arr[5]);
            }

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception occurred: " + e);
        }

        sc.close();

	}

}
