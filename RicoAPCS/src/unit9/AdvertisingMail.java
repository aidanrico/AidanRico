package unit9;

public class AdvertisingMail extends RegularMail {
	private String adType;
	
	public AdvertisingMail() {
		super();
		this.adType = "";
	}
	
	//nondefault constructor
	public AdvertisingMail(double weight, String from_address, String to_address, String adType) {
		super(weight, from_address, to_address);
		this.adType = adType;
	}
	
	public String getAdType() {
		return adType;
	}

	public void setAdType(String adType) {
		this.adType = adType;
	}

	public String toString() {
		return super.toString() + "\nadType: " + this.getAdType();
	}
	
	public double calculatePostage() {
		if(getAdType().equals("Flyer")) {
			// add 0.25 per ounce
			return super.calculatePostage() + this.getWeight() * 0.25;
		} else {
			// add 0.10 per ounce
			return super.calculatePostage() + this.getWeight() * 0.10;
		}
	}
	
	public double calculateInsurance() {
		return 0.0;
	}
	
	public static void main(String args[]) {
		AdvertisingMail ad = new AdvertisingMail(5, "Rutgers Prep", "Jais Home", "Flyer");
		System.out.println(ad);
	}
}
