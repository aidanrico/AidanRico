package unit8.PrimeNumbers;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class PrimeNumbersGUI extends JFrame {
    private static final long serialVersionUID = 1003757901635498038L;

	private Container contentPane;
    private JTextField upperLimitJTextField;
    private JButton button;
    private JTextArea area;
    private JScrollPane scroll;
    
    public PrimeNumbersGUI() {
        createUserInterface();
    }
    
    private void createUserInterface() {
        setUpContentPane();
        upperLimitJTextField = this.setUpJTextField(upperLimitJTextField, "", 50, 50, 60, 30);
        
        button  = this.setUpJButton(button, "Show Primes", 50, 100, 100, 30);
        button.addActionListener(this.calculateActionListener());
        
        area = this.setUpJTextArea(area, 10, 200, 100, 100);
   
        scroll = this.setUpJScrollPane(scroll, area, 10, 200, 100, 100);
        
        setUpWindow();
    }
    
    private void setUpContentPane() {
        contentPane = this.getContentPane();
        contentPane.setLayout(null);
    }
    
    private JTextField setUpJTextField(JTextField field, String text, int x, int y, int width, int height) {
        field = new JTextField(text);
        field.setBounds(x, y, width, height);
        contentPane.add(field);
        return field;
    }
    
    private JButton setUpJButton(JButton button, String text, int x, int y, int width, int height) {
        button = new JButton(text);
        button.setBounds(x, y, width, height);
        contentPane.add(button);
        return button;
    }
    
    private JTextArea setUpJTextArea(JTextArea area, int x, int y, int width, int height) {
        area = new JTextArea();
        area.setBounds(x, y, width, height);
        contentPane.add(area);
        return area;
    }

    private JScrollPane setUpJScrollPane(JScrollPane scroll, JTextArea area, int x, int y, int width, int height) {
        scroll = new JScrollPane(area);
        scroll.setBounds(x, y, width, height);
        contentPane.add(scroll);
        return scroll;
        
    }
    
    private void setUpWindow(){
        setTitle("Primes");
        setVisible(true);
        setResizable(false);
        setBounds(200, 200, 300, 400);
    }
   
    
    //listener - action
    private ActionListener calculateActionListener() {
        ActionListener listener = new ActionListener()
        {
            public void actionPerformed(ActionEvent event)
            {
                calculateActionPerformed(event);
            }
        };
        
        return listener;
    }
    
    private void calculateActionPerformed(ActionEvent event) {
        try {
            int upperLimit = Integer.parseInt(upperLimitJTextField.getText());
            
            if(upperLimit > 0 && upperLimit <= 10000) {
                PrimeNumbersCalculator calculator = new PrimeNumbersCalculator();
                String primes = calculator.getAllPrimes(upperLimit);
                
                System.out.println(primes);
                area.setText(primes);
            }
            else {
                //error
            }
            
        } catch(Exception error) {
            //error
        }
    }
}