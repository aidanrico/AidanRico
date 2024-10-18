package project1;

public class SecureMessage {

	public void encryptMessage(String filename) {
		//create a try-catch block - push
		// Inside the try - create Reader object
			//path: src/project1/
			//name: source
			
		try {
			Reader reader = new Reader(filename, "src/project1/");
		} catch(Exception error) {
			
		}
	}
	
	public void decryptMesssage() {
		
	}
	
	public static void main(String[] args) {
		
	}
	
}
