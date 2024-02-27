package unit8;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class WageCalculator2 extends JFrame {
    private static final long serialVersionUID = 7211439368398434244L;

	private Container contentPane;

    private JLabel hourlyWageJLabel, hoursWorkedJLabel, grossWagesJLabel;
    private JTextField hourlyWageJTextField, hoursWorkedJTextField, grossWagesJTextField;
    private JButton calculateJButton;

    DecimalFormat dollars = new DecimalFormat("$0.00");

    public WageCalculator2() {
        createUserInterface();
    }

    private void setUpContentPane() {
        contentPane = getContentPane();
        contentPane.setLayout(null);
    }

    private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height) {
        label = new JLabel(text);
        label.setBounds(x, y, width, height);
        contentPane.add(label);
        return label;
    }

    private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height) {
        field = new JTextField(text);
        field.setBounds(x, y, width, height);
        field.setHorizontalAlignment(JTextField.CENTER);
        contentPane.add(field);
        return field;
    }

    private JButton setUpButton(JButton button, String text, int x, int y, int width, int height) {
        button = new JButton(text);
        button.setBounds(x, y, width, height);
        contentPane.add(button);
        return button;
    }

    private void setUpWindow() {
        this.setTitle("Wage Calculator");
        this.setBounds(400, 400, 332, 360);
        this.setVisible(true);
        this.setResizable(false);
    }

    private void createUserInterface() {
        this.setUpContentPane();
        hourlyWageJLabel = this.setUpLabel(hourlyWageJLabel, "Hourly wage:", 20, 20, 100, 30);
        hoursWorkedJLabel = this.setUpLabel(hoursWorkedJLabel, "Hours worked:", 20, 60, 100, 30);
        grossWagesJLabel = this.setUpLabel(grossWagesJLabel, "Gross wages:", 20, 100, 100, 30);
        hourlyWageJTextField = this.setUpTextField(hourlyWageJTextField, "10", 130, 20, 100, 30);
        hoursWorkedJTextField = this.setUpTextField(hoursWorkedJTextField, "40", 130, 60, 100, 30);
        grossWagesJTextField = this.setUpTextField(grossWagesJTextField, "$400", 130, 100, 100, 30);
        grossWagesJTextField.setEditable(false);
        calculateJButton = this.setUpButton(calculateJButton, "Calculate", 120, 150, 100, 30);
        calculateJButton.addActionListener(this.createCalculateActionListener());
        this.setUpWindow();
    }

    private ActionListener createCalculateActionListener() {
        ActionListener listener = new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                calculateJButtonActionPerformed(event);
            }
        };
        return listener;
    }

    private void calculateJButtonActionPerformed(ActionEvent event) {
        try {
            String hourlyWage = hourlyWageJTextField.getText();
            double hourlyWageValue = Double.parseDouble(hourlyWage);

            String hoursWorked = hoursWorkedJTextField.getText();
            double hoursWorkedValue = Double.parseDouble(hoursWorked);

            double grossWages = calculateGrossWage(hoursWorkedValue, hourlyWageValue);
            if (grossWages == 0.0) {
                // error
                JOptionPane.showMessageDialog(null, "An error occurred in calculation", "ERROR",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                grossWagesJTextField.setText(dollars.format(grossWages));
            }
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Invalid input", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }

    public double calculateGrossWage(double hoursWorked, double hourlyWage) {
        if (hourlyWage <= 0 || hoursWorked < 0) {
            // error
            JOptionPane.showMessageDialog(null, "Use only positive values", "ERROR",
                    JOptionPane.ERROR_MESSAGE);
            return 0.0;
        } else if (hourlyWage < 14 || hourlyWage > 2001) {
            JOptionPane.showMessageDialog(null, "This is below the minimum wage $14 or above the max of $2001",
                    "ERROR", JOptionPane.ERROR_MESSAGE);
            return 0.0;
        } else if (hoursWorked <= 40) {
            return hourlyWage * hoursWorked;
        } else {
            double overtime = hoursWorked - 40;
            return 40 * hourlyWage + overtime * 1.5 * hourlyWage;
        }
    }

    public static void main(String[] args) {
        WageCalculator2 app = new WageCalculator2();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
