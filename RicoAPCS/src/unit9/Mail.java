package unit9;

// 9.1 - Creating superclasses and subclasses
public abstract class Mail extends Object { // Mail is an object

	// 9.2 - Writing constructors for subclasses
	// Weight, postage, insurance, from_address, to_address
	@SuppressWarnings("unused")
	private double weight;
	@SuppressWarnings("unused")
	private String from_address, to_address;
	
	// Default constructor - no parameters
	public Mail() {
		super();
		
		weight = 0.0;
		from_address = null;
		to_address = null;
	}
	
	// Non-default (parameterized) constructor
	public Mail(double weight, String from_address, String to_address) {
		this.weight = weight;
		
		this.from_address = from_address;
		this.to_address = to_address;
	}
	
	public abstract double calculatePostage(); // forcing my kids to perform this method
	public abstract double calculateInsurance(); // forcing my kids to perform this method
	
	public double getWeight() {
		return this.weight;
	}
	
	public double calculateTotal(boolean hasExtraInsurance) {
		if (this instanceof PriorityBox) {
			PriorityBox box = (PriorityBox)this;
			return box.calculatePostage() + box.calculateInsurance(hasExtraInsurance);
		} else if (this instanceof PriorityEnvelope) {
			PriorityEnvelope env = (PriorityEnvelope)this;
			return env.calculatePostage() + env.calculateInsurance(hasExtraInsurance);
		}
		
		return this.calculatePostage() + this.calculateInsurance();
	}
	
}
