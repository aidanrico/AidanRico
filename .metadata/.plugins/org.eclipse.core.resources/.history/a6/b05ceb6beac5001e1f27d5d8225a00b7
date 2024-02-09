package unit5;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.text.DecimalFormat;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class MortgageCalculator extends JFrame {
    private static final long serialVersionUID = 4847030615581096843L;

    private Container contentPane;
    private JLabel loanAmountLabel, interestLabel, periodLabel, monthlyPaymentLabel;
    private JTextField loanAmountTextField, interestTextField, periodTextField, monthlyPaymentTextField;
    private JButton calculateButton;
    private JTextArea textArea;
    private JScrollPane scroll;

    public MortgageCalculator() {
        createUserInterface();
    }

    private void createUserInterface() {
        setUpContentPane();
        loanAmountLabel = setUpLabel(loanAmountLabel, "Loan Amount", 130, 50, 200, 50);
        interestLabel = setUpLabel(interestLabel, "Interest(%)", 140, 150, 200, 50);
        periodLabel = setUpLabel(periodLabel, "Years", 190, 250, 200, 50);
        monthlyPaymentLabel = setUpLabel(monthlyPaymentLabel, "Monthly Payment", 100, 350, 200, 50);

        loanAmountTextField = setUpTextField(loanAmountTextField, "", 250, 50, 200, 50);
        loanAmountTextField.addKeyListener(createTextFieldListener());

        interestTextField = setUpTextField(interestTextField, "", 250, 150, 200, 50);
        interestTextField.addKeyListener(createTextFieldListener());

        periodTextField = setUpTextField(periodTextField, "", 250, 250, 200, 50);
        periodTextField.addKeyListener(createTextFieldListener());

        monthlyPaymentTextField = setUpTextField(monthlyPaymentTextField, "", 250, 350, 200, 50);
        monthlyPaymentTextField.setEditable(false);

        calculateButton = setUpButton(calculateButton, "Calculate", 300, 420, 100, 50);
        calculateButton.addActionListener(createCalculateActionListener());

        textArea = setUpJTextArea(textArea);
        scroll = setUpJScrollPane(scroll, textArea, 10, 500, 680, 370);

        setUpWindow();
    }

    private void setUpContentPane() {
        contentPane = getContentPane();
        contentPane.setLayout(null);
        contentPane.setBackground(new Color(90, 200, 120));
    }

    private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height) {
        label = new JLabel(text);
        label.setBounds(x, y, width, height);
        label.setFont(new Font("Arial Black", Font.BOLD, 14));
        contentPane.add(label);
        return label;
    }

    private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height) {
        field = new JTextField(text);
        field.setBounds(x, y, width, height);
        field.setFont(new Font("Arial Black", Font.BOLD, 14));
        field.setHorizontalAlignment(JTextField.CENTER);
        contentPane.add(field);
        return field;
    }

    private JButton setUpButton(JButton button, String text, int x, int y, int width, int height) {
        button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setFont(new Font("Arial Black", Font.BOLD, 14));
        contentPane.add(button);
        return button;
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

    private void setUpWindow() {
        this.setTitle("Mortgage Calculator");
        this.setBounds(400, 400, 700, 900);
        this.setVisible(true);
        this.setResizable(false);
    }

    private double calculateMonthlyPayment(double loan, double rate, double years) {
        double monthlyRate = rate / 1200;
        double numerator = loan * monthlyRate * Math.pow(1 + monthlyRate, years * 12);
        double denominator = Math.pow(1 + monthlyRate, years * 12) - 1;

        return numerator / denominator;
    }

    private void amortize(double loan, double startingLoan, double years, double rate) {
        DecimalFormat dollars = new DecimalFormat("$0.00");
        double monthlyRate = rate / 1200;
        double monthlyPayment = this.calculateMonthlyPayment(loan, rate, years);

        monthlyPaymentTextField.setText(dollars.format(monthlyPayment));
        textArea.setText("Month\tPayment\tPrincipal\tInterest\tBalance\n");

        for (int i = 1; i <= years * 12; i++) {
            double interest = loan * monthlyRate;
            double principal = monthlyPayment - interest;
            loan -= principal;
            textArea.append(i + "\t" + dollars.format(monthlyPayment) + "\t"
                    + dollars.format(principal) + "\t"
                    + dollars.format(interest) + "\t"
                    + dollars.format(Math.abs(loan)) + "\n");
        }
        textArea.append("\nSUMMARY\nOriginal Loan Amount = " + dollars.format(startingLoan)
                + "\nTotal Payments = " + dollars.format(monthlyPayment * 12 * years)
                + "\nTotal Interest = " + dollars.format(monthlyPayment * 12 * years - startingLoan));
    }

    private ActionListener createCalculateActionListener() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                calculateJButtonActionPerformed(event);
            }
        };
    }

    private void calculateJButtonActionPerformed(ActionEvent event) {
        try {
            double loan = Double.parseDouble(loanAmountTextField.getText());
            double startingLoan = loan;
            double rate = Double.parseDouble(interestTextField.getText());
            double years = Double.parseDouble(periodTextField.getText());
            amortize(loan, startingLoan, years, rate);
        } catch (Exception error) {
            this.displayErrorMessage("Please enter ONLY accurate values.", "ERROR");
        }
    }

    private KeyListener createTextFieldListener() {
        return new KeyAdapter() {
            public void keyPressed(KeyEvent event) {
                clearMonthlyPaymentAndTextAreaField(event);
            }
        };
    }

    private void clearMonthlyPaymentAndTextAreaField(KeyEvent event) {
        monthlyPaymentTextField.setText("");
        textArea.setText("");
    }

    private void displayErrorMessage(String message, String title) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        MortgageCalculator app = new MortgageCalculator();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}