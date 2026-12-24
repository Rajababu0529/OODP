package Tutorial;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Task3 {

	public static void main(String[] args) {
		
		try{
			FileReader f = new FileReader("data.txt");
		}catch(FileNotFoundException e) {
			System.out.println("File not found. Please enter valid file name !");
		}

	}

}
