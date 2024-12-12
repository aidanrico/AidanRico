package project2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/*
 * Hashmap notes
 * 
 * key-> value or key:value
 * ISBN-> Book or ISBN : book
 */

public class LibraryCatalog {

	private HashMap<String, Book> catalog;
	
	public LibraryCatalog() {
		catalog = new HashMap<String, Book>();
	}
	
	public HashMap<String, Book> getCatalog() {
		return catalog;
	}
	
	//search by ISBN
	public Book searchByISBN(String isbn) {
		//return catalog.get(isbn);
		
		Set<String> isbnSet = catalog.keySet();
		for(String ISBN : isbnSet) {
			Book book = catalog.get(ISBN);
			if(book.getIsbn().equals(isbn)) return book;
		}
		return null;
	}
	
	//search by Title
	public ArrayList<Book> searchByTitle(String title) {
		ArrayList<Book> books = new ArrayList<Book>();
		
		Set<String> titleSet = catalog.keySet();
		for(String ISBN : titleSet) {
			Book book = catalog.get(ISBN);
		    if(book.getTitle().equals(title)) books.add(book);
		}
		return books;
	}
	
	//search by Author
	public ArrayList<Book> searchByAuthor(String author) {
		ArrayList<Book> books = new ArrayList<Book>();
		
	    Set<String> authorSet = catalog.keySet();
	    for(String ISBN : authorSet) {
	        Book book = catalog.get(ISBN);
	        if(book.getAuthor().equals(author)) books.add(book);
	    }
	    return books;
		
	}
	
	//deep logic using boolean variables - error in availability
	public boolean updateAvailability(String isbn, boolean availability) {
		Book book = this.searchByISBN(isbn);
		
		if(book != null) {
			if(book.isAvailable() && book.getCount() <=0 && availability == false) {
				book.setCount(0);
				book.setAvailability(availability);
				return true;
			} else if(!book.isAvailable() && book.getCount() > 0 && availability == true) {
				book.setAvailability(availability); // true
				return true;
			}
		}
		return false;
	}
	
	// save catalog
	public void saveCatalog() {
		try {
			Writer writer = new Writer("src/project2/", "catalog.txt");
			String catalogString = "";
			Set<String> keys = catalog.keySet();
			for(String key: keys) {
				Book book = catalog.get(key);
				//redundancy check
				if(book.getCount() <= 0)
					this.updateAvailability(book.getIsbn(), false);
				else
					this.updateAvailability(key, true);
				
				catalogString += book.getIsbn() + ": " + book.getTitle()
				+ ", " + book.getAuthor() + ", " + book.getCount()
				+ ", " + book.isAvailable() + "\n";
				
 			}
			
			writer.writeToFile(catalogString); //saved all the books
		} catch (Exception error) {
			error.printStackTrace();
		}
	}
}
