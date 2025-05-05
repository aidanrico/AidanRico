package ap20212024;
import java.util.*;

public class WeatherData {
    private ArrayList<Double> temperatures;

   
    public void cleanData(double lower, double upper) {
        for (int i = temperatures.size() - 1; i >= 0; i--) {
            double temp = temperatures.get(i);
            if (temp < lower || temp > upper) {
                temperatures.remove(i);
            }
        }
    }

   
    public int longestHeatWave(double threshold) {
        int maxStreak = 0;
        int currentStreak = 0;

        for (double temp : temperatures) {
            if (temp > threshold) {
                currentStreak++;
                if (currentStreak > maxStreak) {
                    maxStreak = currentStreak;
                }
            } else {
                currentStreak = 0;
            }
        }

        return maxStreak;
    }
}
