package unit9;

public class RegularEnvelope extends RegularMail {

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	private final double INS_RATE = 0.15; // read from database
	public RegularEnvelope() {
		super(); // calls the parent's default constructor
	}
	
	public RegularEnvelope(double weight, String from_address, String to_address) {
		super(weight,from_address, to_address);
	}
	
	public double calculatePostage() {
		return 0.0;
	}
	
	public double calculateInsurance() {
		return getWeight() * calculatePostage() * INS_RATE;
	}
	
	public String toString() {
		return super.toString() + "I am a Regular Envelope";
	}
	
}
