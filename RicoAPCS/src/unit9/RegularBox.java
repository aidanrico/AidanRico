package unit9;

public class RegularBox extends RegularMail {

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	private final double INS_RATE = 0.25; // read from database
 	
	public RegularBox() {
		super(); // calls the parent's default constructor
	}
	
	public RegularBox(double weight, double postage, double insurance, String from_address, String to_address) {
		super(weight, from_address, to_address);
	}
	
	public double calculatePostage() {
		if (getWeight() <= 5.0)
			return getWeight() * super.calculatePostage();
		else
			return getWeight() * super.calculatePostage() * 1.5;
	}
	
	public double calculateInsurance() {
		return getWeight() * calculatePostage() * INS_RATE;
	}
	
	public String toString() {
		return super.toString() + "I am a Regular Box";
	}
}
