package unit10.FundraiserCalculator;


import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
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

public class FundraiserGUI extends JFrame {
	// content pane
	private Container contentPane;

	// JLabel and JTextField to hold donation
	private JLabel donationJLabel;
	private JTextField donationJTextField;

	// JLabel and JTextField to display amount after expenses
	private JLabel afterExpensesJLabel;
	private JTextField afterExpensesJTextField;

	// JLabel and JTextField to display total amount raised
	private JLabel totalRaisedJLabel;
	private JTextField totalRaisedJTextField;

	// JButton to allow user to enter donation
	private JButton donateJButton;

	FundraiserCalculator calculator = new FundraiserCalculator();

	// no-argument constructor
	public FundraiserGUI() {
		createUserInterface();
	}

	private void createUserInterface() {
		// get content pane for attaching GUI components
		this.setUpContentPane();
		// set up donationJLabel
		donationJLabel = this.setUpLabel(donationJLabel, "Donation:", 16, 16, 80, 20);
		// set up donationJTextField
		donationJTextField = this.setUpTextField(donationJTextField, "", 122, 16, 120, 21);
		donationJTextField.addKeyListener(clearTextFieldListener());
		// set up afterExpensesJLabel
		afterExpensesJLabel = this.setUpLabel(afterExpensesJLabel, "After expenses:", 16, 48, 102, 20);
		// set up afterExpensesJTextField
		afterExpensesJTextField = this.setUpTextField(afterExpensesJTextField, "$0.00", 122, 48, 120, 20);
		afterExpensesJTextField.setEditable(false);
		// set up totalRaisedJLabel
		totalRaisedJLabel = this.setUpLabel(totalRaisedJLabel, "Total raised:", 16, 80, 88, 20);
		// set up totalRaisedJTextField
		totalRaisedJTextField = this.setUpTextField(totalRaisedJTextField, "$0.00", 122, 80, 120, 20);
		totalRaisedJTextField.setEditable(false);
		// set up donateJButton
		donateJButton = this.setUpButton(donateJButton, "Donate", 63, 112, 122, 24);
		donateJButton.addActionListener(createCalculateActionListener());
		// set properties of application's window
		this.setUpWindow();
	} // end method createUserInterface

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
		label.setFont(new Font("Cascadia code", Font.BOLD, 12));
		contentPane.add(label);
		label.setForeground(Color.PINK);
		return label;
	}

	// set up text field
	private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height) {
		field = new JTextField(text);
		field.setBounds(x, y, width, height);
		field.setFont(new Font("Cascadia code", Font.BOLD, 12));
		field.setHorizontalAlignment(JTextField.CENTER);
		contentPane.add(field);
		return field;
	}

	// set up button
	private JButton setUpButton(JButton button, String text, int x, int y, int width, int height) {
		button = new JButton(text);
		button.setBounds(x, y, width, height);
		button.setFont(new Font("Cascadia code", Font.BOLD, 12));
		contentPane.add(button);
		button.setForeground(new Color(61, 73, 102));
		return button;
	}

	// set up a window
	private void setUpWindow() {
		this.setTitle("Fundraiser");
		this.setBounds(400, 400, 263, 174);
		this.setVisible(true);
		this.setResizable(false);
	}
	// Listens to the keyboard and clears field
		private KeyListener clearTextFieldListener() {
			KeyListener listener = new KeyAdapter() {
				public void keyPressed(KeyEvent event) {

					clearTextField(event);
				}
			};
			return listener;
		}

		private void clearTextField(KeyEvent event) {
			afterExpensesJTextField.setText(" ");
		}
		
	// Button Action
	private ActionListener createCalculateActionListener() {
		ActionListener listener = new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				try {
					Double donation = Double.parseDouble(donationJTextField.getText());
					if (donation <= 0) {
						JOptionPane.showMessageDialog(null,
								"If possible, please donate an amount greater than 0. We appreciate your genorosity.",
								"ERROR", JOptionPane.ERROR_MESSAGE);
					} else {

						calculator.donateJButtonActionPerformed(event, donationJTextField, afterExpensesJTextField,
								totalRaisedJTextField);
					}
				} catch (Exception error) {
					JOptionPane.showMessageDialog(null, "Please only enter numbers in the donation field. Thank you.",
							"ERROR", JOptionPane.ERROR_MESSAGE);
				}
			}
		};
		return listener;
	}
} // end class FundraiserGUI
