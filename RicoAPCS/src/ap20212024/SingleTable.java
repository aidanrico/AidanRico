package ap20212024;

public class SingleTable {
	private int numSeats, height;
	private double viewQuality;
	
	
	public SingleTable(int numSeats, int height, double viewQuality)
	{
		this.numSeats = numSeats;
		this.height = height;
		this.viewQuality = viewQuality;
	}
	
	
	public int getNumSeats()
	{
		return this.numSeats;
	}
	
	
	public int getHeight()
	{
		return this.height;
	}
	
	
	public double getViewQuality()
	{
		return this.viewQuality;
	}
	
	public void setViewQuality(double value)
	{
		this.viewQuality = value;
	}
}
