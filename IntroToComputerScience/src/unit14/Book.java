package unit14;

import java.util.Date;

public class Book {

  private String title;
  private String author;
  private int num_pages;
  private Date published;

  private double cost;

  private boolean isHardcover;

  public Book(
    String title,
    String Aauthor,
    int num_pages,
    Date datePublished,
    double cost,
    boolean isHardCover
  ) {
    this.title = null;
    this.author = null;
    this.num_pages = 0;
    this.published = null;
    this.cost = 0.0;
    this.isHardcover = false;
  }

  public String getTitle() {
    return this.title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getAuthor() {
    return this.author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public int getNum_pages() {
    return this.num_pages;
  }

  public void setNum_pages(int Num_pages) {
    this.num_pages = Num_pages;
  }

  public Date getPublished() {
    return this.published;
  }

  public void setPublished(Date Published) {
    this.published = published;
  }

  public double getCost() {
    return this.cost;
  }

  public void setcost(int cost) {
    this.cost = cost;
  }

  public boolean getisHardcover() {
    return this.isHardcover;
  }

  public void setisHardcover(boolean isHardcover) {
    this.isHardcover = isHardcover;
  }
}
