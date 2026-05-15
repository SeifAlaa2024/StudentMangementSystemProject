import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        StudentManagementSystem sms = new StudentManagementSystem();

        boolean running = true;

        while (running) {

            System.out.println("\n===== Student Management System =====");

            System.out.println("1. Add Student");
            System.out.println("2. Add Subject to Student");
            System.out.println("3. Display Student Information");
            System.out.println("4. Calculate Student GPA");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            int choice = input.nextInt();

            input.nextLine(); // consume newline

            switch (choice) {

                // Add Student
                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = input.nextInt();

                    input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Major: ");
                    String major = input.nextLine();

                    sms.addStudent(new Student(id, name, major));

                    break;

                // Add Subject To Student
                case 2:

                    System.out.print("Enter Student ID: ");
                    int sid = input.nextInt();

                    input.nextLine();

                    Student s = sms.findStudent(sid);

                    if (s != null) {

                        System.out.print("Enter Subject Name: ");
                        String subName = input.nextLine();

                        System.out.print("Enter Credit Hours: ");
                        int credits = input.nextInt();

                        System.out.print("Enter Grade (0-100): ");
                        double grade = input.nextDouble();

                        input.nextLine();

                        // Grade Validation
                        if (grade < 0 || grade > 100) {

                            System.out.println("Invalid grade. Enter 0-100 only.");
                        }

                        // Check Duplicate Subject
                        else if (s.hasSubject(subName)) {

                            System.out.println("Error: Subject already exists.");
                        }

                        else {

                            s.addSubject(new Subject(subName, credits, grade));

                            System.out.println("Subject added successfully.");
                        }

                    } else {

                        System.out.println("Student not found.");
                    }

                    break;

                // Display Student Information
                case 3:

                    System.out.print("Enter Student ID: ");

                    int dispId = input.nextInt();

                    Student disp = sms.findStudent(dispId);

                    if (disp != null) {

                        disp.displayStudentInfo();

                    } else {

                        System.out.println("Student not found.");
                    }

                    break;

                // Calculate GPA
                case 4:

                    System.out.print("Enter Student ID: ");

                    int gpaId = input.nextInt();

                    Student gpaStudent = sms.findStudent(gpaId);

                    if (gpaStudent != null) {

                        System.out.println("Student: " +
                                gpaStudent.getName() +
                                " | GPA: " +
                                gpaStudent.calculateGPA());

                    } else {

                        System.out.println("Student not found.");
                    }

                    break;

                // Display All Students
                case 5:

                    sms.displayAllStudents();

                    break;

                // Exit
                case 6:

                    running = false;

                    System.out.println("Exiting system...");

                    break;

                default:

                    System.out.println("Invalid choice. Try again.");
            }
        }

        input.close();
    }
}