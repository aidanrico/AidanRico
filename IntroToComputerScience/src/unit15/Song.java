package unit15;

public class Song {
	private String title;
	private int duration; //secs
	private String date;
	private String genre;
	
	public Song(String title, int duration, String date, String genre) {
		this.title = title;
		this.duration = duration;
		this.date = date;
		this.genre = genre;
	}
	
	public String getTitle() {
		return this.title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	
	public int getDuration() {
		return this.duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	
	public String getDate() {
		return this.date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
	public String getGenre() {
		return this.genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
}
