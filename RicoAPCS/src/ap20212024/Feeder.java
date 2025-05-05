package ap20212024;

public class Feeder {
    private int currentFood;

    public Feeder(int startingFood) {
        currentFood = startingFood;
    }

    
    public void simulateOneDay(int numBirds) {
        double rand = Math.random();
        if (rand < 0.05) {
            currentFood = 0; 
        } else {
            int foodPerBird = (int)(Math.random() * 41) + 10; 
            int totalEaten = foodPerBird * numBirds;
            currentFood = Math.max(0, currentFood - totalEaten);
        }
    }

    
    public int simulateManyDays(int numBirds, int numDays) {
        int days = 0;
        for (int i = 0; i < numDays; i++) {
            if (currentFood == 0) break;
            simulateOneDay(numBirds);
            days++;
        }
        return days;
    }
}