package Workshop;

import java.io.IOException;

public class Task15 {

	static void methodOne() throws IOException {
        throw new IOException("File error occurred.");
    }

    static void methodTwo() throws IOException {
        methodOne();
    }

    public static void main(String[] args) {
        try {
            methodTwo();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
