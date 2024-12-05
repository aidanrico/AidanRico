package unit9;

public class PriorityMail extends Mail { // A PriorityMail is a mail

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	public PriorityMail() {
		super(); // calls the parent's default constructor
	}
	
	public PriorityMail(double weight, double postage, double insurance, String from_address, String to_address) {
		super(weight, postage, insurance, from_address, to_address);
	}
	
}
