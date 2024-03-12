 package unit8.PrimeNumbers;

import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class PrimeNumbersGUI extends JFrame {
    private static final long serialVersionUID = 7597035481198373714L;
    
	private Container contentPane;
    private JLabel limitLabel;
    private JTextField limitTextField;
    private JButton calculateButton;
    private JTextArea textArea;
    private JScrollPane scroll;

    // constructor
    public PrimeNumbersGUI() {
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
        setTitle("Prime numbers");
        setBounds(400, 400, 400, 400);
        setVisible(true);
        setResizable(false);
    }

    private JTextArea setUpJTextArea(JTextArea area) {
        area = new JTextArea();
        area.setFont(new Font("Arial Black", Font.BOLD, 14));
        area.setEditable(false);
        return area;
    }

    private JScrollPane setUpJScrollPane(JScrollPane scrollPane, JTextArea area, int x, int y, int width, int height) {
        scrollPane = new JScrollPane(area);
        scrollPane.setBounds(x, y, width, height);
        contentPane.add(scrollPane);
        return scrollPane;
    }

    // user interface
    private void createUserInterface() {
        setUpContentPane();
        limitLabel = setUpLabel(limitLabel, "Upper Limit:", 80, 20, 200, 50);

        limitTextField = setUpTextField(limitTextField, "", 220, 20, 150, 50);
        limitTextField.addActionListener(createCalculateActionListener());

        calculateButton = setUpButton(calculateButton, "Calculate", 100, 80, 200, 50);
        calculateButton.addActionListener(createCalculateActionListener());

        textArea = setUpJTextArea(textArea);
        scroll = setUpJScrollPane(scroll, textArea, 10, 140, 380, 210);

        setUpWindow();
    }

    private void calculateActionPerformed(ActionEvent event) {
        textArea.setText("");

        try {
            int a = Integer.parseInt(limitTextField.getText());
            PrimeNumbersCalculator calculator = new PrimeNumbersCalculator();

            if (calculator.isPrime(a)) {
                textArea.append("Number is prime\n");
            } else {
                textArea.append("Number is not prime\n" + calculator.findPrimeNumbers(a));
            }
        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(null, "Please enter an upper limit. Thank you.", "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // listener
    private ActionListener createCalculateActionListener() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                calculateActionPerformed(event);
            }
        };
    }
}
