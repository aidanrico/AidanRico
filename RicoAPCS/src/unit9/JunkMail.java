package unit9;

public class JunkMail extends AdvertisingMail {
	private Integer junkScore; 

	// Default constructor
	public JunkMail() {
		super();
		this.junkScore = 1;
	}
	
	// Non-default constructor
	public JunkMail(double weight, String from_address, String to_address, String adType, int junkScore) 
	{
		super(weight, from_address, to_address, adType); // Call superclass constructor
		this.junkScore = junkScore;
	}

	public int getJunkScore() {
		return junkScore;
	}

	public void setJunkScore(int junkScore) {
		this.junkScore = junkScore;
	}
	
	public String toString() {
		return super.toString() + "\njunkScore: " + this.getJunkScore();
	}
	
	public double calculatePostage() {
		return super.calculatePostage() + (junkScore * 0.05);
	}
	
	public static void main(String args[]) {
		JunkMail junk = new JunkMail(3.0, "Rutgers Prep", "Jais Home", "Flyer", 5);
		System.out.println(junk.toString());
		System.out.println("Calculated Postage: $" + junk.calculatePostage());
	}
	
}