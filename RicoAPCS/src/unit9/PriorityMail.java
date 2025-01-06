package unit9;

public abstract class PriorityMail extends Mail { // A PriorityMail is a mail

	// double weight, double postage, double insurance
	// String from_address, String to_address
	
	private final double POSTAGE = 5.0;
	public PriorityMail() {
		super(); // calls the parent's default constructor
	}
	
	public PriorityMail(double weight, String from_address, String to_address) {
		super(weight, from_address, to_address);
	}
	
	public double calculatePostage() {
		if(getWeight() < 1.0)
			return POSTAGE;
		else
			return POSTAGE * getWeight();
	}
	
	public double calculateInsurance() {
		return 0.0;
	}
	
	public String toString() {
		return super.toString() + "I am a Priority Mail";
	}
	
}
