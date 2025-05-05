package ap20212024;

public class Book {
    /** The title of the book */
    private String title;
    /** The price of the book */
    private double price;

    /** Creates a new Book with given title and price */
    public Book(String bookTitle, double bookPrice) {
        this.title = bookTitle;
        this.price = bookPrice;
    }

    /** Returns the title of the book */
    public String getTitle() {
        return title;
    }

    /** Sets the title of the book */
    public void setTitle(String title) {
        this.title = title;
    }

    /** Returns the price of the book */
    public double getPrice() {
        return price;
    }

    /** Sets the price of the book */
    public void setPrice(double price) {
        this.price = price;
    }

    /** Returns a string containing the title and price of the Book */
    public String getBookInfo() {
        return title + " - " + price;
    }
}