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
		// Make a loop using the list; call the encrypt method to encrypt the entire source message
		// create a Writer object - push (same parameter as reader) - push
		
		try {
			Reader reader = new Reader(filename, "src/project1/"); //your parameters are reversed
			Writer writer = new Writer(filename, "src/project1/"); //your parameters are reversed
			ArrayList<String> array = reader.getList();
			
			Cryptic cryptic = new Cryptic();
			
			String fullMessage = null; //initialize this to an empty String
			for(int i = 0; i < array.size(); i++) {
				String message = array.get(i);
				String key = cryptic.getKeycode();
				String encryptedMessage = cryptic.encrypt(message, key);
				fullMessage += encryptedMessage;
			}
			
			writer.writeToFile(fullMessage);
			
			
		} catch(Exception error) {
			
		}
	}
	
	public void decryptMesssage() {
		
	}
	
	public static void main(String[] args) {
		
	}
	
}
