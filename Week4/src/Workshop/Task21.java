package Workshop;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Task21 {

	public static void main(String[] args) {
		
		BufferedReader br = null;

        try {
            br = new BufferedReader(new FileReader("sample.txt"));
            System.out.println(br.readLine());

        } catch (IOException e) {
            System.out.println("Error reading file.");

        } finally {
            if (br != null) {
                try {
                    br.close();
                    System.out.println("File closed successfully.");
                } catch (IOException e) {
                    System.out.println("Error closing file.");
                }
            }
        }

	}

}
