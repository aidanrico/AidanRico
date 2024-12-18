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
		catalog = this.getBooks("catalog.txt");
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
	
	//addBook:- adds a book to the library
	public boolean addBook(Book book) {
		boolean bookAdded = false;
		
		// add the book to the catalog & change bookAdded to true
		if(book.getCount() <= 0)
			this.updateAvailability(book.getIsbn(), false);
		
		Book b = this.searchByISBN(book.getIsbn());
		
		if (b == null) {
			// add the book to the catalog
			catalog.put(book.getIsbn(), book);
			bookAdded = true;
		} else {
			// book exists - increment the book's count and make it available
			b.setCount(book.getCount()+1);
			b.setAvailability(true);
			bookAdded = true;
		}
		this.saveCatalog();
		return bookAdded;
	}
	
	//getBooks:- gets all the books in the library
	public HashMap<String, Book> getBooks(String filename) {
		try {
			Reader reader = new Reader("src/project2/", "catalog.txt");
			ArrayList<String> bookList = reader.getList();
			//isbn:title,author,count,isAvailable
			
			for(String s : bookList) {
				int colonIndex = s.indexOf(":");
				String isbn = s.substring(0, colonIndex);
				String bookInfo = s.substring(colonIndex + 1);
				String bookData[] = bookInfo.split(",");
				String title = bookData[0].trim();
				String author = bookData[1].trim();
				int count = Integer.parseInt(bookData[2].trim());
				String isAvailableString = bookData[3].trim();
				
				// ternary operator
				boolean isAvailable = isAvailableString.equals("true")  ? true : false;
				
				Book book = new Book(title, author, isbn, count, isAvailable);
				this.addBook(book);
			}
		} catch(Exception error) {
			error.printStackTrace();
		}
		return catalog;
	}
	
	//checkout:- checks out a book from the library (EC)
	// Book is NOT NULL
	public boolean checkout(Book book) {
		//EC: We dont have the book at all - Make sure it exists
		
		if (book == null) {
			return false;
		}
		
		if(book.getCount() > 0) {
			book.setCount(book.getCount() - 1);
			if (book.getCount() <=0 )
				this.updateAvailability(book.getIsbn(), false);
			
			this.saveCatalog();
			return true;
		}
		
		return false;
	}
	
	//Main method and AI to get the application working
	public static void main(String args[]) {
		LibraryCatalog catalog = new LibraryCatalog();
		System.out.println(catalog.getCatalog());
	}
}
