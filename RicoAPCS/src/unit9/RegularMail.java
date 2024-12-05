package unit9;

public class RegularMail extends Mail {

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	public RegularMail() {
		super(); // calls the parent's default constructor
	}
	
	public RegularMail(double weight, double postage, double insurance, String from_address, String to_address) {
		super(weight, postage, insurance, from_address, to_address);
	}
	
}
