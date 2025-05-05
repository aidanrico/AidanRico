package practice1;

public class Time {
	// 24-hour time
	private int hours, minutes;
	
	//constructor
	public Time(int hours, int minutes) {
		this.hours = hours;
		this.minutes = minutes;
	}

	public int getHours() {
		return hours;
	}

	public int getMinutes() {
		return minutes;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}

	public void setMinutes(int minutes) {
		this.minutes = minutes;
	}

	public int minutesUntil(Time other) {
		int thisTimeInMinutes = this.getHours() * 60 + this.getMinutes();
		int otherTimeInMinutes = other.getHours() * 60 + other.getMinutes();
		return otherTimeInMinutes - thisTimeInMinutes;
	}

	public String toString() {
		return "Time [hours=" + hours + ", minutes=" + minutes + "]";
	}
	
	
}
