package unit4;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Encryption extends JFrame {

  private static final long serialVersionUID = 2829740505055479705L;

  //contentPane
  private Container contentPane;

  private JLabel fourDigitIntegerJLabel, encrytedDigitsJLabel;
  private JTextField fourDigitIntegerJTextField, encryptDigit1JTextField, encryptDigit2JTextField, encryptDigit3JTextField, encryptDigit4JTextField;

  private JButton encryptJButton;

  //Constructor
  public Encryption() {
    createUserInterface();
  }

  private void setUpContentPane() {
    contentPane = getContentPane();
    contentPane.setLayout(null);
    contentPane.setBackground(Color.PINK);
  }

  private JLabel setUpLabel(
    JLabel label,
    String text,
    int x,
    int y,
    int width,
    int height
  ) {
    label = new JLabel(text);
    label.setBounds(x, y, width, height);
    contentPane.add(label);
    return label;
  }

  private JTextField setUpTextField(
    JTextField field,
    String text,
    int x,
    int y,
    int width,
    int height
  ) {
    field = new JTextField(text);
    field.setBounds(x, y, width, height);
    field.setHorizontalAlignment(JTextField.CENTER);
    field.setEditable(false);
    contentPane.add(field);
    return field;
  }

  private JButton setUpButton(
    JButton button,
    String text,
    int x,
    int y,
    int width,
    int height
  ) {
    button = new JButton(text);
    button.setBounds(x, y, width, height);
    contentPane.add(button);
    return button;
  }

  private void setUpWindow() {
    this.setTitle("Encryption");
    this.setBounds(400, 400, 350, 150);
    this.setVisible(true);
    this.setResizable(false);
  }

  private KeyListener createEncryptionKeyListener() {
    KeyAdapter listener = new KeyAdapter() {
      public void keyPressed(KeyEvent event) {
        encryptionKeyListenerActionPerformed(event);
      }
    };
    return listener;
  }

  private void encryptionKeyListenerActionPerformed(KeyEvent event) {
    encryptDigit1JTextField.setText(" ");
    encryptDigit2JTextField.setText(" ");
    encryptDigit3JTextField.setText(" ");
    encryptDigit4JTextField.setText(" ");
  }

  private ActionListener createEncryptionActionListener() {
    ActionListener listener = new ActionListener() {
      public void actionPerformed(ActionEvent event) {
        encryptionButtonActionPerformed(event);
      }
    };
    return listener;
  }

  private void encryptionButtonActionPerformed(ActionEvent event) {
    try {
      String input = fourDigitIntegerJTextField.getText();
      if (input.length() == 4) {
        String firstDigitString = input.substring(0, 1);
        String secondDigitString = input.substring(1, 2);
        String thirdDigitString = input.substring(2, 3);
        String fourthDigitString = input.substring(3, 4);
        // anytime you can copy and past a code it is a loop

        //if it is a letter error

        int firstDigit = Integer.parseInt(firstDigitString);
        int secondDigit = Integer.parseInt(secondDigitString);
        int thirdDigit = Integer.parseInt(thirdDigitString);
        int fourthDigit = Integer.parseInt(fourthDigitString);

        // ! a digit

        int encryptedFirstDigit = (firstDigit + 11) % 7;
        int encryptedSecondDigit = (secondDigit + 11) % 7;
        int encryptedThirdDigit = (thirdDigit + 11) % 7;
        int encryptedFourthDigit = (fourthDigit + 11) % 7;

        encryptDigit1JTextField.setText("" + encryptedFirstDigit);
        encryptDigit2JTextField.setText("" + encryptedSecondDigit);
        encryptDigit3JTextField.setText("" + encryptedThirdDigit);
        encryptDigit4JTextField.setText("" + encryptedFourthDigit);
      } else {
        JOptionPane.showMessageDialog(
          null,
          "Please type a four digit number",
          "TOO MANY DIGITS",
          JOptionPane.ERROR_MESSAGE
        );
      }
    } catch (Exception error) {
      JOptionPane.showMessageDialog(
        null,
        "Please ONLY type four numbers",
        "ERROR",
        JOptionPane.ERROR_MESSAGE
      );
    }
  }

  private void createUserInterface() {
    this.setUpContentPane();

    fourDigitIntegerJLabel =
      this.setUpLabel(
          fourDigitIntegerJLabel,
          "Enter 4-digit integer:",
          10,
          10,
          150,
          30
        );
    fourDigitIntegerJTextField =
      this.setUpTextField(fourDigitIntegerJTextField, "1234", 150, 10, 100, 30);
    fourDigitIntegerJTextField.setEditable(true);
    fourDigitIntegerJTextField.addKeyListener(
      this.createEncryptionKeyListener()
    );
    encryptJButton =
      this.setUpButton(encryptJButton, "Encrypt", 250, 10, 100, 30);
    encryptJButton.addActionListener(this.createEncryptionActionListener());
    encrytedDigitsJLabel =
      this.setUpLabel(
          encrytedDigitsJLabel,
          "Encrypted Digits:",
          10,
          60,
          150,
          30
        );

    encryptDigit1JTextField = this.setUpTextField(encryptDigit1JTextField, "5", 150, 60, 20, 30);
    encryptDigit2JTextField = this.setUpTextField(encryptDigit2JTextField, "6", 180, 60, 20, 30);
    encryptDigit3JTextField = this.setUpTextField(encryptDigit3JTextField, "0", 210, 60, 20, 30);
    encryptDigit4JTextField = this.setUpTextField(encryptDigit4JTextField, "1", 240, 60, 20, 30);

    this.setUpWindow();
  }

  public static void main(String[] args) {
    Encryption app = new Encryption();
    app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  }
}
