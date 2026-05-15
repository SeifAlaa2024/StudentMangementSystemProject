import java.util.ArrayList;

public class Student {

    private int id;
    private String name;
    private String major;
    private ArrayList<Subject> subjects;

    // Constructor
    public Student(int id, String name, String major) {

        this.id = id;
        this.name = name;
        this.major = major;

        // Create empty subjects list
        this.subjects = new ArrayList<>();
    }

    // Add Subject To Student
    public void addSubject(Subject subject) {

        subjects.add(subject);
    }

    // Check if subject already exists
    public boolean hasSubject(String subjectName) {

        for (Subject s : subjects) {

            if (s.getSubjectName().equalsIgnoreCase(subjectName)) {

                return true;
            }
        }

        return false;
    }

    // Display Student Info
    public void displayStudentInfo() {

        System.out.println("ID: " + id +
                " | Name: " + name +
                " | Major: " + major);

        System.out.println("Subjects:");

        for (Subject s : subjects) {

            System.out.println("- " +
                    s.getSubjectName() +
                    " | Grade: " +
                    s.getGrade() +
                    " | Credit Hours: " +
                    s.getCreditHours());
        }
    }

    // Calculate GPA
    // GPA = Σ(grade × creditHours) / Σ(creditHours)

    public double calculateGPA() {

        double totalPoints = 0;
        int totalCredits = 0;

        for (Subject s : subjects) {

            double gradePoint;

            // Convert numeric grade to GPA points
            if (s.getGrade() >= 90) {

                gradePoint = 4.0;

            } else if (s.getGrade() >= 80) {

                gradePoint = 3.0;

            } else if (s.getGrade() >= 70) {

                gradePoint = 2.0;

            } else if (s.getGrade() >= 60) {

                gradePoint = 1.0;

            } else {

                gradePoint = 0.0;
            }

            totalPoints += gradePoint * s.getCreditHours();

            totalCredits += s.getCreditHours();
        }

        if (totalCredits == 0) {

            return 0;
        }

        return totalPoints / totalCredits;
        }

        // Getters
        public int getId() {

            return id;
        }

    public String getName() {

        return name;
    }
}