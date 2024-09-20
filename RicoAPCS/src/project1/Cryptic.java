package project1;

import java.util.Random;

public class Cryptic
{
       private String keycode;

       //initializes the keycode – creates a String with the 
       //10 digits (0 – 9) in a random order
        public Cryptic() 
        {
            Random rand = new Random();
             for(int i = 0; i < 10; i++);
            { 
            	keycode += rand.nextInt(10);
            	
            }
            
            
            
            
            keycode = "";
            for(int i = 0; i < 10; i++);
            {
            	keycode += (int)(Math.random() * 10);
            }
            
            
            this.keycode = "920175";//using to test the Monday example
        }

      //Create a public accessor method to get the generated keycode 
        
        
        
        public String getKeycode()
        {
        	return this.keycode;
        }
        public void setKeycode(String keycode) 
        {
			this.keycode = keycode;
		}

	//Precondition: sourceChar and keyChar are one-character Strings and are not null
      //Postcondition: returns an encrypted one-character String
      public String getCode(String sourceChar, String keyChar) 
      {
    	  if(sourceChar == null)
    		  return "";
    	  char sourceCharacter = sourceChar.charAt(0);
    	  int sourceCharacterValue = (int)sourceCharacter;//ASCII
    	  int keyCharValue = Integer.parseInt(keyChar);
    	  int sum = sourceCharacterValue + keyCharValue; //coded ascii
    	  char encrypted = (char)sum;
    	  return ""+encrypted;
    	  
      }

      //Precondition: codedChar and keyChar are one-character Strings and are not null
      //Postcondition: returns a decrypted one-character String
      public String getSource(String codedChar, String keyChar) 
      {
    	  char codedCharacter = codedChar.charAt(0);
    	  int codedCharacterValue = (int)codedCharacter;
    	  int keyCharValue = Integer.parseInt(keyChar);
    	  int difference = codedCharacterValue - keyCharValue;
    	  char decrypted = (char)difference;
    	  return ""+decrypted;
    	  
      }
   
     //Precondition: source and key are not null
     //Postcondition: returns the entire encrypted message
      public String encrypt(String source, String key)
      {
		String encryptedMessage = "";
		for(int i = 0; i < source.length(); i++) {
			encryptedMessage += getCode(""+source.charAt(i), ""+key.charAt(i % key.length()));
		}
		return encryptedMessage;	
      
      }

     //Precondition: coded and key are not null
     //Postcondition: returns the entire decrypted message
      public String decrypt(String coded, String key)
      {
          String decryptedMessage = "";
          for (int i = 0; i < coded.length(); i++)
          {
              decryptedMessage += getSource("" + coded.charAt(i), "" + key.charAt(i % key.length()));
          }
          
          return decryptedMessage;
      }
}