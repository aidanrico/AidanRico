package unit9;

// 9.1 - Creating superclasses and subclasses

//9.7 - Object super class

public abstract class Mail extends Object implements Comparable<Mail>{ // Mail is an object

	// 9.2 - Writing constructors for subclasses
	// Weight, postage, insurance, from_address, to_address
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
	
	public String getFrom_address() {
		return from_address;
	}

	public void setFrom_address(String from_address) {
		this.from_address = from_address;
	}

	public String getTo_address() {
		return to_address;
	}

	public void setTo_address(String to_address) {
		this.to_address = to_address;
	}

	public void setWeight(double weight) {
		this.weight = weight;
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
	
	public String toString() {
		return "Weight: " + this.getWeight()
			+ "\n" + "To Address: " + this.getTo_address()
			+ "\n" + "From Address: " + this.getFrom_address()
			+ "\n" + "Postage: " + this.calculatePostage()
			+ "\n" + "Insurance: " + this.calculateInsurance()
			+ "\n" + "Total: " + this.calculateTotal(true)
			+ "\n" + "I am a Mail";
	}
	
	public boolean equals(Object other) {
		Mail otherMail = (Mail)other;
		Mail thisMail = this;
		
		boolean sameWeight = thisMail.getWeight() == otherMail.getWeight();
		boolean sameType =  (thisMail instanceof RegularEnvelope 
							&& otherMail instanceof RegularEnvelope)
							|| (thisMail instanceof RegularBox
									&& otherMail instanceof RegularBox)
							|| (thisMail instanceof PriorityEnvelope 
									&& otherMail instanceof PriorityEnvelope)
							|| (thisMail instanceof PriorityBox 
									&& otherMail instanceof PriorityBox);
		
		return sameWeight && sameType;
	}
	
	public int compareTo(Mail other) {
		double difference = this.getWeight() - other.getWeight();
		
		if(difference == 0.0)
			return 0;
		else if (difference>0)
			return 1;
		else
			return -1;
	}
	
}
