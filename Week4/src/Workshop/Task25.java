package Workshop;

import java.io.IOException;

public class Task25 {

	static void checkAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Invalid age.");
        }
    }

    static void readFile() throws IOException {
        throw new IOException("File reading failed.");
    }

    public static void main(String[] args) {
        try {
            checkAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            readFile();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
