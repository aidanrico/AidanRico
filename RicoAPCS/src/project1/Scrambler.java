package project1;

public class Scrambler {

  private String encryptedMessage;

  //Precondition: encryptedMessage is not null and was properly encrypted
  public Scrambler(String encryptedMessage) {
    this.encryptedMessage = encryptedMessage;
  }

  //returns the encryptedMessage
  public String getEncryptedMessage() { //[1 point]
    return encryptedMessage;
  }

  //Precondition: encryptedMessage is not null and was properly encrypted
  //changes the current encrypted message to another one
  public void setEncryptedMessage(String encryptedMessage) { //[1 point]
    if (encryptedMessage != null && !encryptedMessage.isEmpty()) {
      this.encryptedMessage = encryptedMessage;
    }
  }

  //returns the scrambled encrypted message based on the algorithm described above
  public String scramble() {
    int middle = this.getEncryptedMessage().length() / 2;
    boolean isOdd = false;

    if (this.getEncryptedMessage().length() % 2 == 1) {
      isOdd = true;
      middle += 1;
    }

    String firstPart = this.getEncryptedMessage().substring(0, middle);
    String secondPart = this.getEncryptedMessage().substring(middle);

    if (isOdd) secondPart += "L";

    String scrambled = "";
    for (int i = 0; i < firstPart.length(); i++) scrambled +=
      firstPart.substring(i, i + 1) + secondPart.substring(i, i + 1);

    if (isOdd) scrambled = scrambled.substring(0, scrambled.length() - 1);

    return scrambled;
  }

  //Precondition: scrambledEncryptedMessage is not null and was properly encrypted //and scrambled
  //returns the original encrypted message
  public String unscramble(String scrambledEncryptedMessage) { //[5 points]
    //firstPart (even), secondPart(odd)
    // loop - scrambledEncryptedMessage
    StringBuilder firstPart = new StringBuilder();
    StringBuilder secondPart = new StringBuilder();

    for (int i = 0; i < scrambledEncryptedMessage.length(); i++) {
      if (i % 2 == 0) {
        firstPart.append(scrambledEncryptedMessage.charAt(i));
      } else {
        secondPart.append(scrambledEncryptedMessage.charAt(i));
      }
    }

    return firstPart.toString() + secondPart.toString();
  }
}
