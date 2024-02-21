package unit4;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DecimalFormat;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.text.PlainDocument;

import org.json.JSONObject;
import javax.swing.*;
import javax.swing.text.*;

@SuppressWarnings("unused")
public class CurrencyConverterModified extends JFrame {
	private static final long serialVersionUID = 3919884914959388214L;

	private Container contentPane;
	DecimalFormat dollars = new DecimalFormat("$0.00");

	private JLabel dollarsJLabel, typeJLabel, convertedAmountJLabel;
	private JTextField dollarsJTextField, convertedAmountJTextField;
	
	String[] currencyCodes = {
		    "AED", "AFN", "ALL", "AMD", "ANG", "AOA", "ARS", "AUD", "AWG", "AZN",
		    "BAM", "BBD", "BDT", "BGN", "BHD", "BIF", "BMD", "BND", "BOB", "BRL",
		    "BSD", "BTN", "BWP", "BYR", "BZD", "CAD", "CDF", "CHF", "CLP", "CNY",
		    "COP", "CRC", "CUC", "CVE", "CZK", "DJF", "DKK", "DOP", "DZD", "EEK",
		    "EGP", "ERN", "ETB", "EUR", "FJD", "FKP", "GBP", "GEL", "GHS", "GIP",
		    "GMD", "GNF", "GQE", "GTQ", "GYD", "HKD", "HNL", "HRK", "HTG", "HUF",
		    "IDR", "ILS", "INR", "IQD", "IRR", "ISK", "JMD", "JOD", "JPY", "KES",
		    "KGS", "KHR", "KMF", "KPW", "KRW", "KWD", "KYD", "KZT", "LAK", "LBP",
		    "LKR", "LRD", "LSL", "LTL", "LVL", "LYD", "MAD", "MDL", "MGA", "MKD",
		    "MMK", "MNT", "MOP", "MRO", "MUR", "MVR", "MWK", "MXN", "MYR", "MZM",
		    "NAD", "NGN", "NIO", "NOK", "NPR", "NZD", "OMR", "PAB", "PEN", "PGK",
		    "PHP", "PKR", "PLN", "PYG", "QAR", "RON", "RSD", "RUB", "SAR", "SBD",
		    "SCR", "SDG", "SEK", "SGD", "SHP", "SLL", "SOS", "SRD", "SYP", "SZL",
		    "THB", "TJS", "TMT", "TND", "TRY", "TTD", "TWD", "TZS", "UAH", "UGX",
		    "USD", "UYU", "UZS", "VEB", "VND", "VUV", "WST", "XAF", "XCD", "XDR",
		    "XOF", "XPF", "YER", "ZAR", "ZMK", "ZWR"
	};
	JComboBox<String> currencyDropdown = new JComboBox<>(currencyCodes);

	public CurrencyConverterModified() {
		createUserInterface();
	}

	private void setUpContentPane() {
		contentPane = getContentPane();
		contentPane.setLayout(null);
		contentPane.setBackground(Color.white);
	}

	private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height) {;
		label = new JLabel(text);
		label.setFont(new Font("Helvetica", Font.PLAIN, 16));
		label.setBounds(x, y, width, height);
		contentPane.add(label);
		return label;
	}

	private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height) {
		field = new JTextField(text);
		field.setFont(new Font("Helvetica", Font.PLAIN, 16));
		field.setBounds(x, y, width, height);
		field.setHorizontalAlignment(JTextField.CENTER);
		contentPane.add(field);
		return field;
	}

	private void setUpWindow() {
		this.setTitle("Mr. Lake's Currency Converter 😹");
		this.setBounds(400, 400, 340, 180);
		this.setVisible(true);
		this.setResizable(false);
		this.setLocationRelativeTo(null);
	}
	
	private KeyListener createCurrencyKeyListener() {
		KeyAdapter listener = new KeyAdapter() {
		    public void keyReleased(KeyEvent e) {
		        char c = e.getKeyChar();
		        if (c >= '0' && c <= '9') {
				    performConversion();
		        } else {
		            e.consume();
		        }
		      }
		    };
		    return listener;
	}
	
	private void performConversion() {
			String dollarsString = dollarsJTextField.getText();
			String currencyType = (String) currencyDropdown.getSelectedItem().toString().toUpperCase();
			
			if (dollarsString.isEmpty()) {
			} else {
				try {
					URL rateFetchURL = new URL("https://openexchangerates.org/api/latest.json?app_id=2316aa88d447454fb47cccb3427dbc47&base=USD&symbols=" + currencyType + "&prettyprint=false&show_alternative=false");
					HttpURLConnection connection = (HttpURLConnection) rateFetchURL.openConnection();
					connection.setRequestMethod("GET"); // Or "POST", "PUT", etc.
					connection.setRequestProperty("accept", "application/json");
					BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
					String inputLine;
					StringBuffer content = new StringBuffer();
				while ((inputLine = in.readLine()) != null) {
			    	content.append(inputLine);
				}
				in.close();
				
				System.out.println(content);
				
				String jsonString = content.toString();
				JSONObject jsonObject = new JSONObject(jsonString);
				JSONObject value = (JSONObject) jsonObject.get("rates");
				
				double conversionRate = value.getDouble(currencyType.toString().toUpperCase());
			
				System.out.println(value);
				System.out.println(conversionRate);

				connection.disconnect();
		
				double amount = Double.parseDouble(dollarsString);
				convertedAmountJTextField.setText(dollars.format(amount * conversionRate));	
			} catch (Exception error) {
				JOptionPane.showMessageDialog(null, "The conversion failed", "ERROR", JOptionPane.ERROR_MESSAGE);
				System.out.println(error);
			}
		}
	}
	
	private void createUserInterface() {
		this.setUpContentPane();

		dollarsJLabel = this.setUpLabel(dollarsJLabel, "US Dollars($) to Convert:", 10, 20, 200, 40);
		typeJLabel = this.setUpLabel(typeJLabel, "Currency:", 10, 60, 200, 40);
		convertedAmountJLabel = this.setUpLabel(convertedAmountJLabel, "Converted Amount:", 10, 100, 200, 40);
		
		dollarsJTextField = this.setUpTextField(dollarsJTextField, "100", 200, 20, 100, 40);
		dollarsJTextField.addKeyListener(this.createCurrencyKeyListener());
        PlainDocument doc = (PlainDocument) dollarsJTextField.getDocument();
        doc.setDocumentFilter(new NumericDocumentFilter());
		
		currencyDropdown.setBounds(200, 60, 100, 40);
		currencyDropdown.addItemListener(new ItemListener() {
		    public void itemStateChanged(ItemEvent event) {
		        if (event.getStateChange() == ItemEvent.SELECTED) {
		        	performConversion();
		        }
		    }
		});
		contentPane.add(currencyDropdown);

		convertedAmountJTextField = this.setUpTextField(convertedAmountJTextField, "", 200, 100, 100, 40);
		convertedAmountJTextField.setEditable(false);

		this.setUpWindow();
	}

	public static void main(String[] args) {
		CurrencyConverterModified app = new CurrencyConverterModified();
		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
    static class NumericDocumentFilter extends DocumentFilter {
        @Override
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if (string == null) {
                return;
            }
            if (string.matches("[0-9]+")) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            if (text == null) {
                return;
            }
            if (text.matches("[0-9]+")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }
}