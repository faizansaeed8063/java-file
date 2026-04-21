import java.util.ArrayList;
import java.util.List;

class Student {
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

public class StudentManager {

    private static List<Student> students = new ArrayList<>();

    public static void addStudent(Student s) {
        students.add(s);
    }

    public static void displayAllStudents() {
        for (Student s : students) {
            s.display();
        }
    }

    public static double calculateAverage() {
        double sum = 0;
        for (Student s : students) {
            sum += s.getMarks();
        }
        return sum / students.size(); // potential divide-by-zero issue
    }

    public static void main(String[] args) {
        addStudent(new Student(1, "Ali", 85.5));
        addStudent(new Student(2, "Ahmed", 78.0));
        addStudent(new Student(3, "Sara", 92.3));

        displayAllStudents();

        System.out.println("Average Marks: " + calculateAverage());

        // Intentional bad practice for Codacy
        int unusedVariable = 10;

        if (true == true) { // unnecessary comparison
            System.out.println("Program executed successfully.");
        }
    }
}
