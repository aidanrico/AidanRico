package unit2;

import java.awt.Color;

import java.awt.Container;
import java.awt.Font;
import javax.swing.ImageIcon;

import javax.swing.JFrame; // API import (JFrame)
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Welcome extends JFrame {

	private static final long serialVersionUID = -7521403677336243962L;
	private Container contentPane;
	private JPanel pictureJPanel;
	private JLabel pictureJLabel;
	private JLabel textJLabel;

	// constructor - no args (default constructor)
	public Welcome() {
		this.createUserInterface();
	}

	private void createUserInterface() {
		this.setUpContentPane();
		this.setUpWindow();
		this.pictureJPanel = this.setUpJPanel(pictureJPanel, "", 10, 10, 1500, 1900);
		this.textJLabel = this.setUpJLabel(textJLabel, "Welcome to Java", 100, 100, 200, 50);
		this.textJLabel.setFont(new Font("Arial Black", Font.BOLD, 17));
		this.pictureJLabel = this.setUpJLabel(pictureJLabel, "", 50, 0, 1000, 500);
		this.pictureJLabel.setIcon(new ImageIcon("src/unit2/images/java.jpg"));
	}

	private void setUpContentPane() {
		contentPane = this.getContentPane();
		contentPane.setLayout(null);
		contentPane.setBackground(new Color(0, 188, 255));
	}

	private JPanel setUpJPanel(JPanel panel, String text, int x, int y, int height, int width) {
		panel = new JPanel();
		panel.setBounds(x, y, height, width);
		// panel.setBackground(Color.green);
		contentPane.setLayout(null);
		contentPane.add(panel);
		return panel;
	}

	private JLabel setUpJLabel(JLabel label, String text, int x, int y, int height, int width) {
		label = new JLabel();
		label.setBounds(x, y, height, width);
		label.setBackground(Color.red);
		label.setText(text);
		pictureJPanel.add(label);
		return label;

	}

	private void setUpWindow() // setupwindow has to be last
	{
		this.setTitle("Welcome");
		this.setBounds(2560, 1080, 2560, 1080); // x, y, width, height | res of macbook pro screen is 2160x1080 | top
												// left coords of screen is 0,0
		this.setResizable(true);
		this.setVisible(true);
	}

	public static void main(String[] args) {
		Welcome app = new Welcome(); // runs the welcome block (starts the app)
		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // stop the app
	}

}
