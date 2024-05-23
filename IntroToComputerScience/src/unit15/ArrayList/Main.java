package unit15.ArrayList;

import java.util.ArrayList;

public class Main {

  public static void main(String[] args) {
    Teacher james = new Teacher("James");
    Teacher carol = new Teacher("Carol");

    Course physics = new Course("Physics", 1, james);
    Course chemistry = new Course("Chemistry", 1, james);
    Course music = new Course("Music", 1, james);
    Course biology = new Course("Biology", 1, james);
    Course computer = new Course("Computer Science", 1, carol);
    Course calculus = new Course("Calculus BC", 1, carol);
    Course spanish = new Course("Spanish", 1, carol);

    //String n, String a, String phone, ArrayList<Course> courses
    ArrayList<Course> kenCourses = new ArrayList<Course>();
    kenCourses.add(physics);
    kenCourses.add(chemistry);
    kenCourses.add(biology);
    kenCourses.add(music);
    kenCourses.add(computer);
    kenCourses.add(calculus);
    Student ken = new Student(
      "Ken",
      "13 West Ave, Bigtown NJ 08745",
      "7325621234",
      kenCourses
    );

    ArrayList<Course> jenCourses = new ArrayList<Course>();
    jenCourses.add(physics);
    jenCourses.add(chemistry);
    jenCourses.add(music);
    Student jen = new Student(
      "Jen",
      "12 Oak Drive, Smalltown NJ 08772",
      "8091234567",
      jenCourses
    );

    ArrayList<Course> benCourses = new ArrayList<Course>();
    benCourses.add(spanish);
    benCourses.add(biology);
    benCourses.add(music);
    benCourses.add(computer);
    benCourses.add(calculus);
    Student ben = new Student(
      "Ben",
      "210 Tree Ave, MediumTown, NJ 09887",
      "",
      benCourses
    );

    ArrayList<Course> penCourses = new ArrayList<Course>();
    penCourses.add(physics);
    penCourses.add(chemistry);
    penCourses.add(spanish);
    penCourses.add(computer);
    penCourses.add(calculus);
    Student pen = new Student(
      "Pen",
      "344 High Street, Jupiter, NJ 07739",
      "",
      penCourses
    );

    //Information Look Up

    InformationLookUp lookup = new InformationLookUp();

    //1. Update course names
    String courseNames[] = {
      "AP Physics",
      "AP Biology",
      "AP Computer Science",
      "AP Calculus BC",
    };
    ArrayList<Course> courses = new ArrayList<Course>();
    courses.add(physics);
    courses.add(biology);
    courses.add(computer);
    courses.add(calculus);

    ArrayList<Course> updatedCourses = lookup.updateCourseName(
      courses,
      courseNames
    );
    System.out.println("Updated Course Names");
    for (int i = 0; i < updatedCourses.size(); i++) {
      Course course = updatedCourses.get(i);
      System.out.println(
        course.getCourseName() +
        " " +
        course.getSection() +
        " " +
        course.getTeacher().getName()
      );
    }

    //2. Find all student teachers

    ArrayList<Teacher> kenTeachers = lookup.getStudentTeachers(ken);
    System.out.println("Ken Teachers");
    for (int i = 0; i < kenTeachers.size(); i++) {
      System.out.println(kenTeachers.get(i).getName());
    }

    //3. Student taught by teacher
    ArrayList<Student> students = new ArrayList<Student>();
    students.add(ken);
    students.add(jen);
    students.add(ben);
    students.add(pen);
    ArrayList<Student> studentsTaughtByJames = lookup.getStudentsTaughtByTeacher(
      students,
      james
    );
    ArrayList<Student> studentsTaughtByCarol = lookup.getStudentsTaughtByTeacher(
      students,
      carol
    );

    System.out.println("Students taught by James");
    for (int i = 0; i < studentsTaughtByJames.size(); i++) {
      System.out.println(studentsTaughtByJames.get(i).getName());
    }

    System.out.println("Students taught by Carol");
    for (int i = 0; i < studentsTaughtByCarol.size(); i++) {
      System.out.println(studentsTaughtByCarol.get(i).getName());
    }
  }
}
