package unit15;

import java.util.ArrayList;

public class Artist {
	private String name;
	private String dob;
	
	private ArrayList<Song> songs;
	
	public Artist(String name, String dob) {
		this.name = name;
		this.dob = dob;
		songs = new ArrayList<Song>();
	}
	
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getDob() {
		return this.dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	
	public ArrayList getSongs() {
		return this.songs;
	}
	public void addSong(Song song) {
		songs.add(song);
	}
}
