package practice1;

import java.util.*;

public class Trip {

	private ArrayList<Flight> flights;
	
	public Trip(ArrayList<Flight> flights) {
		this.flights = flights;
	}

	public ArrayList<Flight> getFlights() {
		return flights;
	}

	public void setFlights(ArrayList<Flight> flights) {
		this.flights = flights;
	}

	public String toString() {
		return "Trip [flights=" + flights + "]";
	}
	
	//getDuration (a)
	public int getDuration() {
		if (flights.size() > 0) {
			//get 
			int lastIndex = flights.size() - 1;
			Time departure = flights.get(0).getDepartureTime();
			Time arrival = flights.get(lastIndex).getArrivalTime();
			return departure.minutesUntil(arrival);
		}
		return 0;
	}
	
	
	//getShortestLayover (b)
	public int getShortestLayover() {
		if (flights.size() >= 2) {
			int shortestLayover = Integer.MAX_VALUE;
			for(int i = 0; i < flights.size() - 1; i++) {
				Time arrival = flights.get(i).getArrivalTime();
				Time departure = flights.get(i + 1).getDepartureTime();
				
				int layover = departure.minutesUntil(arrival);
				if (layover < shortestLayover) {
					shortestLayover = layover;
				}
			}
			return shortestLayover;
		}
		return -1;
	}
	
	
}
