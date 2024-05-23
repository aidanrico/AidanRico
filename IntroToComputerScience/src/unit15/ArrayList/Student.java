package unit15.ArrayList;

import java.util.ArrayList;

public class Student {

  private String name, address, phoneNumber;
  private ArrayList<Course> courses;

  // The Student class only has a non-default constructor
  public Student(String n, String a, String phone, ArrayList<Course> c) {
    this.name = n;
    this.address = a;
    this.phoneNumber = phone;
    this.courses = new ArrayList<>(c); // Ensure a deep copy if Courses are mutable
  }

  // Getter and setter for name
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  // Getter and setter for address
  public String getAddress() {
    return address;
  }

  public void setAddress(String address) {
    this.address = address;
  }

  // Getter and setter for phoneNumber
  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  // Getter and setter for courses
  public ArrayList<Course> getCourses() {
    return new ArrayList<>(courses);
  }

  public void setCourses(ArrayList<Course> courses) {
    this.courses = new ArrayList<>(courses);
  }
}
