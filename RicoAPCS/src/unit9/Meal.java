package unit9;

public class Meal extends Object {
	
	private String name;
	private double cost;
	
	//constructor
	public Meal(String name, double cost) {
		super();
		this.name = name;
		this.cost = cost;
	}
	
	// get/set
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public double getCost() {
		return this.cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	} 
	
	public String toString() {
		return getName() + " meal, $" + getCost(); 
	}

}
