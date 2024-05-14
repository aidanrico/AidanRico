package archive;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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

public class StudentGradesUpdated extends JFrame 
{
    private static final long serialVersionUID = 9042982575245916934L;
    
    // content Pane
    private Container contentPane;
    // JPanel for user inputs
    private JPanel inputGradeJPanel;
    
    // course name label and text field
    private JLabel courseNameJLabel;
    private JTextField courseNameJTextField;
    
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
    
    // ButtonGroup to control numeric, letter, and GPA JRadioButtons
    private ButtonGroup displayButtonGroup;
    
    // JRadioButtons to choose to display numerically, as letters, or as GPA
    private JRadioButton numericJRadioButton;
    private JRadioButton letterJRadioButton;
    private JRadioButton gpaJRadioButton;
    
    // JLabel and JTextArea to display student averages
    private JLabel displayJLabel;
    private JTextArea displayJTextArea;
    
    // JScrollPane to allow scrolling in the text area
    private JScrollPane scroll;
    
    // JLabel and JTextField to display the class average
    private JLabel classAverageJLabel;
    private JTextField classAverageJTextField;
    
    // course name and designation
    private String courseName = "";
    private String designation = "";
    
    // initialize number of students to zero
    private int studentCount = 0;
    
    // constants 
    private final int NUMBER_OF_SEMESTERS = 2;
    private final int MAXIMUM_STUDENTS = 5;
    private final int FIRST_GRADE = 0;
    private final int SECOND_GRADE = 1;
    
    // array of students' names
    private String[] studentNames = new String[MAXIMUM_STUDENTS];
    
    // array of students' grades
    private double[][] studentGrades = new double[MAXIMUM_STUDENTS][NUMBER_OF_SEMESTERS];
    
    // initialize total of all student averages to zero
    private double totalAverage = 0.0;
    
    // constructor
    public StudentGradesUpdated() {
        createUserInterface();
    }
    
