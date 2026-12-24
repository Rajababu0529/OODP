package Workshop;

class InvalidAgeException extends Exception {
    private static final long serialVersionUID = 1L;

	InvalidAgeException(String message) {
        super(message);
    }
}

public class Task18 {
    public static void main(String[] args) {
        int age = 16;

        try {
            if (age < 18) {
                throw new InvalidAgeException("Age must be 18 or above.");
            }

            System.out.println("Eligible.");

        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}