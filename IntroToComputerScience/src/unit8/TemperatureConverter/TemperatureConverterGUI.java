package unit8.TemperatureConverter;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class TemperatureConverterGUI extends JFrame {
	private static final long serialVersionUID = -7433433258149176615L;
	
	private Container contentPane;
	private JLabel tempLabel, scaleLabel, convertedAmountLabel;
	private JTextField tempTextField, typeTextField;
	private JButton calculateButton;
	private JTextArea convertedAmountTextArea;
	private JScrollPane scroll;

	// constructor
	public TemperatureConverterGUI() {
		createUserInterface();
	}

	private void setUpContentPane() {
		contentPane = getContentPane();
		contentPane.setLayout(null);
		contentPane.setBackground(new Color(200, 100, 120));
	}

	private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height) {
		label = new JLabel(text);
		label.setBounds(x, y, width, height);
		contentPane.add(label);
		label.setForeground(new Color(200, 200, 250));
		label.setFont(new Font("Comfortaa", Font.BOLD, 12));
		return label;
	}

	private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height) {
		field = new JTextField(text);
		field.setBounds(x, y, width, height);
		field.setHorizontalAlignment(JTextField.CENTER);
		contentPane.add(field);
		return field;
	}

	private JButton setUpButton(JButton button, String text, int x, int y, int width, int height) {
		button = new JButton(text);
		button.setBounds(x, y, width, height);
		contentPane.add(button);
		return button;
	}

	private void setUpWindow() {
		this.setTitle("Temperature Converter");
		this.setBounds(400, 400, 340, 300);
		this.setVisible(true);
		this.setResizable(false);
	}

	private JTextArea setUpTextArea(JTextArea area, String text, int x, int y, int width, int height) {
		area = new JTextArea();
		area.setFont(new Font("Comfortaa", Font.BOLD, 14));
		area.setEditable(false);
		return area;
	}

	private JScrollPane setUpJScrollPane(JScrollPane scrollPane, JTextArea area, int x, int y, int width, int height) {
		scrollPane = new JScrollPane(area);
		scrollPane.setBounds(x, y, width, height);
		contentPane.add(scrollPane);
		return scrollPane;
	}

	private void createUserInterface() {
		this.setUpContentPane();
		tempLabel = this.setUpLabel(tempLabel, "Degrees to Convert:", 10, 20, 200, 40);
		scaleLabel = this.setUpLabel(scaleLabel, "Type: K C, or F:", 10, 60, 200, 40);
		convertedAmountLabel = this.setUpLabel(convertedAmountLabel, "Converted Amounts:", 10, 100, 200, 40);
		tempTextField = this.setUpTextField(tempTextField, "100", 200, 20, 100, 40);
		tempTextField.addActionListener(this.createCalculateActionListener());
		typeTextField = this.setUpTextField(typeTextField, "K", 200, 60, 100, 40);
		typeTextField.addActionListener(this.createCalculateActionListener());
		convertedAmountTextArea = this.setUpTextArea(convertedAmountTextArea, "", 145, 110, 190, 170);
		convertedAmountTextArea.setEditable(false);

		calculateButton = this.setUpButton(calculateButton, "Convert", 120, 170, 100, 60);
		calculateButton.addActionListener(this.createCalculateActionListener());

		scroll = this.setUpJScrollPane(scroll, convertedAmountTextArea, 145, 110, 190, 60);
		this.setUpWindow();
	}

// listener
	private ActionListener createCalculateActionListener() {
		ActionListener listener = new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				CalculateJButtonActionPerformed(event);
			}
		};
		return listener;
	}

	private void CalculateJButtonActionPerformed(ActionEvent event) {

		convertedAmountTextArea.setText("");

		try {
			int a = Integer.parseInt(tempTextField.getText());
			TemperatureConverterCalculator calculator = new TemperatureConverterCalculator();
			String x = "" + typeTextField.getText().toUpperCase();

			if (x.equals("K")) {
				double celsius = calculator.convertKtoC(a);
				double fahrenheit = calculator.convertKtoF(a);

				convertedAmountTextArea.append("Celsius   Fahrenheit:\n" + celsius + "\t" + fahrenheit);
			}

			else if (x.equals("F")) {
				double kelvin = calculator.convertFtoK(a);
				double celsius = calculator.convertFtoC(a);

				convertedAmountTextArea.append("Kelvin:\tCelsius:\n" + kelvin + "\t" + celsius);
			}

			else if (x.equals("C")) {
				double kelvin = calculator.convertKtoC(a);
				double fahrenheit = calculator.convertCtoF(a);

				convertedAmountTextArea.append("Kelvin:\tFahrenheit:\n" + kelvin + "\t" + fahrenheit);
			}

			else {
				JOptionPane.showMessageDialog(null, "Please enter C, K, or F in the second box. ", "ERROR",
						JOptionPane.ERROR_MESSAGE);
			}
		}

		catch (Exception error) {
			JOptionPane.showMessageDialog(null, "Please enter a value in the first box. Letters will not be accepted.",
					"ERROR", JOptionPane.ERROR_MESSAGE);
		}
	}

	public void setDefaultCloseOperation(int exitOnClose) {
		// TODO Auto-generated method stub

	}
}