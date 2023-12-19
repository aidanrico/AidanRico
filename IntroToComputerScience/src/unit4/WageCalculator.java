package unit4;

import java.awt.Color;
import java.awt.Container;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.text.DecimalFormat;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;

public class WageCalculator extends JFrame
{
	private static final long serialVersionUID = 1L;

	private Container contentPane;
	private JLabel hourlyWageJLabel, hoursWorkedJLabel, grossWagesJLabel;
	private JTextField hourlyWageJTextField, hoursWorkedJTextField, grossWagesJTextField;
	private JButton calculateJButton;
	DecimalFormat dollars = new DecimalFormat("$0.00");
	private final double MAX_HOURS = 40.0;//constant
	

	public WageCalculator()
	{
		createUserInterface();
	}
	
	private void createUserInterface()
	{
		this.setUpContentPane();
		hourlyWageJLabel = this.setUpLabel(hourlyWageJLabel, "Hourly wage:", 20, 20, 100, 30);
		hoursWorkedJLabel = this.setUpLabel(hoursWorkedJLabel, "Hours worked:", 20, 60, 100, 30);
		grossWagesJLabel = this.setUpLabel(grossWagesJLabel, "Gross wages:", 20, 100, 100, 30);
		
		hourlyWageJTextField = this.setUpTextField(hourlyWageJTextField, "", 130, 20, 100, 30);
		hoursWorkedJTextField = this.setUpTextField(hoursWorkedJTextField, "", 130, 60, 100, 30);
		grossWagesJTextField = this.setUpTextField(grossWagesJTextField, "", 130, 100, 100, 30);
		grossWagesJTextField.setEditable(false);
		
		calculateJButton = this.setUpButton(calculateJButton, "Calculate", 120, 150, 100, 30);
		calculateJButton.addActionListener(this.createCalculateActionListener());
		
	    DocumentListener clearGrossWagesListener = new DocumentListener() {
	        public void changedUpdate(DocumentEvent e) {
	            clearGrossWages();
	        }
	        public void removeUpdate(DocumentEvent e) {
	            clearGrossWages();
	        }
	        public void insertUpdate(DocumentEvent e) {
	            clearGrossWages();
	        }

	        private void clearGrossWages() {
	            grossWagesJTextField.setText("");
	        }
	    };

	    hourlyWageJTextField.getDocument().addDocumentListener(clearGrossWagesListener);
	    hoursWorkedJTextField.getDocument().addDocumentListener(clearGrossWagesListener);
		
		this.setUpWindow();
	}
	
	private void setUpContentPane()
	{
		contentPane = getContentPane();
		contentPane.setLayout(null);
		contentPane.setBackground(Color.DARK_GRAY);
	}
	
	
	private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height)
	{
		label = new JLabel(text);
		label.setBounds(x, y, width, height);
		label.setForeground(Color.WHITE);
		contentPane.add(label);
		return label;
	}
	
	private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height)
	{
		field = new JTextField(text);
		field.setBounds(x, y, width, height);
		field.setHorizontalAlignment(JTextField.RIGHT);
		contentPane.add(field);
		return field;
	}
	
	private JButton setUpButton(JButton button, String text, int x, int y, int width, int height)
	{
		button = new JButton(text);
		button.setBounds(x, y, width, height);
		contentPane.add(button);
		return button;
	}
	
	private void setUpWindow()
	{
		 this.setTitle( "Wage Calculator" );
		 this.setBounds(400,400, 240, 210 );           
		 this.setVisible( true );               
		 this.setResizable(false);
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
			double hourlyWage = Double.parseDouble(hourlyWageJTextField.getText());
			double hoursWorked = Double.parseDouble(hoursWorkedJTextField.getText());
			double grossWages = 0.0;
			
			if(hoursWorked > MAX_HOURS)
			{
				grossWages = hourlyWage * MAX_HOURS + (hoursWorked - MAX_HOURS) * 1.5 * hourlyWage;
			}
			else
			{
				grossWages = hourlyWage * hoursWorked;
			}
			
			grossWagesJTextField.setText(dollars.format(grossWages));
			
			
		}
		catch(Exception error)
		{
			JOptionPane.showMessageDialog(null, "Please enter only numbers in all fields.",
					"ERROR" , JOptionPane.ERROR_MESSAGE);
		}
	}

		
	public static void main(String[] args)
	{
		WageCalculator app = new WageCalculator();
		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	} 
}

