package problem1;
 
public class Feeder
{
/**
* The amount of food, in grams, currently in the bird feeder; initialized in the constructor and
* always greater than or equal to zero
*/
private int currentFood;
/**
* Simulates one day with numBirds birds or possibly a bear at the bird feeder,
* as described in part (a)
* Precondition: numBirds > 0
*/
public void simulateOneDay(int numBirds)
{ /* to be implemented in part (a) */
double percentage = Math.random();
if(percentage <= 0.05)
{
//Bear eats all the food
currentFood = 0;
}
else
{
//Birds feed
        int foodConsumed = (int)(Math.random() * 41) + 10; // Random between 10 and 50
        currentFood -= foodConsumed * numBirds;
        if (currentFood < 0) 
                currentFood = 0; //reset to zero if currentFood becomes negative
}
}
/**
* Returns the number of days birds or a bear found food to eat at the feeder in this simulation,
* as described in part (b)
* Preconditions: numBirds > 0, numDays > 0
*/
public int simulateManyDays(int numBirds, int numDays)
{ /* to be implemented in part (b) */
int daysWithFoodEaten = 0;
   
    for (int i = 0; i < numDays; i++)
    {
        int initialFood = currentFood; // Keep track of food before simulating the day
        simulateOneDay(numBirds);
       
        if (initialFood > currentFood) // Food was eaten
            daysWithFoodEaten++;
    }
    return daysWithFoodEaten;
}
// There may be instance variables, constructors, or methods that are not shown.
 
}