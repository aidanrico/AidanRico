package unit9;

public class PriorityEnvelope extends PriorityMail {

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	public PriorityEnvelope() {
		super(); // calls the parent's default constructor
	}
	
	public PriorityEnvelope(double weight, double postage, double insurance, String from_address, String to_address) {
		super(weight, postage, insurance, from_address, to_address);
	}
	
}
