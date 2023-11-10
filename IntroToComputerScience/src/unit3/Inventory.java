package unit3;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Inventory extends JFrame 
{
	private static final long serialVersionUID = 1;
	
	private Container contentPane;
	private JLabel cartonsJLabel, itemsJLabel, totalJLabel;
	private JTextField cartonsJTextField, itemsJTextField, totalJTextField;
	private JButton calculateJButton;
	
	// constructor
	public Inventory()
	{
		this.createUserInterface();
	}
	
	private void createUserInterface()
	{
		this.setUpContentPane();
		
		cartonsJLabel = this.setUpJLabel(cartonsJLabel, "Cartons per shipment:", 10, 10, 200, 40);
		itemsJLabel = this.setUpJLabel(itemsJLabel, "Items per carton:", 10, 60, 200, 40);
		totalJLabel = this.setUpJLabel(totalJLabel, "Total:", 350, 10, 100, 40);
		
		cartonsJTextField = this.setUpJTextField(cartonsJTextField, "0", 160, 10, 50, 40);
		itemsJTextField = this.setUpJTextField(itemsJTextField, "0", 160, 60, 50, 40);
		totalJTextField = this.setUpJTextField(totalJTextField, "", 390, 10, 130, 40);
		totalJTextField.setEditable(false);
		
		calculateJButton = this.setUpJButton(calculateJButton, "Calculate Total", 350, 60, 170, 40);
		calculateJButton.addActionListener(this.createCalculateActionListener());
		
		this.setUpWindow();
	}
	
	private void setUpContentPane()
	{
		contentPane = this.getContentPane();
		contentPane.setLayout(null);
	}
	
	private JLabel setUpJLabel(JLabel label, String text, int x, int y, int width, int height)
	{
		label = new JLabel(text);
		label.setBounds(x, y, width, height);
		contentPane.add(label);
		
		return label;
	}
	
	private JTextField setUpJTextField(JTextField field, String text, int x, int y, int width, int height)
	{
		field = new JTextField(text);
		field.setBounds(x, y, width, height);
		contentPane.add(field);
		
		return field;
	}

	
	private JButton setUpJButton(JButton button, String text, int x, int y, int width, int height)
	{
		button = new JButton(text);
		button.setBounds(x, y, width, height);
		contentPane.add(button);
		
		return button;
	}
	
	private void setUpWindow()
	{
		setVisible(true);
		setResizable(false);
		setTitle("Inventory");
		setBounds(100, 100, 550, 150);
	}
	
	private ActionListener createCalculateActionListener()
	{
		ActionListener listener = new ActionListener()
		{
			public void actionPerformed(ActionEvent event)
				{
					calculateJButtonActionPerformed(event);
				}
		};
		
		return listener;
	}

	private void calculateJButtonActionPerformed(ActionEvent event) 
	{
		try
		{
			int cartons = Integer.parseInt(cartonsJTextField.getText());
			int items = Integer.parseInt(itemsJTextField.getText());
			int product = cartons * items;
			String total = String.valueOf(product);
			
			totalJTextField.setText(total);	
		}
		
		catch(Exception error) 
		{
			JOptionPane.showMessageDialog(null, "Please enter only integers in all fields", "ERROR", JOptionPane.ERROR_MESSAGE);
			
		}
	}
	
	public static void main(String args[])
	{
		Inventory app = new Inventory(); //start of app
		app.setDefaultCloseOperation(EXIT_ON_CLOSE); //closing - shut down
	}
	
}
