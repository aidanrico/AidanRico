package project1;

import java.util.ArrayList;

public class SecureMessage {

	public void encryptMessage(String filename) {
		//create a try-catch block - push
		// Inside the try - create Reader object
			//path: src/project1/
			//name: source
		//Call the getList and store the value as an array
		//Create a Cryptic object
			
		try {
			Reader reader = new Reader(filename, "src/project1/");
			ArrayList<String> array = reader.getList();
			
			Cryptic cryptic = new Cryptic();
			
			
			
			
		} catch(Exception error) {
			
		}
	}
	
	public void decryptMesssage() {
		
	}
	
	public static void main(String[] args) {
		
	}
	
}
