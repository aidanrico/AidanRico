package unit9;

public class DeluxeMeal extends Meal {

	private String sideDishName;
	private String drinkName;
	
	//constructor
	public DeluxeMeal(String name, String sideDishName, 
			String drinkName, double cost) {
		super(name, cost + 3);
		
		this.sideDishName = sideDishName;
		this.drinkName = drinkName;
	}

	// get/set
	public String getSideDishName() {
		return sideDishName;
	}
	public void setSideDishName(String sideDishName) {
		this.sideDishName = sideDishName;
	}

	public String getDrinkName() {
		return drinkName;
	}
	public void setDrinkName(String drinkName) {
		this.drinkName = drinkName;
	}
	
	public double getCost() {
		return super.getCost() + 3;
	}
	
	// tostring
	public String toString() {
		return "deluxe " + super.toString();
	}
	
	public static void main(String args[]) {
		DeluxeMeal d = new DeluxeMeal("burrito", "chips", "lemonade", 7.49);
		System.out.println(d);
	}
	
	
}
