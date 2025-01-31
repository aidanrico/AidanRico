package unit9;

public class JunkMail extends AdvertisingMail {
	private int junkScore;

	public JunkMail() {
		super();
		this.junkScore = 1;
	}
	
	//nondefault constructor
	public JunkMail(double weight, String from_address, String to_address) {
		
	}
	
}
