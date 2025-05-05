package ap20212024;

public class Game {
    private Level levelOne;
    private Level levelTwo;
    private Level levelThree;
    private int lastScore;

    public void play() {
        int score = 0;
        if (levelOne.goalReached()) {
            score += levelOne.getPoints();
            if (levelTwo.goalReached()) {
                score += levelTwo.getPoints();
                if (levelThree.goalReached()) {
                    score += levelThree.getPoints();
                }
            }
        }

        if (isBonus()) {
            score *= 3;
        }

        lastScore = score;
    }

    public int getScore() {
        return lastScore;
    }

    public int playManyTimes(int num) {
        int maxScore = 0;
        for (int i = 0; i < num; i++) {
            play();
            maxScore = Math.max(maxScore, getScore());
        }
        return maxScore;
    }

    public boolean isBonus() {
        return false; 
    }
}