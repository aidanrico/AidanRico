package unit4;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.text.DecimalFormat;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class CurrencyConverter extends JFrame {

  private static final long serialVersionUID = 3919884914959388214L;

  private Container contentPane;
  DecimalFormat dollars = new DecimalFormat("$0.00");

  private JLabel dollarsJLabel, typeJLabel, convertedAmountJLabel;
  private JTextField dollarsJTextField, typeJTextField, convertedAmountJTextField;

  private JButton convertJButton;

  // Constructor
  public CurrencyConverter() {
    createUserInterface();
  }

  private void setUpContentPane() {
    contentPane = getContentPane();
    contentPane.setLayout(null);
    contentPane.setBackground(Color.GRAY);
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
    this.setTitle("Currency Converter");
    this.setBounds(400, 400, 340, 300);
    this.setVisible(true);
    this.setResizable(false);
  }

  private KeyListener createCurrencyKeyListener() {
    KeyAdapter listener = new KeyAdapter() {
      public void keyPressed(KeyEvent event) {
        currencyKeyListenerActionPerformed(event);
      }
    };
    return listener;
  }

  private void currencyKeyListenerActionPerformed(KeyEvent event) {
    convertedAmountJTextField.setText("");
  }

  private ActionListener createConvertActionListener() {
    ActionListener listener = new ActionListener() {
      public void actionPerformed(ActionEvent event) {
        convertJButtonActionPerformed(event);
      }
    };
    return listener;
  }

  private void convertJButtonActionPerformed(ActionEvent event) {
    try {
      String dollarsString = dollarsJTextField.getText();
      String currencyType = typeJTextField.getText().replaceAll(" ", "");

      double amount = Double.parseDouble(dollarsString);
      if (currencyType.equalsIgnoreCase("EUR")) {
        convertedAmountJTextField.setText(dollars.format(amount * 0.91));
        typeJTextField.setText("EUR");
      } else if (currencyType.equalsIgnoreCase("CAD")) {
        convertedAmountJTextField.setText(dollars.format(amount * 1.34));
        typeJTextField.setText("CAD");
      } else if (currencyType.equalsIgnoreCase("AUD")) {
        convertedAmountJTextField.setText(dollars.format(amount * 1.49));
        typeJTextField.setText("AUD");
      } else if (currencyType.equalsIgnoreCase("GBP")) {
        convertedAmountJTextField.setText(dollars.format(amount * 0.79));
        typeJTextField.setText("GBP");
      } else if (currencyType.equalsIgnoreCase("MXN")) {
        convertedAmountJTextField.setText(dollars.format(amount * 17.09));
        typeJTextField.setText("MXN");
      }
    } catch (Exception error) {
      JOptionPane.showMessageDialog(
        null,
        "The conversion failed",
        "ERROR",
        JOptionPane.ERROR_MESSAGE
      );
    }
  }

  private void createUserInterface() {
    this.setUpContentPane();

    dollarsJLabel =
      this.setUpLabel(
          dollarsJLabel,
          "US Dollars($) to Convert:",
          10,
          20,
          200,
          40
        );
    typeJLabel =
      this.setUpLabel(typeJLabel, "Type EUR,CAD,AUD,GBP,MXN:", 10, 60, 200, 40);
    convertedAmountJLabel =
      this.setUpLabel(
          convertedAmountJLabel,
          "Converted Amount:",
          10,
          100,
          200,
          40
        );

    dollarsJTextField =
      this.setUpTextField(dollarsJTextField, "100", 200, 20, 100, 40);
    dollarsJTextField.addKeyListener(this.createCurrencyKeyListener());

    typeJTextField =
      this.setUpTextField(typeJTextField, "EUR", 200, 60, 100, 40);
    typeJTextField.addKeyListener(this.createCurrencyKeyListener());

    convertedAmountJTextField =
      this.setUpTextField(convertedAmountJTextField, "$121", 200, 100, 100, 40);
    convertedAmountJTextField.setEditable(false);

    convertJButton =
      this.setUpButton(convertJButton, "Convert", 120, 170, 100, 40);
    convertJButton.addActionListener(this.createConvertActionListener());

    this.setUpWindow();
  }

  public static void main(String[] args) {
    CurrencyConverter app = new CurrencyConverter();
    app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  }
}
