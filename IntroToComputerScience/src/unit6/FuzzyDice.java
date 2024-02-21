	package unit6;
	
	import java.awt.Color;
	import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
	import java.awt.event.FocusAdapter;
	import java.awt.event.FocusEvent;
	import java.awt.event.KeyAdapter;
	import java.awt.event.KeyEvent;
	import java.awt.event.KeyListener;
	
	import javax.swing.ImageIcon;
	import javax.swing.JButton;
	import javax.swing.JCheckBox;
	import javax.swing.JFrame;
	import javax.swing.JLabel;
	import javax.swing.JOptionPane;
	import javax.swing.JTextField;
	import javax.swing.SwingUtilities;
	
@SuppressWarnings("unused")
public class FuzzyDice extends JFrame {
	
	    private static final long serialVersionUID = 1L;
	    
		private Container contentPane;
	    private JLabel typeLabel, priceLabel, quantityLabel, totalsLabel;
	    private JLabel redPriceLabel, whiteBlackPriceLabel, blueWhitePriceLabel;
	    private JTextField redQuantityField, whiteBlackQuantityField, blueWhiteQuantityField;
	    private JLabel taxLabel, totalLabel, redPriceTotalLabel, whitePriceTotalLabel, blueWhiteTotalLabel;
	    private JButton calculateButton;
	    private JCheckBox redWhiteCheckbox, whiteBlackCheckbox, blueWhiteCheckbox;
	    private JLabel redDicePictureLabel, whiteDicePictureLabel, blueDicePictureLabel;
	
	  
	    private final double RED_PRICE = 10.0;
	    private final double WHITE_BLACK_PRICE = 15.0;
	    private final double BLUE_WHITE_PRICE = 20.0;
	
	    public FuzzyDice() {
	        createUserInterface();
	    }
	
	    private void createUserInterface() {    
	    	setTitle("Baljeet's Fuzzy Dice Order Form");
	        setSize(530, 360); 
	        setResizable(false);
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
	        contentPane = getContentPane();
	        contentPane.setLayout(null);
	        contentPane.setBackground(Color.PINK); 
	
	        createLabels();
	        createPictures(); 
	        createPriceLabels();
	        createTextFields();
	        createButtons();
	        createTotalLabels();
	        createCheckboxes();
	    }
	
	    private void createLabels() {
	        typeLabel = createLabel("Type", 20, 20, 100, 20);
	        priceLabel = createLabel("Price", 230, 20, 100, 20); 
	        quantityLabel = createLabel("Quantity", 330, 20, 100, 20); 
	        totalsLabel = createLabel("Totals", 450, 20, 100, 20);
	    }
	
	    private JLabel createLabel(String text, int x, int y, int width, int height) {
	        JLabel label = new JLabel(text);
	        label.setBounds(x, y, width, height);
	        label.setBackground(Color.CYAN);
	        contentPane.add(label);
	        return label;
	    }
	
	    private void createPictures() {
	        redDicePictureLabel = createLabel("", 130, 30, 50, 50);
	        redDicePictureLabel.setIcon(new ImageIcon("src/unit6/red_dice-.jpg.png"));
	        whiteDicePictureLabel = createLabel("", 130, 70, 50, 50);
	        whiteDicePictureLabel.setIcon(new ImageIcon("src/unit6/white_dice.jpg.png"));
	        blueDicePictureLabel = createLabel("", 130, 110, 50, 50);
	        blueDicePictureLabel.setIcon(new ImageIcon("src/unit6/blue_dice.jpg.png"));
	    }
	
	    private void createPriceLabels() {
	        redPriceLabel = createLabel("$10.00", 220, 50, 100, 20); 
	        whiteBlackPriceLabel = createLabel("$15.00", 220, 80, 100, 20); 
	        blueWhitePriceLabel = createLabel("$20.00", 220, 110, 100, 20); 
	    }
	
	    private void createTextFields() {
	        redQuantityField = createTextField("", 310, 50, 100, 20); 
	        whiteBlackQuantityField = createTextField("", 310, 80, 100, 20); 
	        blueWhiteQuantityField = createTextField("", 310, 110, 100, 20); 
	
	        redQuantityField.addFocusListener(new FocusAdapter() {
	            public void focusGained(FocusEvent e) {
	                redWhiteCheckbox.setSelected(true);
	                
	            }
	        });
	
	        whiteBlackQuantityField.addFocusListener(new FocusAdapter() {
	            public void focusGained(FocusEvent e) {
	                whiteBlackCheckbox.setSelected(true);
	            }
	        });
	
	        blueWhiteQuantityField.addFocusListener(new FocusAdapter() {
	            public void focusGained(FocusEvent e) {
	                blueWhiteCheckbox.setSelected(true);
	            }
	        });
	    }
	    
	
	    private JTextField createTextField(String text, int x, int y, int width, int height) {
	        JTextField textField = new JTextField(text);
	        textField.setBounds(x, y, width, height);
	        textField.addKeyListener(createTextFieldListener());
	
	        textField.setBackground(Color.CYAN);
	        contentPane.add(textField);
	        return textField;
	    }
	
