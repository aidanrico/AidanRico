package unit9;

public abstract class RegularMail extends Mail {

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	private final double POSTAGE = 1.0; // constant 
	
	public RegularMail() {
		super(); // calls the parent's default constructor
	}
	
	public RegularMail(double weight, String from_address, String to_address) {
		super(weight, from_address, to_address);
	}
	
	public double calculatePostage() {
		return POSTAGE;
	}
	public double calculateInsurance() {
		return 0.0;
	}
	
	public String toString() {
		return super.toString() + "I am a Regular Mail";
	}
}
