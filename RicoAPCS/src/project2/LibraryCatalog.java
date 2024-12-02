package project2;

import java.util.*;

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
}
