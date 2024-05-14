package unit13;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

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

public class StudentGradesGUI extends JFrame {
    private static final long serialVersionUID = 2896087324998554518L;

    private Container contentPane;
    private JPanel inputGradeJPanel;
    private JLabel courseNameJLabel;
    private JTextField courseNameJTextField;
    private JLabel studentNameJLabel;
    private JTextField studentNameJTextField;
    private JLabel semester1JLabel;
    private JTextField semester1JTextField;
    private JLabel semester2JLabel;
    private JTextField semester2JTextField;
    private JButton submitGradesJButton;
    private ButtonGroup displayButtonGroup;
    private JRadioButton numericJRadioButton;
    private JRadioButton letterJRadioButton;
    private JRadioButton gpaJRadioButton;
    private JLabel displayJLabel;
    private JTextArea displayJTextArea;
    private JScrollPane scroll;
    private JLabel classAverageJLabel;
    private JTextField classAverageJTextField;

    private ArrayList<Student> students;
    private final int MAXIMUM_STUDENTS = 5;

    public StudentGradesGUI() {
        students = new ArrayList<>();
        createUserInterface();
    }

    private void createUserInterface() {
        contentPane = getContentPane();
        contentPane.setLayout(null); 

        courseNameJLabel = new JLabel();
        courseNameJLabel.setBounds(16, 16, 100, 21);
        courseNameJLabel.setText("Course Name:");
        contentPane.add(courseNameJLabel);
        
        courseNameJTextField = new JTextField();
        courseNameJTextField.setBounds(122, 16, 140, 21);
        contentPane.add(courseNameJTextField);

        studentNameJLabel = new JLabel();
        studentNameJLabel.setBounds(16, 56, 100, 21);
        studentNameJLabel.setText("Student Name:");
        contentPane.add(studentNameJLabel);
        
        studentNameJTextField = new JTextField();
        studentNameJTextField.setBounds(122, 56, 140, 21);
        contentPane.add(studentNameJTextField);
        
        semester1JLabel = new JLabel();
        semester1JLabel.setBounds(16, 96, 80, 21);
        semester1JLabel.setText("Semester 1:");
        contentPane.add(semester1JLabel);
        
        semester1JTextField = new JTextField();
        semester1JTextField.setBounds(122, 96, 40, 21);
        contentPane.add(semester1JTextField);
        
        semester2JLabel = new JLabel();
        semester2JLabel.setBounds(16, 136, 80, 21);
        semester2JLabel.setText("Semester 2:");
        contentPane.add(semester2JLabel);
        
        semester2JTextField = new JTextField();
        semester2JTextField.setBounds(122, 136, 40, 21);
        contentPane.add(semester2JTextField);
        
        submitGradesJButton = new JButton();
        submitGradesJButton.setBounds(16, 176, 144, 24);
        submitGradesJButton.setText("Submit Grades");
        contentPane.add(submitGradesJButton);
        submitGradesJButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                submitGradesJButtonActionPerformed(event);
            }
        });
        
        numericJRadioButton = new JRadioButton();
        numericJRadioButton.setBounds(16, 216, 100, 24);
        numericJRadioButton.setText("Numeric");
        numericJRadioButton.setSelected(true);
        contentPane.add(numericJRadioButton);
        
        letterJRadioButton = new JRadioButton();
        letterJRadioButton.setBounds(122, 216, 100, 24);
        letterJRadioButton.setText("Letter");
        contentPane.add(letterJRadioButton);
        
        gpaJRadioButton = new JRadioButton();
        gpaJRadioButton.setBounds(228, 216, 100, 24);
        gpaJRadioButton.setText("GPA");
        contentPane.add(gpaJRadioButton);
        
        displayButtonGroup = new ButtonGroup();
        displayButtonGroup.add(numericJRadioButton);
        displayButtonGroup.add(letterJRadioButton);
        displayButtonGroup.add(gpaJRadioButton);
        
        displayJLabel = new JLabel();
        displayJLabel.setBounds(16, 256, 100, 21);
        displayJLabel.setText("Display:");
        contentPane.add(displayJLabel);
        
        displayJTextArea = new JTextArea();
        displayJTextArea.setEditable(false);
        
        scroll = new JScrollPane(displayJTextArea);
        scroll.setBounds(16, 288, 360, 120);
        contentPane.add(scroll);
        
        classAverageJLabel = new JLabel();
        classAverageJLabel.setBounds(16, 424, 100, 21);
        classAverageJLabel.setText("Class Average:");
        contentPane.add(classAverageJLabel);
        
        classAverageJTextField = new JTextField();
        classAverageJTextField.setBounds(122, 424, 40, 21);
        classAverageJTextField.setEditable(false);
        contentPane.add(classAverageJTextField);
        
        setTitle("Student Grades");
        setSize(400, 500);
        setVisible(true);
    }

    private void submitGradesJButtonActionPerformed(ActionEvent event) {
        try {
            String nameOfStudent = studentNameJTextField.getText();
            double semester1 = Double.parseDouble(semester1JTextField.getText());
            double semester2 = Double.parseDouble(semester2JTextField.getText());
            
            if (students.size() < MAXIMUM_STUDENTS) {
                students.add(new Student(nameOfStudent, semester1, semester2));
            } else {
                displayErrorMessage("Maximum number of students reached", "Input Error");
            }
            
            studentNameJTextField.setText("");
            semester1JTextField.setText("");
            semester2JTextField.setText("");
            
            displayStudentGrades();
            calculateClassAverage();
        } catch (NumberFormatException e) {
            displayErrorMessage("Please enter valid numeric grades", "Input Error");
        }
    }

    private void displayStudentGrades() {
        StringBuilder displayText = new StringBuilder();
        
        for (Student student : students) {
            displayText.append(student.getName()).append(": ");
            double average = student.getAverage();
            
            if (numericJRadioButton.isSelected()) {
                displayText.append(String.format("%.2f", average));
            } else if (letterJRadioButton.isSelected()) {
                displayText.append(student.getLetterGrade());
            } else if (gpaJRadioButton.isSelected()) {
                displayText.append(student.getGPA());
            }
            displayText.append("\n");
        }
        
        displayJTextArea.setText(displayText.toString());
    }

    private void calculateClassAverage() {
        double total = 0;
        for (Student student : students) {
            total += student.getAverage();
        }
        double classAverage = total / students.size();
        classAverageJTextField.setText(String.format("%.2f", classAverage));
    }

    private void displayErrorMessage(String message, String title) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE);
    }
}
