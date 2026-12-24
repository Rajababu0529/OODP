package Workshop;

class CustomCheckedException extends Exception {
    private static final long serialVersionUID = 1L;

	CustomCheckedException(String message) {
        super(message);
    }
}

class CustomUncheckedException extends RuntimeException {
    private static final long serialVersionUID = 1L;

	CustomUncheckedException(String message) {
        super(message);
    }
}

public class Task17 {
    static void checkNumber(int num) throws CustomCheckedException {
        if (num < 0) {
            throw new CustomCheckedException("Negative number.");
        }
    }

    static void checkZero(int num) {
        if (num == 0) {
            throw new CustomUncheckedException("Number is zero.");
        }
    }

    public static void main(String[] args) {
        try {
            checkNumber(-5);
        } catch (CustomCheckedException e) {
            System.out.println("Checked: " + e.getMessage());
        }

        try {
            checkZero(0);
        } catch (CustomUncheckedException e) {
            System.out.println("Unchecked: " + e.getMessage());
        }
    }
}