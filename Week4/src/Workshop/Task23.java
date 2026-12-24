package Workshop;

class InvalidAgeException1 extends Exception {
    private static final long serialVersionUID = 1L;

	InvalidAgeException1(String message) {
        super(message);
    }
}

class InvalidMarksException extends Exception {
    private static final long serialVersionUID = 1L;

	InvalidMarksException(String message) {
        super(message);
    }
}

public class Task23 {
    static void checkAge(int age) throws InvalidAgeException1 {
        if (age < 18) {
            throw new InvalidAgeException1("Age must be 18 or above.");
        }
    }

    static void checkMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100.");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(16);
        } catch (InvalidAgeException1 e) {
            System.out.println(e.getMessage());
        }

        try {
            checkMarks(120);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}