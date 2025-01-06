package unit9;

public class PriorityEnvelope extends PriorityMail {

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	private final double INS_RATE = 0.15; // read from database
	private final double EXTRA_INS = 2.0; // read from database
	
	public PriorityEnvelope() {
		super(); // calls the parent's default constructor
	}
	
	public PriorityEnvelope(double weight, String from_address, String to_address) {
		super(weight, from_address, to_address);
	}
	
	public double calculatePostage() {
		return 0.0;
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
		return super.toString() + "I am a Priority Envelope";
	}
		
}
