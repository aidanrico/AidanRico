package archive;


//This application computes each student's grade average and
//the class average for 5 students. The grades are displayed as numbers, letters, and GPAs
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

public class StudentGradesOriginal extends JFrame 
{
		//content Pane
		private Container contentPane;
		// JPanel for user inputs
		private JPanel inputGradeJPanel;
		
		//course name label
		JLabel courseNameJLabel;
		
		// JLabel and JTextField for student name
		private JLabel studentNameJLabel;
		private JTextField studentNameJTextField;
		
		// JLabel and JTextField for test 1 score
		private JLabel semester1JLabel;
		private JTextField semester1JTextField;
		
		// JLabel and JTextField for test 2 score
		private JLabel semester2JLabel;
		private JTextField semester2JTextField;

		// JButton to calculate student and class average
		private JButton submitGradesJButton;
		
		// ButtonGroup to control numeric and letter JRadioButtons
		private ButtonGroup displayButtonGroup;
		
		// JRadioButtons to choose to display numerically or as letters
		private JRadioButton numericJRadioButton;
		private JRadioButton letterJRadioButton;
		
		// JLabel and JTextArea to display student averages
		private JLabel displayJLabel;
		private JTextArea displayJTextArea;
		
		//JScrollPane to allow scrolling in the text area
		JScrollPane scroll;
		
		// JLabel and JTextField to display the class average
		private JLabel classAverageJLabel;
		private JTextField classAverageJTextField;
		
		//course name and designation
		String courseName = "";
		String designation = "";
		
		
		// initialize number of students to zero
		private int studentCount = 0;
		
		// constants 
		private final int NUMBER_OF_SEMESTERS = 2;
		private final int MAXIMUM_STUDENTS = 5;
		private final int FIRST_SEMESTER = 0;
		private final int SECOND_SEMESTER = 1;
		
		
		// one-dimensional array to store student names
		private String studentNames[] = new String[ MAXIMUM_STUDENTS ];
		
		// two-dimensional array to store student grades
		private int studentGrades[][] = new int[ MAXIMUM_STUDENTS ][ NUMBER_OF_SEMESTERS ];
		
		// DecimalFormat for two digits of precision
		private DecimalFormat twoDigits = new DecimalFormat( "0.00" );
		
		// no-argument constructor
		public StudentGradesOriginal()
		{
		   createUserInterface();
		}

