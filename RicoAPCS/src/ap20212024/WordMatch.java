package ap20212024;

public class WordMatch {
    private String secret;

    public WordMatch(String secret) {
        this.secret = secret;
    }

    public int scoreGuess(String guess) {
        int count = 0;

        for (int i = 0; i <= secret.length() - guess.length(); i++) {
            String s = secret.substring(i, i + guess.length());
            if (s.equals(guess)) {
                count++;
            }
        }

        return count * guess.length() * guess.length();
    }

    public String findBetterGuess(String guess1, String guess2) {
        int score1 = scoreGuess(guess1);
        int score2 = scoreGuess(guess2);

        if (score1 > score2) {
            return guess1;
        } else if (score2 > score1) {
            return guess2;
        } else {
            return guess1.compareTo(guess2) > 0 ? guess1 : guess2;
        }
    }

    public static void main(String[] args) {
        WordMatch game = new WordMatch("Mississippi");
        System.out.println(game.scoreGuess("i"));
    }
}