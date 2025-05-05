package ap20212024;

public class Textbook extends Book {
    private int editionNumber;

    public Textbook(String title, double price, int editionNumber) {
        super(title, price);
        this.editionNumber = editionNumber;
    }

    public int getEditionNumber() {
        return editionNumber;
    }

    public void setEditionNumber(int editionNumber) {
        this.editionNumber = editionNumber;
    }

    @Override
    public String getBookInfo() {
        return super.getBookInfo() + " Edition: " + editionNumber;
    }

    public boolean canSubstituteFor(Textbook other) {
        return this.getTitle().equals(other.getTitle()) && this.editionNumber >= other.editionNumber;
    }

    public static void main(String[] args) {
        Textbook bio2015 = new Textbook("Biology", 49.75, 2);
        Textbook bio2020 = new Textbook("Biology", 55.00, 3);

        System.out.println(bio2015.getBookInfo());
        System.out.println(bio2020.getBookInfo());
      
    }
}