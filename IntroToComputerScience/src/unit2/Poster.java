package unit2;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Poster extends JFrame {
    private static final long serialVersionUID = -56520852217303143L;
	private Container contentPane;
    private JPanel posterPanel;
    private JLabel TitleLabel, pictureLabel, pictureLabel2, pictureLabel3, detailsLabel, detailsLabel2;

    // Constructor
    public Poster() {
        this.createUserInterface();
    }

    private void setUpContentPane() {
        contentPane = this.getContentPane();
        contentPane.setLayout(null);
        contentPane.setBackground(new Color(204, 0, 0));
    }

    private JPanel setUpJPanel(JPanel panel, String text, int x, int y, int width, int height) {
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(x, y, width, height);
        panel.setBackground(Color.blue);
        contentPane.add(panel);
        return panel;
    }

    private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height) {
        label = new JLabel();
        label.setText(text);
        label.setBounds(x, y, width, height);
        label.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label.setHorizontalAlignment(JLabel.CENTER);
        posterPanel.add(label);
        return label;
    }

    private void setUpWindow() {
        this.setSize(1000, 1000);
        this.setTitle("Hawaii");
        this.setVisible(true);
        this.setResizable(false);
    }

    private void createUserInterface() {
        this.setUpContentPane();

        posterPanel = this.setUpJPanel(posterPanel, getTitle(), 10, 10, 950, 800);
        TitleLabel = this.setUpLabel(TitleLabel, "The Hawaii Landscape!", 204, 0, 550, 88);
        TitleLabel.setFont(new Font("Chalkboard", Font.BOLD, 30));

        pictureLabel = this.setUpLabel(pictureLabel, "", 25, 200, 612, 408);
        pictureLabel.setIcon(new ImageIcon("src/unit2/View.jpg"));

        detailsLabel = this.setUpLabel(detailsLabel, "This is Roger Federer.", 0, 550, 1000, 250);

        detailsLabel2 = this.setUpLabel(detailsLabel2,
                "He was one of the top tennis players in the ATP, the global tennis program.", 0, 600, 1000, 250);

        pictureLabel2 = this.setUpLabel(pictureLabel2, "", 700, 200, 200, 200);
        pictureLabel2.setIcon(new ImageIcon("src/unit2/images/images.jpeg"));

        pictureLabel3 = this.setUpLabel(pictureLabel3, "", 700, 425, 200, 200);
        this.setUpWindow();
    }

    public static void main(String[] args) {
        Poster app = new Poster(); // start of app
        app.setDefaultCloseOperation(EXIT_ON_CLOSE); // closing - shut down

    }

}