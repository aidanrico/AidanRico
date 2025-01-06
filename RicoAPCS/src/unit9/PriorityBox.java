package unit9;

public class PriorityBox extends PriorityMail {

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	private final double POSTAGE = 5.0;
	private final double INS_RATE = 0.25; // read from database
	private final double EXTRA_INS = 5.0; // read from database
	
	public PriorityBox() {
		super(); // calls the parent's default constructor
	}
	
	public PriorityBox(double weight, String from_address, String to_address) {
		super(weight, from_address, to_address);
	}
	
	public double calculatePostage() {
		if(getWeight() < 1.0)
			return POSTAGE;
		else
			return POSTAGE * getWeight();
	}
	
	public double calculateInsurance() {
		return getWeight() * calculatePostage() * INS_RATE;
	}
	
	//method overloading
	public double calculateInsurance(boolean hasExtraInsurance) {
		if (hasExtraInsurance)
			return this.calculateInsurance() + EXTRA_INS;
		else
			return this.calculateInsurance();
	}
	
	public String toString() {
		return super.toString() + "I am a Priority Box";
	}
}