	    private void createButtons() {
	        calculateButton = new JButton("Calculate");
	        calculateButton.setBounds(20, 200, 180, 40);
	
	        calculateButton.setBackground(Color.CYAN);
	        calculateButton.addActionListener(this::calculateButtonActionPerformed);
	        contentPane.add(calculateButton);
	    }
	
	    private void createTotalLabels() {
	        taxLabel = createLabel("Tax:", 350, 200, 100, 20); 
	        totalLabel = createLabel("Total:", 350, 230, 100, 20); 
	        redPriceTotalLabel = createLabel("$0.00", 450, 50, 100, 20);
	        whitePriceTotalLabel = createLabel("$0.00", 450, 80, 100, 20); 
	        blueWhiteTotalLabel = createLabel("$0.00", 450, 110, 100, 20); 
	    }
	
	    private void createCheckboxes() {
	        redWhiteCheckbox = createCheckbox("Red/White", 20, 50, 100, 20);
	        whiteBlackCheckbox = createCheckbox("White/Black", 20, 80, 110, 20); 
	        blueWhiteCheckbox = createCheckbox("Blue/White", 20, 110, 100, 20);
	    }
	
	    private JCheckBox createCheckbox(String text, int x, int y, int width, int height) {
	        JCheckBox checkBox = new JCheckBox(text);
	        checkBox.setBounds(x, y, width, height);
	
	        checkBox.setBackground(Color.CYAN);
	        contentPane.add(checkBox);
	        return checkBox;
	        
	    }
	    
	    private KeyListener createTextFieldListener() {
	    	return new KeyAdapter() {
	    		public void keyPressed(KeyEvent event) {
	    			clearTaxAndTotalTextFields(event);
	    		}
	    	};
	    }
	    
	    private void clearTaxAndTotalTextFields(KeyEvent event) {
	    	redPriceTotalLabel.setText("");
	    	whitePriceTotalLabel.setText("");
	    	blueWhiteTotalLabel.setText("");
	    	totalLabel.setText("Total:");
	    	taxLabel.setText("Tax:");
	    }
	
	    private void calculateButtonActionPerformed(ActionEvent event) {
	        if (!redWhiteCheckbox.isSelected() && !whiteBlackCheckbox.isSelected() && !blueWhiteCheckbox.isSelected()) {
	            JOptionPane.showMessageDialog(this, "Please select at least one dice type.", "No Selection",
	                    JOptionPane.ERROR_MESSAGE);
	            return;
	        }
	
	        try {
	            int redQuantity = redQuantityField.getText().isEmpty() ? 0 : Integer.parseInt(redQuantityField.getText());
	            int whiteBlackQuantity = whiteBlackQuantityField.getText().isEmpty() ? 0 : Integer.parseInt(whiteBlackQuantityField.getText());
	            int blueWhiteQuantity = blueWhiteQuantityField.getText().isEmpty() ? 0 : Integer.parseInt(blueWhiteQuantityField.getText());
	
	            if (redQuantity <= 0 && whiteBlackQuantity <= 0 && blueWhiteQuantity <= 0) {
	                JOptionPane.showMessageDialog(this, "Invalid input. Please enter integers greater than 0.", "Error",
	                        JOptionPane.ERROR_MESSAGE);
	                return;
	            }
	
	            if (redQuantity <= 0) {
	                redWhiteCheckbox.setSelected(false);
	            }
	            if (whiteBlackQuantity <= 0) {
	                whiteBlackCheckbox.setSelected(false);
	            }
	            if (blueWhiteQuantity <= 0) {
	                blueWhiteCheckbox.setSelected(false);
	            }
	
	      
	            double redTotal = redQuantity * RED_PRICE;
	            double whiteBlackTotal = whiteBlackQuantity * WHITE_BLACK_PRICE;
	            double blueWhiteTotal = blueWhiteQuantity * BLUE_WHITE_PRICE;
	            redPriceTotalLabel.setText(String.format("$%.2f", redTotal));
	            whitePriceTotalLabel.setText(String.format("$%.2f", whiteBlackTotal));
	            blueWhiteTotalLabel.setText(String.format("$%.2f", blueWhiteTotal));
	   
	            double subtotal = redTotal + whiteBlackTotal + blueWhiteTotal;
	            double tax = subtotal * 0.07;
	            double total = subtotal + tax;
	
	            totalLabel.setText(String.format("Total: $%.2f", total));
	            taxLabel.setText(String.format("Tax: $%.2f", tax));
	        } catch (NumberFormatException error) {
	            JOptionPane.showMessageDialog(this, "Invalid input. Please only enter integers greater than 0.", "Error",
	                    JOptionPane.ERROR_MESSAGE);
	        }
	    }
	
	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> {
	            new FuzzyDice().setVisible(true);
	        });
	    }
}