    // create and position GUI components; register event handlers
    private void createUserInterface() {
        // get content pane for attaching GUI components
        contentPane = getContentPane();
        contentPane.setLayout(null); 

        // set up courseNameJLabel
        courseNameJLabel = new JLabel();
        courseNameJLabel.setBounds(16, 16, 100, 21);
        courseNameJLabel.setText("Course Name:");
        contentPane.add(courseNameJLabel);
        
        // set up courseNameJTextField
        courseNameJTextField = new JTextField();
        courseNameJTextField.setBounds(122, 16, 140, 21);
        contentPane.add(courseNameJTextField);

        // set up studentNameJLabel
        studentNameJLabel = new JLabel();
        studentNameJLabel.setBounds(16, 56, 100, 21);
        studentNameJLabel.setText("Student Name:");
        contentPane.add(studentNameJLabel);
        
        // set up studentNameJTextField
        studentNameJTextField = new JTextField();
        studentNameJTextField.setBounds(122, 56, 140, 21);
        contentPane.add(studentNameJTextField);
        
        // set up semester1JLabel
        semester1JLabel = new JLabel();
        semester1JLabel.setBounds(16, 96, 80, 21);
        semester1JLabel.setText("Semester 1:");
        contentPane.add(semester1JLabel);
        
        // set up semester1JTextField
        semester1JTextField = new JTextField();
        semester1JTextField.setBounds(122, 96, 40, 21);
        contentPane.add(semester1JTextField);
        
        // set up semester2JLabel
        semester2JLabel = new JLabel();
        semester2JLabel.setBounds(16, 136, 80, 21);
        semester2JLabel.setText("Semester 2:");
        contentPane.add(semester2JLabel);
        
        // set up semester2JTextField
        semester2JTextField = new JTextField();
        semester2JTextField.setBounds(122, 136, 40, 21);
        contentPane.add(semester2JTextField);
        
        // set up submitGradesJButton
        submitGradesJButton = new JButton();
        submitGradesJButton.setBounds(16, 176, 144, 24);
        submitGradesJButton.setText("Submit Grades");
        contentPane.add(submitGradesJButton);
        submitGradesJButton.addActionListener(
            new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                    submitGradesJButtonActionPerformed(event);
                }
            }
        );
        
        // set up numericJRadioButton
        numericJRadioButton = new JRadioButton();
        numericJRadioButton.setBounds(16, 216, 100, 24);
        numericJRadioButton.setText("Numeric");
        numericJRadioButton.setSelected(true);
        contentPane.add(numericJRadioButton);
        
        // set up letterJRadioButton
        letterJRadioButton = new JRadioButton();
        letterJRadioButton.setBounds(122, 216, 100, 24);
        letterJRadioButton.setText("Letter");
        contentPane.add(letterJRadioButton);
        
        // set up gpaJRadioButton
        gpaJRadioButton = new JRadioButton();
        gpaJRadioButton.setBounds(228, 216, 100, 24);
        gpaJRadioButton.setText("GPA");
        contentPane.add(gpaJRadioButton);
        
        // set up displayButtonGroup
        displayButtonGroup = new ButtonGroup();
        displayButtonGroup.add(numericJRadioButton);
        displayButtonGroup.add(letterJRadioButton);
        displayButtonGroup.add(gpaJRadioButton);
        
        // set up displayJLabel
        displayJLabel = new JLabel();
        displayJLabel.setBounds(16, 256, 100, 21);
        displayJLabel.setText("Display:");
        contentPane.add(displayJLabel);
        
        // set up displayJTextArea
        displayJTextArea = new JTextArea();
        displayJTextArea.setEditable(false);
        
        // set up scroll
        scroll = new JScrollPane(displayJTextArea);
        scroll.setBounds(16, 288, 360, 120);
        contentPane.add(scroll);
        
        // set up classAverageJLabel
        classAverageJLabel = new JLabel();
        classAverageJLabel.setBounds(16, 424, 100, 21);
        classAverageJLabel.setText("Class Average:");
        contentPane.add(classAverageJLabel);
        
        // set up classAverageJTextField
        classAverageJTextField = new JTextField();
        classAverageJTextField.setBounds(122, 424, 50, 21);
        classAverageJTextField.setEditable(false);
        contentPane.add(classAverageJTextField);
        
        // set properties of application's window
        setTitle("Student Grades");
        setSize(400, 500);
        setVisible(true);        
    }
    
    // convert numeric grade to letter grade
    private String getLetterGrade(double grade) {
        if (grade >= 90) {
            return "A";
        } else if (grade >= 80) {
            return "B";
        } else if (grade >= 70) {
            return "C";
        } else if (grade >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
    
    // convert numeric grade to GPA
    private String getGPA(double grade) {
        if (grade >= 90) {
            return "4.0";
        } else if (grade >= 80) {
            return "3.0";
        } else if (grade >= 70) {
            return "2.0";
        } else if (grade >= 60) {
            return "1.0";
        } else {
            return "0.0";
        }
    }
    
    // calculate the average of two grades
    private double getAverage(double grade1, double grade2) {
        return (grade1 + grade2) / 2;
    }
    
    // calculate and display the class average
    private void calculateClassAverage() {
        double total = 0;
        for (int i = 0; i < studentCount; i++) {
            total += getAverage(studentGrades[i][FIRST_GRADE], studentGrades[i][SECOND_GRADE]);
        }
        double classAverage = total / studentCount;
        classAverageJTextField.setText(String.format("%.2f", classAverage));
    }
    
    // display an error message
    private void displayErrorMessage(String message, String title) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE);
    }
    
    // perform tasks when submitGradesJButton is clicked
    private void submitGradesJButtonActionPerformed(ActionEvent event) {
        try {
            // get user input
            String nameOfStudent = studentNameJTextField.getText();
            double semester1 = Double.parseDouble(semester1JTextField.getText());
            double semester2 = Double.parseDouble(semester2JTextField.getText());
            
            if (studentCount < MAXIMUM_STUDENTS) {
                studentNames[studentCount] = nameOfStudent;
                studentGrades[studentCount][FIRST_GRADE] = semester1;
                studentGrades[studentCount][SECOND_GRADE] = semester2;
                studentCount++;
            } else {
                displayErrorMessage("Maximum number of students reached", "Input Error");
            }
            
            // clear JTextFields for new data
            studentNameJTextField.setText("");
            semester1JTextField.setText("");
            semester2JTextField.setText("");
            
            // display student grades
            displayStudentGrades();
            
            // calculate class average
            calculateClassAverage();
        } catch (NumberFormatException e) {
            displayErrorMessage("Please enter valid numeric grades", "Input Error");
        }
    }
    
    // display student grades based on selected radio button
    private void displayStudentGrades() {
        StringBuilder displayText = new StringBuilder();
        
        for (int i = 0; i < studentCount; i++) {
            displayText.append(studentNames[i]).append(": ");
            double average = getAverage(studentGrades[i][FIRST_GRADE], studentGrades[i][SECOND_GRADE]);
            
            if (numericJRadioButton.isSelected()) {
                displayText.append(String.format("%.2f", average));
            } else if (letterJRadioButton.isSelected()) {
                displayText.append(getLetterGrade(average));
            } else if (gpaJRadioButton.isSelected()) {
                displayText.append(getGPA(average));
            }
            displayText.append("\n");
        }
        
        displayJTextArea.setText(displayText.toString());
    }
    
    // main method
    public static void main(String[] args) {
        StudentGradesUpdated application = new StudentGradesUpdated();
        application.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
