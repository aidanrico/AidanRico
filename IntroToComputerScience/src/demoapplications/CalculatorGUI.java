package demoapplications;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;

public class CalculatorGUI extends JFrame implements ActionListener {
    private static final long serialVersionUID = -8431245904084769420L;
	// Create components
    private JTextField inputScreen;
    private JButton[] numberButtons = new JButton[10];
    private JButton[] functionButtons = new JButton[4];
    private JButton addButton, subButton, mulButton, divButton;
    private JButton equalButton, clearButton;
    private JPanel panel;

    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public CalculatorGUI() {
        // Frame settings
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(420, 550);
        this.setLayout(null);

        // Screen and buttons setup
        inputScreen = new JTextField();
        inputScreen.setBounds(50, 25, 300, 50);
        inputScreen.setEditable(false);

        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        equalButton = new JButton("=");
        clearButton = new JButton("C");

        functionButtons[0] = addButton;
        functionButtons[1] = subButton;
        functionButtons[2] = mulButton;
        functionButtons[3] = divButton;

        for (int i = 0; i < 4; i++) {
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFocusable(false);
        }

        equalButton.addActionListener(this);
        clearButton.addActionListener(this);

        panel = new JPanel();
        panel.setBounds(50, 100, 300, 300);
        panel.setLayout(new GridLayout(4, 4, 10, 10));

        // Add number buttons to panel
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFocusable(false);
        }

        // Add buttons to panel
        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(addButton);
        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subButton);
        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mulButton);
        panel.add(clearButton);
        panel.add(numberButtons[0]);
        panel.add(equalButton);
        panel.add(divButton);

        // Adding components to frame
        this.add(inputScreen);
        this.add(panel);
        this.setVisible(true);
        
        setupKeyBindings();
    }

    private void setupKeyBindings() {
        InputMap im = inputScreen.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = inputScreen.getActionMap();

        // Numbers 0-9
        for (int i = 0; i < 10; i++) {
            int keyStroke = KeyEvent.VK_0 + i;
            // Create a final variable for use in the AbstractAction
            final int number = i;
            im.put(KeyStroke.getKeyStroke(keyStroke, 0), "Number" + number);
            am.put("Number" + number, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    inputScreen.setText(inputScreen.getText().concat(String.valueOf(number)));
                }
            });
        }

        // Operations
        Object[][] operations = {
            {'+', addButton}, {'-', subButton}, {'*', mulButton}, {'/', divButton},
            {'=', equalButton}, {'C', clearButton}
        };

        for (Object[] operation : operations) {
            char opKey = (char) operation[0];
            JButton button = (JButton) operation[1];
            im.put(KeyStroke.getKeyStroke(opKey), "Operation" + opKey);
            am.put("Operation" + opKey, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    button.doClick();
                }
            });
        }

        // Enter key as equal
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "Enter");
        am.put("Enter", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                equalButton.doClick();
            }
        });

        // Clear with 'C'
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_C, 0), "Clear");
        am.put("Clear", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearButton.doClick();
            }
        });
    }

    
    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                inputScreen.setText(inputScreen.getText().concat(String.valueOf(i)));
            }
        }

        if (e.getSource() == addButton) {
            num1 = Double.parseDouble(inputScreen.getText());
            operator = '+';
            inputScreen.setText("");
        }

        if (e.getSource() == subButton) {
            num1 = Double.parseDouble(inputScreen.getText());
            operator = '-';
            inputScreen.setText("");
        }

        if (e.getSource() == mulButton) {
            num1 = Double.parseDouble(inputScreen.getText());
            operator = '*';
            inputScreen.setText("");
        }

        if (e.getSource() == divButton) {
            num1 = Double.parseDouble(inputScreen.getText());
            operator = '/';
            inputScreen.setText("");
        }

        if (e.getSource() == equalButton) {
            num2 = Double.parseDouble(inputScreen.getText());

            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    result = num1 / num2;
                    break;
            }
            inputScreen.setText(String.valueOf(result));
            num1 = result;
        }

        if (e.getSource() == clearButton) {
            inputScreen.setText("");
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}
