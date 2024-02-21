package unit5;
import java.awt.Color;

import java.awt.Container;
import java.awt.Font;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

@SuppressWarnings("unused")
public class TableOfPowers extends JFrame {
    private static final long serialVersionUID = 1L;
	private Container contentPane;
    private JLabel upperLimitLabel;
    private JTextField upperLimitTextField;
    private JButton calculateButton;
    private JTextArea textArea;
    private JScrollPane scroll;

    public TableOfPowers() {
        createUserInterface();
    }

    private void createUserInterface() {
        setUpContentPane();

        upperLimitLabel = setUpLabel(upperLimitLabel, "Upper Limit:", 15, 20, 100, 25);

        upperLimitTextField = setUpTextField(upperLimitTextField, "", 115, 20, 100, 25);
        upperLimitTextField.addKeyListener(createClearFieldKeyListener());
        
        calculateButton = setUpButton(calculateButton, "Calculate", 230, 20, 150, 25);
        calculateButton.addActionListener(createCalculateActionListener());

        textArea = setUpJTextArea(textArea);
        
        scroll = setUpJScrollPane(scroll, textArea, 15, 60, 370, 120);

        setUpWindow();
    }

    private void setUpContentPane() {
        contentPane = getContentPane();
        contentPane.setLayout(null);
        contentPane.setBackground(Color.PINK);
    }

    private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height) {
        label = new JLabel(text);
        label.setBounds(x, y, width, height);
        label.setFont(new Font("Handwriting - Dakota", Font.BOLD, 14));
        contentPane.add(label);
        return label;
    }

    private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height) {
        field = new JTextField(text);
        field.setBounds(x, y, width, height);
        field.setFont(new Font("Handwriting - Dakota", Font.PLAIN, 14));
        field.setHorizontalAlignment(JTextField.CENTER);
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new NumericDocumentFilter());
        contentPane.add(field);
        return field;
    }

    private JButton setUpButton(JButton button, String text, int x, int y, int width, int height) {
        button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setFont(new Font("Handwriting - Dakota", Font.PLAIN, 14));
        contentPane.add(button);
        return button;
    }

    private JTextArea setUpJTextArea(JTextArea area) {
        area = new JTextArea();
        area.setFont(new Font("Handwriting - Dakota", Font.PLAIN, 14));
        area.setEditable(false);
        return area;
    }

    private JScrollPane setUpJScrollPane(JScrollPane scrollPane, JTextArea area, int x, int y, int width, int height) {
        scrollPane = new JScrollPane(area);
        scrollPane.getViewport().setViewPosition(new Point(0, 0));
        scrollPane.setBounds(x, y, width, height);
        contentPane.add(scrollPane);
        return scrollPane;
    }

    private void setUpWindow() {
        this.setTitle("😻 Table of Powers 😾");
        this.setBounds(200, 200, 400, 250);
        this.setVisible(true);
        this.setResizable(false);
    }

    // Button Action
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
            // Clear previous content
            textArea.setText("");

            // Get the upper limit entered by the user
            int upperLimit = Integer.parseInt(upperLimitTextField.getText());

            if (upperLimit <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter a positive integer value.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Display the table of powers
            //StringBuilder table = new StringBuilder("Numbers:\tSquares:\tCubes:\n");
           
            StringBuilder table = new StringBuilder();
            for (int i = 1; i <= upperLimit; i++) {
                table.append("Numbers: ").append(i).append("\t").append("Squares: ").append(i * i).append("\t").append("Cubes: ").append(i * i * i).append("\n");
            }

            textArea.append(table.toString());

        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(this, "Invalid input. Please enter a positive integer value.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }


    static class NumericDocumentFilter extends DocumentFilter {
        @Override
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if (string != null && string.matches("\\d+")) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            if (text != null && text.matches("\\d+")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }
    
    private KeyListener createClearFieldKeyListener() {
        KeyListener listener = new KeyAdapter() {
            public void keyPressed(KeyEvent event) {
                ClearFieldListenerActionPerformed(event);
            }

            private void ClearFieldListenerActionPerformed(KeyEvent event) {
                textArea.setText("");
            }
        };
        return listener;
    }

    public static void main(String[] args) {
        TableOfPowers app = new TableOfPowers();
    }
}
