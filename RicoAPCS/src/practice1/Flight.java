package practice1;

public class Flight {
	
	private Time departureTime, arrivalTime;

	public Flight(Time departureTime, Time arrivalTime) {
		this.departureTime = departureTime;
		this.arrivalTime = arrivalTime;
	}

	public Time getDepartureTime() {
		return departureTime;
	}

	public Time getArrivalTime() {
		return arrivalTime;
	}

	public void setDepartureTime(Time departureTime) {
		this.departureTime = departureTime;
	}

	public void setArrivalTime(Time arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public String toString() {
		return "Flight [departureTime=" + departureTime + ", arrivalTime=" + arrivalTime + "]";
	}
	
	
	
}
