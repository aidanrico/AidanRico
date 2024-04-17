package unit12.FlagQuiz;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class Flag {

  private final String path = "src/unit12/flags/";
  public static String result;

  public JLabel getFlagDisplay(String country) {
    String imagePath = path + country + ".png";
    result = country;

    JLabel flagIconJLabel = new JLabel();

    flagIconJLabel.setIcon(new ImageIcon(imagePath));

    return flagIconJLabel;
  }
}
