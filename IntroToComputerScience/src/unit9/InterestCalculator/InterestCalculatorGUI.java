package unit9.InterestCalculator;

//Calculate the total value of an investment.
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;


public class InterestCalculatorGUI extends JFrame {
	    private static final long serialVersionUID = 9047789328646840808L;

		//contentPane
		private Container contentPane;
		
		// JLabel and JTextField for principal invested
		private JLabel principalJLabel;
		private JTextField principalJTextField;
		
		// JLabel and JTextField for interest rate
		private JLabel interestRateJLabel;
		private JTextField interestRateJTextField;
		
		// JLabel and JTextField for the number of years
		private JLabel yearsJLabel;
		private JSpinner yearsJSpinner;
		
		// JLabel and JTextArea display amount on deposit at
		// the end of each year up to number of years entered
		private JLabel yearlyBalanceJLabel;
		private JTextArea yearlyBalanceJTextArea;
		
		// JScrollPane adds scroll bars to JTextArea for lengthy output
		private JScrollPane yearlyBalanceJScrollPane;
		
		// JButton calculates amount on deposit at the
		// end of each year up to number of years entered
		private JButton calculateJButton;
		
		// no-argument constructor
		public InterestCalculatorGUI()
		{
		   createUserInterface();
		}

		// create and position GUI components; register event handlers
		private void createUserInterface()
		{
		   //get content pane for attaching GUI components
		   this.setUpContentPane();
		   //set up principalJLabel
		   principalJLabel = this.setUpLabel(principalJLabel, "Principal:", 16, 16, 65, 24);
		   //set up principalJTextField
		   principalJTextField = this.setUpTextField(principalJTextField, "", 100, 16, 100, 24);
		   //set up interestRateJLabel
		   interestRateJLabel = this.setUpLabel(interestRateJLabel, "Interest (%):", 16, 56, 90, 24);
		   //set up interestRateJTextField
		   interestRateJTextField = this.setUpTextField(interestRateJTextField, "", 100, 56, 100, 24);
		   //set up yearsJLabel
		   yearsJLabel = this.setUpLabel(yearsJLabel, "Years:", 16, 96, 48, 24);
		   //set up yearsJSpinner
		   yearsJSpinner = this.setUpSpinner(yearsJSpinner, 1, 1, 10, 1, 100, 96, 100, 24);
		   //set up yearlyBalanceJLabel
		   yearlyBalanceJLabel = this.setUpLabel(yearlyBalanceJLabel,"Yearly account balance:", 16, 136, 160, 24);
		   //set up yearlyBalanceJTextArea
		   yearlyBalanceJTextArea = this.setUpTextArea(yearlyBalanceJTextArea, "", 16, 160, 300, 92);
		   //set up yearlyBalanceJScrollPane
		   yearlyBalanceJScrollPane = this.setUpJScrollPane(yearlyBalanceJScrollPane, 
				   											yearlyBalanceJTextArea,16, 160, 300, 92);
		   // set up calculateJButton
		   calculateJButton = this.setUpButton(calculateJButton, "Calculate", 216, 16, 100, 24);
		   calculateJButton.addActionListener(this.createCalculateActionListener());
		    //set properties of application's window
		    this.setUpWindow();
		
		} // end method createUserInterface

		
		
		
		//set up the content pane
		private void setUpContentPane()
		{
			contentPane = getContentPane();
			contentPane.setLayout(null);
			contentPane.setBackground(new Color(255, 255, 255));
		}
		
		
		//set up a label
		private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height)
		{
			label = new JLabel(text);
			label.setBounds(x, y, width, height);
			label.setFont(new Font("Arial Black", Font.BOLD, 12));
			contentPane.add(label);
			return label;
		}
		
		//set up text field
		private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height)
		{
			field = new JTextField(text);
			field.setBounds(x, y, width, height);
			field.setFont(new Font("Arial Black", Font.BOLD, 12));
			field.setHorizontalAlignment(JTextField.CENTER);
			contentPane.add(field);
			return field;
		}
		
		//set up spinner
		private JSpinner setUpSpinner(JSpinner spinner, int start, int min, int max, int increment,
									  int x, int y, int width, int height)
		{
			spinner = new JSpinner( new SpinnerNumberModel( start, min, max, increment ));
			spinner.setBounds(x, y, width, height );
			spinner.addChangeListener(this.createSpinnerListener());
			contentPane.add( spinner );
			return spinner;
		}
		
		//Listens to the keyboard
		private ChangeListener createSpinnerListener()
		{
			ChangeListener listener = new ChangeListener()
			{
					public void stateChanged(ChangeEvent event) 
					{
						clearTextArea(event);
					}
			};
			return listener;
		}
		
		private void clearTextArea(ChangeEvent event)
		{
			this.yearlyBalanceJTextArea.setText("");
		}
		
		
		//set up a text area
		private JTextArea setUpTextArea(JTextArea textArea, String text, int x, int y, int width, int height)
		{
			textArea = new JTextArea(text);
			textArea.setBounds(x, y, width, height);
			textArea.setEditable(false);
			contentPane.add(textArea);
			return textArea;
		}
		
				
		//set up a scroll pane
		private JScrollPane setUpJScrollPane(JScrollPane scrollPane, JTextArea area, int x, int y, int width, int height)
		{
			scrollPane = new JScrollPane(area);
			scrollPane.setBounds(x, y, width, height);
			contentPane.add(scrollPane);
			return scrollPane;		
		}
		
		//set up button
		private JButton setUpButton(JButton button, String text, int x, int y, int width, int height)
		{
			button = new JButton(text);
			button.setBounds(x, y, width, height);
			button.setFont(new Font("Arial Black", Font.BOLD, 12));
			contentPane.add(button);
			return button;
		}
		
		@SuppressWarnings("unused")
		private void displayErrorMessage(String message, String title)
		{
			JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE);
		}
		
		
		//Button Action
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
		
		//set up a window
		private void setUpWindow()
		{
			this.setTitle("Interest Calculator"); 
			this.setBounds(400,400,340, 296);            
			this.setVisible( true );                
			this.setResizable(false);
		}
		
		
		//calculate and display amounts
		private void calculateJButtonActionPerformed(ActionEvent event)
		{
		   // declare variables to store user input
		   double principal = Double.parseDouble( principalJTextField.getText());
		   double rate = Double.parseDouble( interestRateJTextField.getText());
		
		   Integer integerObject = (Integer) yearsJSpinner.getValue();
		   int year = integerObject.intValue();
		   
		   InterestCalculator calculator = new InterestCalculator();
		   String balances = calculator.calculateBalances(principal, rate, year);
		
		   yearlyBalanceJTextArea.setText( "Year\tAmount on Deposit" );
		   yearlyBalanceJTextArea.append(balances);
		} // end method calculateJButtonActionPerformed

	
} // end class InterestCalculator

