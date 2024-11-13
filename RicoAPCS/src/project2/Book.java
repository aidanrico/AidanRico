package project2;

public class Book extends Object {

	// instance variable
	private String title;
	private String author;
	private String isbn;
	private int count;
	private boolean availability;
	
	// constructor 
	public Book(String title, String author, String isbn, int count, boolean availability) {
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.count = count;
		this.availability = availability;
	}	
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public boolean isAvailability() {
		return availability;
	}
	public void setAvailability(boolean availability) {
		this.availability = availability;
	}

}
