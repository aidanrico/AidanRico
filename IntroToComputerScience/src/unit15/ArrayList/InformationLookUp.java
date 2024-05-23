package unit15.ArrayList;

import java.util.ArrayList;

public class InformationLookUp {

  public ArrayList<Course> updateCourseName(
    ArrayList<Course> courses,
    String[] courseNames
  ) {
    for (int i = 0; i < courses.size(); i++) {
      courses.get(i).setCourseName(courseNames[i]);
    }

    return courses;
  }

  //Complete the method that takes in a student

  //and returns all of the student's teachers. - Done

  public ArrayList<Teacher> getStudentTeachers(Student s) {
    ArrayList<Teacher> teachers = new ArrayList<>();

    ArrayList<Course> courses = s.getCourses();

    int index = 0;

    while (index < courses.size()) {
      Teacher teacher = courses.get(index).getTeacher();

      teachers.add(teacher);

      index++;
    }

    return teachers;
  }

  // Complete the method that takes in a non-empty list of students and

  // a teacher. The method traverses the list of students and uses the

  // getStudentTeachers method

  // to find and return the list of students who are taught by the teacher. [6 points] - Done

  public ArrayList<Student> getStudentsTaughtByTeacher(
    ArrayList<Student> students,
    Teacher teacher
  ) {
    ArrayList<Student> studentsTaughtByTeacher = new ArrayList<>();

    for (int i = 0; i < students.size(); i++) {
      Student student = students.get(i);

      ArrayList<Teacher> studentTeachers = getStudentTeachers(student);

      for (int j = 0; j < studentTeachers.size(); j++) {
        Teacher studentTeacher = studentTeachers.get(j);

        if (studentTeacher.equals(teacher)) {
          studentsTaughtByTeacher.add(student);

          break;
        }
      }
    }

    return studentsTaughtByTeacher;
  }
}
