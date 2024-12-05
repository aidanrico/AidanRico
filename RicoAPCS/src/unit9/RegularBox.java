package unit9;

public class RegularBox extends RegularMail {

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	public RegularBox() {
		super(); // calls the parent's default constructor
	}
	
	public RegularBox(double weight, double postage, double insurance, String from_address, String to_address) {
		super(weight, postage, insurance, from_address, to_address);
	}
}
