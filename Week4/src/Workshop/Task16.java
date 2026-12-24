package Workshop;

import java.io.IOException;

public class Task16 {

	static void readFile() throws IOException {
        try {
            throw new IOException("File reading failed.");
        } catch (IOException e) {
            System.out.println("Exception caught in readFile.");
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            readFile();
        } catch (IOException e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
    }
}
