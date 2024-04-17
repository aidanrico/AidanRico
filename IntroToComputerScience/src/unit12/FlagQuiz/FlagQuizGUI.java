package unit12.FlagQuiz;

// import abstract window toolkit
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
// import the events
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// import the swing package
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FlagQuizGUI extends JFrame {

  private static final long serialVersionUID = -4904271383985502015L;
  private Container contentPane;
  private JPanel flagJPanel;
  private JLabel flagIconJLabel; // This is to hold the images

  private JLabel selectCountryJLabel;
  private JComboBox<String> selectCountryJComboBox;

  private JTextField feedbackJTextField;

  private JButton submitJButton;

  private JButton nextFlagJButton;

  // Scoreboard
  private JTextField scoreboardJTextField;

  // game logic object
  FlagQuizLogic gameLogic = new FlagQuizLogic();

  // Constructor to create the flag quiz game
  public FlagQuizGUI() {
    createUserInterface();
  }

  private void createUserInterface() {
    setUpContentPane();
    flagJPanel = this.setUpPanel(flagJPanel, 16, 8, 100, 90);
    flagIconJLabel =
      this.setUpLabelOnPanel(flagIconJLabel, "", 10, 14, 80, 80, flagJPanel);
    selectCountryJLabel =
      this.setUpLabelOnContentPane(
          selectCountryJLabel,
          "Select Country",
          136,
          8,
          98,
          21
        );
    selectCountryJComboBox =
      this.setUpComboBox(
          selectCountryJComboBox,
          gameLogic.getCountries(),
          136,
          32,
          135,
          21
        );
    feedbackJTextField =
      this.setUpTextField(feedbackJTextField, "", 136, 64, 135, 32);
    scoreboardJTextField =
      this.setUpTextField(scoreboardJTextField, "", 136, 160, 135, 32);
    submitJButton = this.setUpButton(submitJButton, "Submit", 287, 25, 88, 32);
    submitJButton.addActionListener(this.createButtonActionListener("submit"));
    nextFlagJButton =
      this.setUpButton(nextFlagJButton, "Next Flag", 287, 68, 88, 32);
    nextFlagJButton.addActionListener(this.createButtonActionListener("next"));
    displayFlag();
    setUpWindow();
  }

  // set up the content pane
  private void setUpContentPane() {
    contentPane = getContentPane();
    contentPane.setLayout(null);
    contentPane.setBackground(new Color(200, 255, 255));
  }

  // set up a label on content pane
  private JLabel setUpLabelOnContentPane(
    JLabel label,
    String text,
    int x,
    int y,
    int width,
    int height
  ) {
    label = new JLabel(text);
    label.setBounds(x, y, width, height);
    label.setHorizontalAlignment(JLabel.CENTER);
    label.setFont(new Font("Arial Black", Font.BOLD, 12));
    contentPane.add(label);
    return label;
  }

  // set up a label on content pane
  private JLabel setUpLabelOnPanel(
    JLabel label,
    String text,
    int x,
    int y,
    int width,
    int height,
    JPanel panel
  ) {
    label = new JLabel(text);
    label.setBounds(x, y, width, height);
    label.setFont(new Font("Arial Black", Font.BOLD, 12));
    panel.setBackground(new Color(200, 255, 255));
    panel.add(label);
    return label;
  }

  // set up combo box
  private JComboBox<String> setUpComboBox(
    JComboBox<String> combo,
    String[] array,
    int x,
    int y,
    int width,
    int height
  ) {
    combo = new JComboBox<String>(array);
    combo.setBounds(x, y, width, height);
    contentPane.add(combo);
    return combo;
  }

  // set up panel
  private JPanel setUpPanel(JPanel panel, int x, int y, int width, int height) {
    panel = new JPanel();
    panel.setLayout(null);
    panel.setBounds(x, y, width, height);
    contentPane.add(panel);
    return panel;
  }

  // set up button
  private JButton setUpButton(
    JButton button,
    String text,
    int x,
    int y,
    int width,
    int height
  ) {
    button = new JButton(text);
    button.setBounds(x, y, width, height);
    button.setFont(new Font("Arial Black", Font.BOLD, 12));
    contentPane.add(button);
    return button;
  }

  // set up text field
  private JTextField setUpTextField(
    JTextField field,
    String text,
    int x,
    int y,
    int width,
    int height
  ) {
    field = new JTextField(text);
    field.setBounds(x, y, width, height);
    field.setFont(new Font("Arial Black", Font.BOLD, 12));
    field.setHorizontalAlignment(JTextField.CENTER);
    field.setEditable(false);
    contentPane.add(field);
    return field;
  }

  // set up a window
  private void setUpWindow() {
    this.setTitle("Flag Quiz Game");
    this.setBounds(550, 200, 400, 400);
    this.setVisible(true);
    this.setResizable(false);
  }

  // display a flag based on the generated unique random number
  private void displayFlag() {
    JLabel flagLabel = gameLogic.generateUnusedRandomFlag();
    flagIconJLabel.setIcon(flagLabel.getIcon());
  }

  // check the solution to see if the user correctly choose
  // the right country for the displayed flag
  public void checkSolution() {
    int selectedIndex = selectCountryJComboBox.getSelectedIndex();
    String country = gameLogic.getCountries()[selectedIndex];
    boolean isCorrectGuess = gameLogic.isCorrectGuess(selectedIndex, country);
    int score = gameLogic.calculateScoreForGuess(selectedIndex, country);

    if (isCorrectGuess) feedbackJTextField.setText(
      "Correct!"
    ); else feedbackJTextField.setText("Wrong!");

    // place the code for the score board
    scoreboardJTextField.setText("Score: " + String.valueOf(score));
  }

  // Button action uses an if statement to perform the correct action based on which button is pressed
  private ActionListener createButtonActionListener(String action) {
    ActionListener listener = new ActionListener() {
      public void actionPerformed(ActionEvent event) {
        if (action.equals("submit")) submitJButtonActionPerformed(
          event
        ); else if (action.equals("next")) nextFlagJButtonActionPerformed(
          event
        );
      }
    };
    return listener;
  }

  // Submit button pressed
  private void submitJButtonActionPerformed(ActionEvent e) {
    checkSolution();
    // inform user if quiz is over
    if (gameLogic.getCount() == 20) {
      feedbackJTextField.setText("Done!");
      nextFlagJButton.setEnabled(false);
      submitJButton.setEnabled(false);
      selectCountryJComboBox.setEnabled(false);
      this.showGameOverDisplay();
    } else {
      nextFlagJButton.setEnabled(true);
      submitJButton.setEnabled(false);
    }
  }

  // Next flag button pressed
  private void nextFlagJButtonActionPerformed(ActionEvent event) {
    displayFlag(); // display next flag

    // reset GUI components to initial states
    feedbackJTextField.setText("");
    selectCountryJComboBox.setSelectedIndex(0);
    submitJButton.setEnabled(true);
    nextFlagJButton.setEnabled(false);
  }

  // Show the game is over and ask if to play again
  public void showGameOverDisplay() {
    int answer = JOptionPane.showConfirmDialog(
      null,
      "Do you want to play again?",
      "GAME OVER",
      JOptionPane.YES_NO_CANCEL_OPTION,
      JOptionPane.INFORMATION_MESSAGE
    );

    if (answer == 0) {
      resetGame();
    }
  }

  // reset the game
  private void resetGame() {
    gameLogic.resetScoreAndCount();
    gameLogic.resetFlagsUsed();
    feedbackJTextField.setText("");
    nextFlagJButton.setEnabled(false);
    submitJButton.setEnabled(true);
    selectCountryJComboBox.setEnabled(true);
    displayFlag();
  }
}
