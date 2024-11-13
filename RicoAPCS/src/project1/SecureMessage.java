package project1;

import java.util.ArrayList;

public class SecureMessage {

    public void encryptMessage(String filename) {
        try {
            // Create Reader and Writer objects with correct parameters
            Reader reader = new Reader("src/project1/", filename);
            Writer writer = new Writer("src/project1/", filename);
            
            // Retrieve the list of lines from the file
            ArrayList<String> array = reader.getList();
            
            // Initialize Cryptic object for encryption
            Cryptic cryptic = new Cryptic();
            
            // Initialize the final message to an empty string
            StringBuilder fullMessage = new StringBuilder();
            
            // Loop through each line in the array and encrypt it
            for (String message : array) {
                String key = cryptic.getKeycode();
                String encryptedMessage = cryptic.encrypt(message, key);
                fullMessage.append(encryptedMessage).append("\n"); // Append each encrypted line
            }
            
            // Write the encrypted message to the file
            writer.writeToFile(fullMessage.toString());
            
        } catch (Exception error) {
            error.printStackTrace();
        }
    }
    
    public void decryptMessage(String filename) {
        try {
            // Create Reader and Writer objects with correct parameters
            Reader reader = new Reader("src/project1/", filename);
            Writer writer = new Writer("src/project1/", "decrypted_" + filename);
            
            // Retrieve the list of encrypted lines from the file
            ArrayList<String> array = reader.getList();
            
            // Initialize Cryptic object for decryption
            Cryptic cryptic = new Cryptic();
            
            // Initialize the decrypted message
            StringBuilder decryptedMessage = new StringBuilder();
            
            // Loop through each encrypted line and decrypt it
            for (String encryptedLine : array) {
                String key = cryptic.getKeycode();
                String decryptedLine = cryptic.decrypt(encryptedLine, key);
                decryptedMessage.append(decryptedLine).append("\n"); // Append each decrypted line
            }
            
            // Write the decrypted message to a new file with prefix "decrypted_"
            writer.writeToFile(decryptedMessage.toString());
            
        } catch (Exception error) {
            error.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        SecureMessage secureMessage = new SecureMessage();
        
        // Test encrypting and decrypting a file
        String filename = "Test.txt";
        secureMessage.encryptMessage(filename);
        secureMessage.decryptMessage(filename);
    }
}