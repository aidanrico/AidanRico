package unit9.InterestCalculator;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class InterestCalculatorGUI extends JFrame {
	private Container contentPane;

	private JLabel principalJLabel;
	private JTextField principalJTextField;

	private JLabel interestRateJLabel;
	private JTextField interestRateJTextField;

	private JLabel yearsJLabel;
	private JSpinner yearsJSpinner;

	private JLabel yearlyBalanceJLabel;
	private JTextArea yearlyBalanceJTextArea;

	private JScrollPane yearlyBalanceJScrollPane;

	// add toggle button
	private JButton monthlyJButton;
	private JButton calculateJButton;


	public InterestCalculatorGUI() {
		createUserInterface();
	}

	private void createUserInterface() {
		this.setUpContentPane();
		// set up principalJLabel
		principalJLabel = this.setUpLabel(principalJLabel, "Principal:", 16, 16, 65, 24);
		// set up principalJTextField
		principalJTextField = this.setUpTextField(principalJTextField, "", 100, 16, 100, 24);
		principalJTextField.addKeyListener(this.clearTextAreaListener());
		// set up interestRateJLabel
		interestRateJLabel = this.setUpLabel(interestRateJLabel, "Interest (%):", 16, 56, 90, 24);
		// set up interestRateJTextField
		interestRateJTextField = this.setUpTextField(interestRateJTextField, "", 100, 56, 100, 24);
		interestRateJTextField.addKeyListener(this.clearTextAreaListener());
		// set up yearsJLabel
		yearsJLabel = this.setUpLabel(yearsJLabel, "Years:", 16, 96, 48, 24);
		// set up months button
		monthlyJButton = this.setUpButton(calculateJButton, "By month", 216, 100, 95, 23);
		monthlyJButton.addActionListener(this.createMonthsActionListener());
		// set up yearsJSpinner
		yearsJSpinner = this.setUpSpinner(yearsJSpinner, 1, 1, 10, 1, 100, 96, 100, 24);
		// set up yearlyBalanceJLabel
		yearlyBalanceJLabel = this.setUpLabel(yearlyBalanceJLabel, "Account balance:", 56, 130, 160, 24);
		// set up yearlyBalanceJTextArea
		yearlyBalanceJTextArea = this.setUpTextArea(yearlyBalanceJTextArea, "", 16, 180, 300, 92);
		yearlyBalanceJScrollPane = this.setUpJScrollPane(yearlyBalanceJScrollPane, yearlyBalanceJTextArea, 16, 160, 300,
				92);
		// set up calculateJButton
		calculateJButton = this.setUpButton(calculateJButton, "By year", 216, 16, 95, 24);
		calculateJButton.addActionListener(this.createCalculateActionListener());
		this.setUpWindow();

	}

	// set up the content pane
	private void setUpContentPane() {
		contentPane = getContentPane();
		contentPane.setLayout(null);
		contentPane.setBackground(new Color(61, 73, 102));
	}

	// set up a label
	private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height) {
		label = new JLabel(text);
		label.setBounds(x, y, width, height);
		label.setFont(new Font("Arial Black", Font.BOLD, 12));
		label.setForeground(Color.PINK);
		contentPane.add(label);
		return label;
	}

	// set up text field
	private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height) {
		field = new JTextField(text);
		field.setBounds(x, y, width, height);
		field.setFont(new Font("Arial Black", Font.BOLD, 12));
		field.setHorizontalAlignment(JTextField.CENTER);
		field.setForeground(new Color(61, 73, 102));
		contentPane.add(field);
		return field;
	}

	// set up spinner
	private JSpinner setUpSpinner(JSpinner spinner, int start, int min, int max, int increment, int x, int y, int width,
			int height) {
		spinner = new JSpinner(new SpinnerNumberModel(start, min, max, increment));
		spinner.setBounds(x, y, width, height);
		spinner.addChangeListener(this.createSpinnerListener());
		contentPane.add(spinner);
		return spinner;
	}

	// Listens to the keyboard
	private ChangeListener createSpinnerListener() {
		ChangeListener listener = new ChangeListener() {
			public void stateChanged(ChangeEvent event) {
				clearTextArea(event);
			}
		};
		return listener;
	}

	private void clearTextArea(ChangeEvent event) {
		this.yearlyBalanceJTextArea.setText("");
	}

	// set up a text area
	private JTextArea setUpTextArea(JTextArea textArea, String text, int x, int y, int width, int height) {
		textArea = new JTextArea(text);
		textArea.setBounds(x, y, width, height);
		textArea.setEditable(false);
		contentPane.add(textArea);
		return textArea;
	}

	private void setUpWindow() {
		this.setTitle("Interest Calculator");
		this.setBounds(400, 430, 340, 296);
		this.setVisible(true);
		this.setResizable(false);
	}

	// set up a scroll pane
	private JScrollPane setUpJScrollPane(JScrollPane scrollPane, JTextArea area, int x, int y, int width, int height) {
		scrollPane = new JScrollPane(area);
		scrollPane.setBounds(x, y, width, height);
		contentPane.add(scrollPane);
		return scrollPane;
	}

	// set up button
	private JButton setUpButton(JButton button, String text, int x, int y, int width, int height) {
		button = new JButton(text);
		button.setBounds(x, y, width, height);
		button.setFont(new Font("Arial Black", Font.BOLD, 12));
		contentPane.add(button);
		button.setBackground(Color.PINK);
		button.setForeground(new Color(61, 73, 102));
		return button;
	}
	//key listener(clears fields)
		private KeyListener clearTextAreaListener() {
			KeyListener listener = new KeyAdapter() {
				public void keyPressed(KeyEvent event) {

					clearTextArea(event);
				}
			};
			return listener;
		}

		private void clearTextArea(KeyEvent event) {
			yearlyBalanceJTextArea.setText(" ");
		}

	//action for monthly calculation to occur
	private ActionListener createMonthsActionListener() {
		ActionListener listener = new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				monthsJButtonActionPerformed(event);
			}

			private void monthsJButtonActionPerformed(ActionEvent event) {
				try {

					{

						double principal = Double.parseDouble(principalJTextField.getText());
						double rate = Double.parseDouble(interestRateJTextField.getText());

						if (principal <= 0 || rate <= 0) {
							JOptionPane.showMessageDialog(null, "please enter numbers greater than 0. Thank you.",
									"ERROR", JOptionPane.ERROR_MESSAGE);
						} else {
							Integer integerObject = (Integer) yearsJSpinner.getValue();
							int months = integerObject.intValue();

							InterestCalculator calculator = new InterestCalculator();
							String balances = calculator.calculateMonthsBalances(principal, rate, months);

							yearlyBalanceJTextArea.setText("# of Months\tAmount on Deposit");
							yearlyBalanceJTextArea.append(balances);

							yearsJLabel.setText("Months");
						}
					}
				}

				catch (Exception error) {
					JOptionPane.showMessageDialog(null, "Please do not enter letters. Thank you.", "ERROR",
							JOptionPane.ERROR_MESSAGE);

				}

			}
		};
		return listener;
	}

	//button for yearly calculation 
	private ActionListener createCalculateActionListener() {
		ActionListener listener = new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				calculateJButtonActionPerformed(event);
			}
		};
		return listener;
	}

	private void calculateJButtonActionPerformed(ActionEvent event) {

		double principal = Double.parseDouble(principalJTextField.getText());
		double rate = Double.parseDouble(interestRateJTextField.getText());
		if (principal <= 0 || rate <= 0) {
			JOptionPane.showMessageDialog(null, "please enter numbers greater than 0. Thank you.", "ERROR",
					JOptionPane.ERROR_MESSAGE);
		} else {
			Integer integerObject = (Integer) yearsJSpinner.getValue();
			int year = integerObject.intValue();

			InterestCalculator calculator = new InterestCalculator();
			String balances = calculator.calculateBalances(principal, rate, year);

			yearsJLabel.setText("Years");
			yearlyBalanceJTextArea.setText("# of years\tAmount on Deposit");
			yearlyBalanceJTextArea.append(balances);
		}
	} // end method calculateJButtonActionPerformed

	
}