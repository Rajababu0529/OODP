package Workshop;

import java.io.IOException;

public class Task3 {

	/*
    Object
      └── Throwable
          ├── Error
          │   ├── StackOverflowError
          │   ├── OutOfMemoryError
          │   └── AssertionError
          │
          └── Exception
              ├── IOException
              ├── SQLException
              ├── ClassNotFoundException
              ├── InterruptedException
              └── RuntimeException
                  ├── ArithmeticException
                  ├── NullPointerException
                  ├── ArrayIndexOutOfBoundsException
                  └── NumberFormatException
    */

    public static void main(String[] args) {

        // Checked exception
        try {
            throw new IOException("File reading failed.");
        } catch (IOException e) {
            System.out.println("Checked: " + e.getMessage());
        }

        // Unchecked exception
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Unchecked: Cannot divide by zero.");
        }

        // Error example for demonstration
        try {
            throw new AssertionError("Assertion failed.");
        } catch (AssertionError e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