		// create and position GUI components; register event handlers
		private void createUserInterface()
		{
		   //get content pane for attaching GUI components
		   this.setUpContentPane();
		   //set up inputGradeJPanel
		   inputGradeJPanel = this.setUpPanel(inputGradeJPanel, 16, 16, 208, 218);
		   inputGradeJPanel.setBorder(new TitledBorder("Input Grade"));
		   //set up courseNameJLabel
		   courseNameJLabel = this.setUpLabelOnPanel(courseNameJLabel, "Course", 8, 15, 150, 23, inputGradeJPanel);
		   //set up studentNameJLabel
		   studentNameJLabel = this.setUpLabelOnPanel(studentNameJLabel, "Student Name:", 8, 48, 100, 23, inputGradeJPanel);
		   //set up studentNameJTextField
		   studentNameJTextField  = this.setUpTextFieldOnPanel(studentNameJTextField , "", 104, 48, 100, 21, inputGradeJPanel);
		   //set up test1JLabel
		   semester1JLabel = new JLabel();
		   semester1JLabel = this.setUpLabelOnPanel(semester1JLabel, "Semester 1:", 8, 74, 80, 23, inputGradeJPanel);
		   //set up test1JTextField
		   semester1JTextField = this.setUpTextFieldOnPanel(semester1JTextField, "", 104, 74, 100, 21, inputGradeJPanel);
		   //set up test2JLabel
		   semester2JLabel = this.setUpLabelOnPanel(semester2JLabel, "Semester 2:", 8, 98, 80, 23, inputGradeJPanel);
		   //set up test2JTextField
		   semester2JTextField = this.setUpTextFieldOnPanel(semester2JTextField, "", 104, 98, 100, 21, inputGradeJPanel);
		   //set up submitGradesJButton
		   submitGradesJButton = this.setUpButtonOnPanel(submitGradesJButton, "Submit Grades", 72, 182, 120, 24, inputGradeJPanel);
		   submitGradesJButton.addActionListener(this.createButtonActionListener("submit"));
		   //set up numericJRadioButton
		   numericJRadioButton = this.setUpRadioButton(numericJRadioButton,"Numeric", 10, 240,100, 50);
		   numericJRadioButton.setSelected(true);
		   numericJRadioButton.addActionListener(this.createButtonActionListener("numeric"));
		   //set up letterJRadioButton
		   letterJRadioButton = this.setUpRadioButton(letterJRadioButton, "Letter", 100, 240, 100, 50);
		   letterJRadioButton.addActionListener(this.createButtonActionListener("letter"));
		   //set up displayButtonGroup
		   displayButtonGroup = this.setUpButtonGroup(displayButtonGroup, new JRadioButton[]{numericJRadioButton, letterJRadioButton});
		   //set up displayJLabel
		   displayJLabel = this.setUpLabelOnContentPane(displayJLabel, "Student Grades:", 240, 16, 150, 23);
		   //set up displayJTextArea
		   displayJTextArea = this.setUpTextArea(displayJTextArea, "", 240, 48, 402, 184);
		   scroll = this.setUpJScrollPane(scroll, displayJTextArea, 240, 48, 402, 184);
		   //set up classAverageJLabel
		   classAverageJLabel = this.setUpLabelOnContentPane(classAverageJLabel, "Class average:", 490, 244, 96, 23);   
		   //set up classAverageJTextField
		   classAverageJTextField  = this.setUpTextFieldOnContentPane(classAverageJTextField, "", 586, 244, 56, 23);
		   //set properties of application's window
		   showInputDialog();
		  
		
		} // end method createUserInterface
		
		
		
		//set up the content pane
		private void setUpContentPane()
		{
			contentPane = getContentPane();
			contentPane.setLayout(null);
			contentPane.setBackground(new Color(200, 255, 255));
		}
		
		
		//set up a label on content pane
		private JLabel setUpLabelOnContentPane(JLabel label, String text, int x, int y, int width, int height)
		{
			label = new JLabel(text);
			label.setBounds(x, y, width, height);
			label.setHorizontalAlignment(JLabel.CENTER);
			label.setFont(new Font("Arial Black", Font.BOLD, 12));
			contentPane.add(label);
			return label;
		}
	
		//set up a label on content pane
		private JLabel setUpLabelOnPanel(JLabel label, String text, int x, int y, int width, int height, JPanel panel)
		{
			label = new JLabel(text);
			label.setBounds(x, y, width, height);
			label.setFont(new Font("Arial Black", Font.BOLD, 12));
			panel.setBackground(new Color(200, 255, 255));
			panel.add(label);
			return label;
		}
		

	 	//set up panel
	 	private JPanel setUpPanel(JPanel panel, int x, int y, int width, int height)
	 	{
	 		 panel = new JPanel();
	 		 panel.setLayout(null);
	 		 panel.setBounds(x, y, width, height);
	 	     contentPane.add(panel);
	 	     return panel;	
	 	}
		
		
		//set up button
		private JButton setUpButtonOnPanel(JButton button, String text, int x, int y, int width, int height, JPanel panel)
		{
			button = new JButton(text);
			button.setBounds(x, y, width, height);
			button.setFont(new Font("Arial Black", Font.BOLD, 12));
			panel.add(button);
			return button;
		}
		
		//set up radio button
		private JRadioButton setUpRadioButton(JRadioButton button, String text, int x, int y, int width, int height)
		{
			button = new JRadioButton(text);
			button.setBounds(x, y, width, height);
			contentPane.add(button);
			return button;
		}
		
