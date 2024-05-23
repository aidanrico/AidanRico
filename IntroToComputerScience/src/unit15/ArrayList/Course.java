package unit15.ArrayList;

public class Course {

  private String courseName;
  private int section;
  private Teacher teacher;

  // The Course class only has a non-default constructor
  // Complete the non-default constructor [3 points]
  public Course(String name, int section, Teacher t) {
    this.courseName = name;
    this.section = section;
    this.teacher = t;
  }

  // Write the getter and setter for each instance variable [6 points]

  public String getCourseName() {
    return courseName;
  }

  public void setCourseName(String courseName) {
    this.courseName = courseName;
  }

  public int getSection() {
    return section;
  }

  public void setSection(int section) {
    this.section = section;
  }

  public Teacher getTeacher() {
    return teacher;
  }

  public void setTeacher(Teacher teacher) {
    this.teacher = teacher;
  }
}
