package unit3;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class PasswordForm extends JFrame {

	private static final long serialVersionUID = 1L;
	
	// NOTE: The bounds are written as comments next to each GUI component
	
	// contentPane
	private Container contentPane;
	
	// JLabel and JTextField for user name
	private JLabel userNameJLabel; // bounds 16, 16, 110, 21
	private JTextField userNameJTextField; // bounds 172, 16, 140, 21
	
	// JLabel and JTextField for password
	private JLabel passwordJLabel; // bounds 16, 48, 140, 21
	private JPasswordField passwordJPasswordField; // bounds 172, 48, 140, 21
	
	// JLabel and JTextField for reentering password
	private JLabel reenterPasswordJLabel; // bounds 16, 80, 160, 21
	private JPasswordField reenterPasswordJPasswordField; // bounds 172, 80, 140, 21
	
	// JButton for logging in to the Message Application
	private JButton logInJButton; // bounds 240, 120, 72, 24
	
	// JLabel and JTextArea for messages
	private JLabel messageJLabel; // bounds 16, 136, 180, 21
	private JTextArea messageJTextArea; // bounds 16, 160, 290, 40
	
	// JButtons to save a message, log out and clear all input
	private JButton saveJButton; // bounds 58, 248, 72, 24
	private JButton logOutJButton; // bounds 146, 248, 78, 24
	private JButton clearJButton; // bounds 240, 248, 72, 24
	
	// no-argument constructor

	public PasswordForm() {
		this.createUserInterface();
	}

	// Complete the following methods. All components are added to the contentPane.
	// New methods are labeled and the others were done in previous projects.
	// NOTE: The bounds are written as comments next to each GUI component
	// 1. set up contentPane
	private void setUpContentPane() {
		contentPane = getContentPane();
		contentPane.setLayout(null);
		contentPane.setBackground(Color.WHITE);
	}

	// 2. set up label
	private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height) {
		label = new JLabel(text);
		label.setBounds(x, y, width, height);
		contentPane.add(label);
		return label;
	}

	// 3. set up text field
	private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height) {
		field = new JTextField(text);
		field.setBounds(x, y, width, height);
		field.setHorizontalAlignment(JTextField.RIGHT);
		contentPane.add(field);
		return field;
	}

	// 4. set up password field - This is a new component and method
	private JPasswordField setUpPasswordField(JPasswordField field, String text, int x, int y, int width, int height) {
		field = new JPasswordField(text);
		field.setBounds(x, y, width, height);
		field.setHorizontalAlignment(JTextField.RIGHT);
		contentPane.add(field);
		return field;
	}

	// 5. set up button
	private JButton setUpButton(JButton button, String text, int x, int y, int width, int height) {
		button = new JButton(text);
		button.setBounds(x, y, width, height);
		contentPane.add(button);
		return button;
	}

	// 6. set up text area - This is a new component and method
	private JTextArea setUpJTextArea(JTextArea area, String text, int x, int y, int width, int height) {
		area = new JTextArea(text);
		area.setBounds(x, y, width, height);
		contentPane.add(area);
		return area;
	}

	// 7. set up window - bounds 400, 400, 336, 312
	private void setUpWindow() {
		this.setTitle("Password Form");
		this.setBounds(400, 400, 336, 312);
		this.setVisible(true);
		this.setResizable(false);
	}

	/*
	 * Finally you have to create the action performed methods for all of the
	 * buttons and add the correct
	 * action to the button. The actions are just going to print some text in the
	 * text area.Use the name entered in
	 * the userName field for all messages. For example, if the user types the name
	 * Carol you should include it
	 * in your message. So a message could read "Carol logged in", or Carol
	 * information saved", or "Carol logged out".
	 * The clear button does not have to include the user name and can say
	 * "All cleared".
	 *
	 *
	 * 8. The log in button should print a message that says the user logged in.
	 * 9. The save button should print a message that says that the user information
	 * was saved.
	 * 10. The log out button should print a message that says that the user is
	 * logged out.
	 * 11. The clear button should print a message that says that the user
	 * information was cleared and it should clear all fields.
	 */
	// 12. complete this method to create and position all GUI components
	// NOTE: The bounds are written as comments next to each component
	public void createUserInterface() {
		this.setUpContentPane();
		userNameJLabel = this.setUpLabel(userNameJLabel, "Enter your name:", 16, 16, 110, 21);
		userNameJTextField = this.setUpTextField(userNameJTextField, "", 172, 16, 140, 21);
		
		passwordJLabel = this.setUpLabel(passwordJLabel, "Enter your password:", 16, 48, 140, 21);
		passwordJPasswordField = this.setUpPasswordField(passwordJPasswordField, "", 172, 48, 140, 21);
		
		reenterPasswordJLabel = this.setUpLabel(reenterPasswordJLabel, "Re-enter your password:", 16, 30, 160, 121);
		reenterPasswordJPasswordField = this.setUpPasswordField(reenterPasswordJPasswordField, "", 172, 80, 140, 21);
		
		logInJButton = this.setUpButton(logInJButton, "Log In", 240, 120, 72, 24);
		logInJButton.addActionListener(createLoginActionListener());
		
		messageJLabel = this.setUpLabel(messageJLabel, "Action Preformed:", 16, 136, 180, 21);
		messageJTextArea = this.setUpJTextArea(messageJTextArea, "", 16, 160, 290, 70);
		messageJTextArea.setEditable(false);
		
		saveJButton = this.setUpButton(saveJButton, "Save", 58, 248, 72, 24);
		saveJButton.addActionListener(createSaveActionListener());
		
		logOutJButton = this.setUpButton(logOutJButton, "Log Out", 146, 248, 85, 24);
		logOutJButton.addActionListener(createLogoutActionListener());
		
		clearJButton = this.setUpButton(clearJButton, "Clear", 240, 248, 72, 24);
		clearJButton.addActionListener(createClearActionListener());
		
		this.setUpWindow();
	}

	private ActionListener createLoginActionListener() {
		ActionListener listener = new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				LoginJButtonActionPreformed(event);
			}
		};
		return listener;
	}

	private void LoginJButtonActionPreformed(ActionEvent event) {
		String username = userNameJTextField.getText();
		this.messageJTextArea.append(username + " has logged in\n");
	}

	private ActionListener createSaveActionListener() {
		ActionListener listener = new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				SaveJButtonActionPreformed(event);
			}
		};
		return listener;
	}

	private void SaveJButtonActionPreformed(ActionEvent event) {
		String username = userNameJTextField.getText();
		this.messageJTextArea.append(username + " data was saved\n");
	}

	private ActionListener createLogoutActionListener() {
		ActionListener listener = new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				LogOutJButtonActionPreformed(event);
			}
		};
		return listener;
	}

	private void LogOutJButtonActionPreformed(ActionEvent event) {
		String username = userNameJTextField.getText();
		this.messageJTextArea.append(username + " was logged out\n");
	}

	private ActionListener createClearActionListener() {
		ActionListener listener = new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				clearJButtonActionPerformed(event);
			}
		};
		return listener;
	}

	private void clearJButtonActionPerformed(ActionEvent event) {
		userNameJTextField.setText("");
		passwordJPasswordField.setText("");
		reenterPasswordJPasswordField.setText("");
		
		messageJTextArea.selectAll();
		messageJTextArea.replaceSelection("");
	}

	// 13. Complete the main method
	public static void main(String[] args) {
		PasswordForm app = new PasswordForm();
		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
} // end class Password
