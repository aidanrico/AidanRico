package unit12.FlagQuiz;

import java.util.Random;
import javax.swing.JLabel;

public class FlagQuizLogic {

  int currentFlagIndex;

  //Array of strings - names of countries with flags
  private String[] countries = {
    "Russia",
    "China",
    "United States",
    "Italy",
    "Australia",
    "South Africa",
    "Brazil",
    "Spain",
    "Argentina",
    "Mexico",
    "Bolivia",
    "Sweden",
    "Canada",
    "Puerto Rico",
    "Switzerland",
    "Greece",
    "Japan",
    "Uruguay",
    "Ukraine",
    "Israel",
    "France",
    "Peru",
    "Jamaica",
  };

  private boolean used[] = new boolean[countries.length];

  //Variables to keep track of the chosen flag, attempts, and score
  private static int count = 0;
  private static int score = 0;

  //returns the array of countries
  public String[] getCountries() {
    return countries;
  }

  //generate a flag that was not used
  public JLabel generateUnusedRandomFlag() {
    Random gen = new Random();

    int index = 0;

    do {
      index = gen.nextInt(countries.length);
    } while (used[index]);

    used[index] = true;

    currentFlagIndex = index;

    Flag flag = new Flag();

    count++;

    return flag.getFlagDisplay(countries[index]);
  }

  //returns true if the guess is correct; false otherwise
  public boolean isCorrectGuess(int index, String country) {
    return countries[currentFlagIndex].equals(country);
  }

  //return 1 for a correct guess or -1 for an incorrect guess
  public int calculateScoreForGuess(int index, String country) {
    if (isCorrectGuess(index, country)) score++; else score--;
    return score;
  }

  //get score
  public int getScore() {
    return score;
  }

  //get the count of how many flags were generated
  public int getCount() {
    return count;
  }

  //reset all flags to unused to restart the game
  public void resetFlagsUsed() {
    for (int i = 0; i < used.length; i++) {
      used[i] = false;
    }
  }

  public void resetScoreAndCount() {
    count = 0;
    score = 0;
  }
}
