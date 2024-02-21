package unit6;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.DecimalFormat;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPanel;

/**
 * DentalPayment class that extends JFrame to create a GUI for calculating dental payments.
 */
@SuppressWarnings("unused")
public class DentalPayment extends JFrame {
    private static final long serialVersionUID = -1169874150725753691L;

    private Container contentPane;


    private JLabel dentalPaymentFormJLabel;

    private JLabel patientNameJLabel;
    private JTextField patientNameJTextField;

    private JCheckBox cleaningJCheckBox;
    private JLabel cleaningPriceJLabel;

    private JCheckBox cavityFillingJCheckBox;

	private JLabel cavityFillingPriceJLabel;

    private JCheckBox xRayJCheckBox;
    private JLabel xRayPriceJLabel;

    private JLabel totalJLabel;
    private JTextField totalJTextField;

    private JButton calculateJButton;

    /**
     * Constructor for DentalPayment. It initializes the user interface.
     */
    public DentalPayment() {
        createUserInterface();
    }

    /**
     * Initializes the GUI components and layout.
     */
    private void createUserInterface() {
        setUpContentPane();

        dentalPaymentFormJLabel = setUpJLabel("Dental Payment Form", 70, 0, 235, 28);
        patientNameJLabel = setUpJLabel("Patient Name", 19, 65, 91, 21);
        patientNameJTextField = setUpJTextField("", 132, 65, 117, 21);
        patientNameJTextField.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                clearAllCheckBoxes();
                totalJTextField.setText("");
            }
        });

        cleaningJCheckBox = setUpCheckBox("Cleaning", 16, 112, 122, 24);
        cleaningPriceJLabel = setUpJLabel("$100", 211, 112, 38, 24);
        cavityFillingJCheckBox = setUpCheckBox("Cavity Filling", 16, 159, 122, 24);
        cavityFillingPriceJLabel = setUpJLabel("$300", 211, 158, 38, 24);
        xRayJCheckBox = setUpCheckBox("X-Ray", 16, 206, 122, 24);
        xRayPriceJLabel = setUpJLabel("$500", 211, 206, 38, 24);

        totalJLabel = setUpJLabel("Total", 144, 256, 41, 21);
        totalJTextField = setUpJTextField("", 192, 256, 64, 21);
        totalJTextField.setEditable(false);

        calculateJButton = setUpJButton("Calculate", 155, 296, 94, 24);
        calculateJButton.addActionListener(createCalculateActionListener());

        setUpWindow();
    }

    /**
     * Sets up the content pane with specific properties.
     */
    private void setUpContentPane() {
        contentPane = getContentPane();
        contentPane.setLayout(null);
        contentPane.setBackground(new Color(25, 150, 25));
    }

    /**
     * Creates and sets up a JLabel.
     *
     * @param text   The text for the JLabel.
     * @param x      The x position of the JLabel.
     * @param y      The y position of the JLabel.
     * @param width  The width of the JLabel.
     * @param height The height of the JLabel.
     * @return The created JLabel.
     */
    private JLabel setUpJLabel(String text, int x, int y, int width, int height) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, width, height);
        label.setForeground(Color.BLACK);
        label.setFont(new Font("Century Gothic", Font.PLAIN, 12));
        contentPane.add(label);
        return label;
    }

    /**
     * Creates and sets up a JTextField.
     *
     * @param Text   The initial text for the JTextField.
     * @param x      The x position of the JTextField.
     * @param y      The y position of the JTextField.
     * @param width  The width of the JTextField.
     * @param height The height of the JTextField.
     * @return The created JTextField.
     */
    private JTextField setUpJTextField(String Text, int x, int y, int width, int height) {
        JTextField field = new JTextField(Text);
        field.setBounds(x, y, width, height);
        field.setFont(new Font("Arial Black", Font.PLAIN, 12));
        field.setHorizontalAlignment(JTextField.CENTER);
        contentPane.add(field);
        return field;
    }

    /**
     * Creates and sets up a JCheckBox.
     *
     * @param text   The text for the JCheckBox.
     * @param x      The x position of the JCheckBox.
     * @param y      The y position of the JCheckBox.
     * @param width  The width of the JCheckBox.
     * @param height The height of the JCheckBox.
     * @return The created JCheckBox.
     */
    private JCheckBox setUpCheckBox(String text, int x, int y, int width, int height) {
        JCheckBox checkbox = new JCheckBox(text);
        checkbox.setBounds(x, y, width, height);
        contentPane.add(checkbox);
        checkbox.addActionListener(createCalculateActionListener());
        return checkbox;
    }

    /**
     * Creates and sets up a JButton.
     *
     * @param text   The text for the JButton.
     * @param x      The x position of the JButton.
     * @param y      The y position of the JButton.
     * @param width  The width of the JButton.
     * @param height The height of the JButton.
     * @return The created JButton.
     */
    private JButton setUpJButton(String text, int x, int y, int width, int height) {
        JButton button = new JButton(text);
        button.setForeground(new Color(28, 148, 60));
        button.setFont(new Font("Century Gothic", Font.PLAIN, 12));
        button.setBounds(x, y, width, height);
        contentPane.add(button);
        return button;
    }

    /**
     * Configures the JFrame window properties.
     */
    private void setUpWindow() {
        setTitle("Dental Payment");
        setVisible(true);
        setBounds(100, 100, 272, 364);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Creates an ActionListener for the calculate button.
     *
     * @return An ActionListener that performs the calculation.
     */
    private ActionListener createCalculateActionListener() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                performCalculateAction(event);
            }
        };
    }

    /**
     * Performs the calculation and updates the total when the calculate button is pressed.
     *
     * @param event The ActionEvent from the calculate button.
     */
    private void performCalculateAction(ActionEvent event) {
        try {
            String patientName = patientNameJTextField.getText();
            if (!patientName.isEmpty()) {
                DecimalFormat dollars = new DecimalFormat("$0.00");
                double total = 0.0;
                if (cleaningJCheckBox.isSelected()) total += 100;
                if (cavityFillingJCheckBox.isSelected()) total += 300;
                if (xRayJCheckBox.isSelected()) total += 500;
                totalJTextField.setText(dollars.format(total));
            } else {
                JOptionPane.showMessageDialog(null, "Please enter patient name.", "Error", JOptionPane.ERROR_MESSAGE);
                clearAllCheckBoxes();
            }
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Please make sure all fields are entered correctly.", "Error", JOptionPane.ERROR_MESSAGE);
            clearAllCheckBoxes();
        }
    }

    /**
     * Clears all the checkboxes.
     */
    private void clearAllCheckBoxes() {
        cleaningJCheckBox.setSelected(false);
        cavityFillingJCheckBox.setSelected(false);
        xRayJCheckBox.setSelected(false);
    }

    public static void main(String[] args) {
        new DentalPayment();
    }
}
