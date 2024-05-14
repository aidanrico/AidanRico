package unit13;

public class Student {
    private String name;
    private double semester1Grade;
    private double semester2Grade;

    public Student(String name, double semester1Grade, double semester2Grade) {
        this.name = name;
        this.semester1Grade = semester1Grade;
        this.semester2Grade = semester2Grade;
    }

    public String getName() {
        return name;
    }

    public double getAverage() {
        return (semester1Grade + semester2Grade) / 2;
    }

    public String getLetterGrade() {
        double average = getAverage();
        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public String getGPA() {
        double average = getAverage();
        if (average >= 90) {
            return "4.0";
        } else if (average >= 80) {
            return "3.0";
        } else if (average >= 70) {
            return "2.0";
        } else if (average >= 60) {
            return "1.0";
        } else {
            return "0.0";
        }
    }
}
