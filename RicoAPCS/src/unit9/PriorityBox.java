package unit9;

public class PriorityBox extends PriorityMail {

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	public PriorityBox() {
		super(); // calls the parent's default constructor
	}
	
	public PriorityBox(double weight, double postage, double insurance, String from_address, String to_address) {
		super(weight, postage, insurance, from_address, to_address);
	}
	
}
