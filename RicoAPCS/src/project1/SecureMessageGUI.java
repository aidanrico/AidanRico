package project1;

import java.awt.Color;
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

public class SecureMessageGUI extends JFrame {
    private static final long serialVersionUID = 1L;
	protected static final String message = null;
	private Container contentPane;
    @SuppressWarnings("unused")
	private JLabel messageJLabel;
    private JTextArea messageTextArea;
    private JButton EncryptJButton, DecryptJButton;
    @SuppressWarnings("unused")
	private JScrollPane scroll;

    // no-argument constructor
    public SecureMessageGUI() {
        createUserInterface();
    }

    private void createUserInterface() {
        setUpContentPane();

        messageJLabel = setUpLabel("Message", 16, 16, 80, 20);

        messageTextArea = setUpTextArea("", 70, 16, 400, 90);
        scroll = setUpJScrollPane(messageTextArea, 70, 16, 400, 90);

        EncryptJButton = setUpButton("Encrypt ", 70, 112, 130, 27);
        EncryptJButton.addActionListener(createEncryptActionListener());

        DecryptJButton = setUpButton("Decrypt ", 230, 112, 130, 27);
        DecryptJButton.addActionListener(createDecryptActionListener());

        setUpWindow();
    }


    private void setUpContentPane() {
        contentPane = getContentPane();
        contentPane.setLayout(null);
        contentPane.setBackground(new Color(52, 152, 235));
    }

    private JLabel setUpLabel(String text, int x, int y, int width, int height) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, width, height);
        label.setFont(new Font("Cascadia code", Font.BOLD, 12));
        contentPane.add(label);
        label.setForeground(new Color(52, 255, 235));
        return label;
    }

    private JTextArea setUpTextArea(String text, int x, int y, int width, int height) {
        JTextArea area = new JTextArea(text);
        area.setBounds(x, y, width, height);
        area.setFont(new Font("Cascadia code", Font.BOLD, 12));
        contentPane.add(area);
        return area;
    }

    private JScrollPane setUpJScrollPane(JTextArea messageTextArea, int x, int y, int width, int height) {
        JScrollPane scrollPane = new JScrollPane(messageTextArea);
        scrollPane.setBounds(x, y, width, height);
        scrollPane.setBackground(new Color(135, 206, 235));
        contentPane.add(scrollPane);
        return scrollPane;
    }

    private JButton setUpButton(String text, int x, int y, int width, int height) {
        JButton button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setFont(new Font("Cascadia code", Font.BOLD, 12));
        contentPane.add(button);
        button.setForeground(new Color(52, 152, 235));
        return button;
    }

    private void setUpWindow() {
        this.setTitle("Secure Message");
        this.setBounds(200, 400, 563, 184);
        this.setVisible(true);
        this.setResizable(false);
    }

    private ActionListener createEncryptActionListener() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                try {
                    String message = messageTextArea.getText();
                    if (message.equals("")) {
                        JOptionPane.showMessageDialog(null, "Please enter a message you would like to encrypt",
                                "Empty Message", JOptionPane.ERROR_MESSAGE);
                    } else {
                        Writer writer = new Writer("src/project1/txt/", "source.txt");
                        writer.writeToFile(message);
                        JOptionPane.showMessageDialog(null, "encrypted in encrypted.txt",
                                "Encrypted Message", JOptionPane.INFORMATION_MESSAGE);

                        SecureMessage secureMessage = new SecureMessage();
                        secureMessage.encryptMessage(message);
                        messageTextArea.setText("");
                    }
                } catch (Exception error) {
                    JOptionPane.showMessageDialog(null, "Error occurred during encryption",
                            "ERROR", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
    }

    private ActionListener createDecryptActionListener() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                try {
                    JOptionPane.showMessageDialog(null, "Decrypted in decrypted.txt",
                            "Decrypted Message", JOptionPane.INFORMATION_MESSAGE);

                    SecureMessage secureMessage = new SecureMessage();
                    secureMessage.decryptMessage(message);
                } catch (Exception error) {
                    JOptionPane.showMessageDialog(null, "Error occurred during decryption",
                            "ERROR", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
    }
}
