package unit9;

// 9.1 - Creating superclasses and subclasses
public class Mail extends Object { // Mail is an object

	// 9.2 - Writing constructors for subclasses
	// Weight, postage, insurance, from_address, to_address
	private double weight, postage, insurance;
	private String from_address, to_address;
	
	// Default constructor - no parameters
	public Mail() {
		super();
		
		weight = 0.0;
		postage = 0.0;
		insurance = 0.0;
		
		from_address = null;
		to_address = null;
	}
	
	// Non-default (parameterized) constructor
	public Mail(double weight, double postage, double insurance, String from_address, String to_address) {
		this.weight = weight;
		this.postage = postage;
		this.insurance = insurance;
		
		this.from_address = from_address;
		this.to_address = to_address;
	}
	
	
}
