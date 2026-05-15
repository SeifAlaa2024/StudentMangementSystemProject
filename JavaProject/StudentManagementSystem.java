import java.util.ArrayList;

public class StudentManagementSystem {

    private ArrayList<Student> students;

    // Constructor
    public StudentManagementSystem() {

        students = new ArrayList<>();
    }

    // Add New Student
    public void addStudent(Student student) {

        // Check if ID already exists
        if (findStudent(student.getId()) != null) {

            System.out.println("Error: Student ID already exists.");

        } else {

            students.add(student);

            System.out.println("Student added successfully!");
        }
    }

    // Find Student By ID
    public Student findStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {

                return s;
            }
        }

        return null;
    }

    // Display All Students
    public void displayAllStudents() {

        System.out.println("All Students:");

        for (Student s : students) {

            System.out.println("- " +
                    s.getName() +
                    " (ID: " +
                    s.getId() + ")");
        }
    }
}