		//set up button group
		private ButtonGroup setUpButtonGroup(ButtonGroup group, JRadioButton[] buttons)
		{
			group = new ButtonGroup();
			for(JRadioButton button : buttons)
				group.add(button);
			
			return group;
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
		
		
	
		
		//set up text field
		private JTextField setUpTextFieldOnPanel(JTextField field, String text, int x, int y, int width, int height, JPanel panel)
		{
			field = new JTextField(text);
			field.setBounds(x, y, width, height);
			field.setFont(new Font("Arial Black", Font.BOLD, 12));
			field.setHorizontalAlignment(JTextField.CENTER);
			panel.add(field);
			return field;
		}

		//set up text field
		private JTextField setUpTextFieldOnContentPane(JTextField field, String text, int x, int y, int width, int height)
		{
			field = new JTextField(text);
			field.setBounds(x, y, width, height);
			field.setFont(new Font("Arial Black", Font.BOLD, 12));
			field.setHorizontalAlignment(JTextField.CENTER);
			field.setEditable(false);
			contentPane.add(field);
			return field;
		}
		

		
		//set up a window
		private void setUpWindow()
		{
			this.setTitle("Student Grades"); 
			this.setBounds(550,200,670, 308);            
			this.setVisible( true );                
			this.setResizable(false);
		}
	
		private void showInputDialog()
		{
			boolean isValid = false;
			do 
			{
				JTextField courseName = new JTextField();
				JTextField designation = new JTextField();
				Object[] message = {
				    
				    "Course Designation (Regular, Honors, AP):", designation,
				    "Course Name:", courseName
				};

				int option = JOptionPane.showConfirmDialog(null, message, "Enter Course & Designation", JOptionPane.OK_CANCEL_OPTION);
				if (option == JOptionPane.OK_OPTION) 
				{
					 this.courseName = courseName.getText();
					 this.designation = designation.getText();
					 this.courseName = this.courseName.trim();
					 this.designation = this.designation.trim();
					 isValid = (!this.courseName.isEmpty() && !this.designation.isEmpty()) &&  
							   (   this.designation.equalsIgnoreCase("Regular") 
							    || this.designation.equalsIgnoreCase("Honors") 
							    || this.designation.equalsIgnoreCase("AP"));
				}
				
			if(isValid)
			{
				courseNameJLabel.setText(this.designation + " " + this.courseName);
				this.setUpWindow();
			}
				
			}while(!isValid);
			
		}
		
		
	
		//Button action uses an if statement to perform the correct action based on which button is pressed
		private ActionListener createButtonActionListener(String action)
		{
			ActionListener listener = new ActionListener()
			{
				public void actionPerformed(ActionEvent event)
				{
					
					
				}
			};
			return listener;
		}

		private void displayErrorMessage(String message, String title)
		{
			JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE);
		}
			
		
		//Tasks
		//1. Write a method that takes in a double as a grade and returns the corresponding letter grade as a String
		//2. Write a method that takes in a double as a grade and returns the corresponding GPA as a String
		//3. Write a method that takes in two double grade values and returns the average of the grade as a double
		//4. Complete the submit grade action that populates and displays the studentNames and studentGrades arrays with the data entered
		//5. Add another radio button to the GUI called GPAJRadioButton that will convert the numeric grade to a GPA
		//6. Write an action performed method that displays the correct information based on the radio button selection
		//7. Write the code to perform error handling and display the error to the user using the display error message method
		//8. Write a method to calculate and display the class average
			
		//Extra Credit
		//Split this one file into a few classes that maintain the app's functionality
		
		
		// calculate and display the student and class average
		private void submitGradesJButtonActionPerformed(ActionEvent event)
		{
		   // get user input
		   String nameOfStudent = studentNameJTextField.getText();
		   int semester1 = Integer.parseInt(semester1JTextField.getText());
		   int semester2 = Integer.parseInt(semester2JTextField.getText());
		  
		   
		   // clear JTextFields for new data
		   studentNameJTextField.setText( "" );
		   semester1JTextField.setText( "" );
		   semester2JTextField.setText( "" );
		
		} // end method submitGradesJButtonActionPerformed
		
		// main method
		public static void main( String[] args ) 
		{
		     StudentGradesOriginal application = new StudentGradesOriginal();
		     application.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		   
		} // end method main

} // end class StudentGrades

