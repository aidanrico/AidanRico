package unit6;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import unit6.DentalPayment;

public class SecurityPanel extends JFrame {
	private Container contentPane;

	private JLabel securityCodeJLabel;
	private JPasswordField securityCodeJPasswordField;

	private JButton oneJButton, twoJButton, threeJButton, fourJButton, fiveJButton, sixJButton, sevenJButton,
			eightJButton, nineJButton, clearJButton, zeroJButton, enterJButton;

	private JLabel accessLogJLabel;
	private JTextArea accessLogJTextArea;
	private JScrollPane accessLogJScrollPane;

	private String accessCode = "";

	public SecurityPanel() {
		createUserInterface();
	}

	private void createUserInterface() {
		this.setUpContentPane();

		securityCodeJLabel = this.setUpLabel(securityCodeJLabel, "Access Code:", 76, 24, 150, 21);

//password field
		securityCodeJPasswordField = this.setUpPasswordField(securityCodeJPasswordField, "", 200, 24, 100, 21);
		securityCodeJPasswordField.setEditable(false);

//keypad buttons
		oneJButton = this.setUpButton(oneJButton, "1", 130, 70, 50, 50);
		oneJButton.addActionListener(this.createSecurityCodeActionListener());

		twoJButton = this.setUpButton(twoJButton, "2", 180, 70, 50, 50);
		twoJButton.addActionListener(this.createSecurityCodeActionListener());

		threeJButton = this.setUpButton(threeJButton, "3", 230, 70, 50, 50);
		threeJButton.addActionListener(this.createSecurityCodeActionListener());

		fourJButton = this.setUpButton(fourJButton, "4", 130, 120, 50, 50);
		fourJButton.addActionListener(this.createSecurityCodeActionListener());

		fiveJButton = this.setUpButton(fiveJButton, "5", 180, 120, 50, 50);
		fiveJButton.addActionListener(this.createSecurityCodeActionListener());

		sixJButton = this.setUpButton(sixJButton, "6", 230, 120, 50, 50);
		sixJButton.addActionListener(this.createSecurityCodeActionListener());

		sevenJButton = this.setUpButton(sevenJButton, "7", 130, 170, 50, 50);
		sevenJButton.addActionListener(this.createSecurityCodeActionListener());

		eightJButton = this.setUpButton(eightJButton, "8", 180, 170, 50, 50);
		eightJButton.addActionListener(this.createSecurityCodeActionListener());

		nineJButton = this.setUpButton(nineJButton, "9", 230, 170, 50, 50);
		nineJButton.addActionListener(this.createSecurityCodeActionListener());

		clearJButton = this.setUpButton(clearJButton, "Clear", 115, 220, 65, 50);
		clearJButton.addActionListener(this.createSecurityCodeActionListener());

		zeroJButton = this.setUpButton(zeroJButton, "0", 180, 220, 50, 50);
		zeroJButton.addActionListener(this.createSecurityCodeActionListener());

		enterJButton = this.setUpButton(enterJButton, "Enter", 230, 220, 65, 50);
		enterJButton.addActionListener(this.createSecurityCodeActionListener());

//Access Log
		accessLogJLabel = this.setUpLabel(accessLogJLabel, "Access Log:", 16, 285, 100, 16);

		accessLogJTextArea = this.setUpTextArea(accessLogJTextArea, "", 16, 309, 375, 95);
		accessLogJTextArea.setEditable(false);

		accessLogJScrollPane = this.setUpJScrollPane(accessLogJScrollPane, accessLogJTextArea, 16, 309, 375, 95);

		this.setUpWindow();
	}

	private void setUpContentPane() {
		contentPane = getContentPane();
		contentPane.setLayout(null);
		contentPane.setBackground(Color.cyan);
	}

	private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height) {
		label = new JLabel(text);
		label.setBounds(x, y, width, height);
		label.setFont(new Font("Arial", Font.BOLD, 12));
		contentPane.add(label);
		return label;
	}

	private JPasswordField setUpPasswordField(JPasswordField field, String text, int x, int y, int width, int height) {
		field = new JPasswordField(text);
		field.setBounds(x, y, width, height);
		contentPane.add(field);
		return field;
	}

	private JButton setUpButton(JButton button, String text, int x, int y, int width, int height) {
		button = new JButton(text);
		button.setBounds(x, y, width, height);
		contentPane.add(button);
		return button;
	}

	private JTextArea setUpTextArea(JTextArea area, String text, int x, int y, int width, int height) {
		area = new JTextArea();
		area.setFont(new Font("Arial Black", Font.BOLD, 12));
		area.setEditable(false);
		return area;
	}

	private JScrollPane setUpJScrollPane(JScrollPane scrollPane, JTextArea area, int x, int y, int width, int height) {
		scrollPane = new JScrollPane(area);
		scrollPane.setBounds(x, y, width, height);
		contentPane.add(scrollPane);
		return scrollPane;
	}

	private void setUpWindow() {
		this.setTitle("Security Panel");
		this.setBounds(400, 100, 422, 464);
		this.setVisible(true);
		this.setResizable(false);
	}

//Button Action

	private ActionListener createSecurityCodeActionListener() {
		ActionListener listener = new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				securityCodeJButtonActionPerformed(event);
			}
		};
		return listener;
	}

	private void securityCodeJButtonActionPerformed(ActionEvent event) {
		JButton b = (JButton) event.getSource();
		String text = b.getText();

		if (text.equals("Clear"))
			clearAccessCode();
		else if (text.equals("Enter"))
			validateAccessCode();
		else
			updateAccessCode(text);

	}

	private void updateAccessCode(String text) {
		accessCode += text;
		this.securityCodeJPasswordField.setText(accessCode);

	}

	private void clearAccessCode() {
		accessCode = "";
		this.securityCodeJPasswordField.setText("");
	}

	private void validateAccessCode() {
		String accessGranted = "Access Granted: ";
		String accessDenied = "Access Denied";
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
		LocalDateTime now = LocalDateTime.now();
		String date = dateFormatter.format(now) + "\n";

		switch (accessCode) {
		case "1020":
			this.accessLogJTextArea.append(accessGranted + "Custodian " + date);
			break;
		case "1766":
			this.accessLogJTextArea.append(accessGranted + "Student " + date);
			break;
		case "2134":
		case "2135":
			this.accessLogJTextArea.append(accessGranted + "Teacher " + date);
			break;
		case "1122":
			this.accessLogJTextArea.append(accessGranted + "Cleaner " + date);
			break;
		case "2011":
		case "3011":
			this.accessLogJTextArea.append(accessGranted + "Administrator " + date);
			break;
		case "4201":
		case "4202":
			this.accessLogJTextArea.append(accessGranted + "Principal " + date);
			break;
		case "5100":
			this.accessLogJTextArea.append(accessGranted + "Head Of School " + date);
			break;
		default:
			this.accessLogJTextArea.append(accessDenied);
		}
	}

	public static void main(String[] args) {
		SecurityPanel app = new SecurityPanel();
		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

}
