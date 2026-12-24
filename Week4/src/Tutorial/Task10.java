package Tutorial;

import java.io.FileReader;
import java.io.IOException;

public class Task10 {

	public static void readData(String a) throws IOException{
		FileReader f = new FileReader(a);
		f.close();
		
	}
	
	public static void main(String[] args) {
		
		try {
			readData("data.txt");
		}catch(IOException e) {
			System.out.println("Invalid file ! Can't be accessed.");
		}

	}

}
