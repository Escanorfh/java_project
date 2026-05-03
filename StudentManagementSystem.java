import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {
    private ArrayList<Student> students;
    private Scanner scanner;

    public StudentManagementSystem() {
        students = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public Student searchById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    public boolean deleteStudent(String id) {
        Student student = searchById(id);
        if (student != null) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
            return true;
        } else {
            System.out.println("Student not found!");
            return false;
        }
    }

    public void addSubjectToStudent(String studentId, Subject subject) {
        Student student = searchById(studentId);
        if (student != null) {
            student.addSubject(subject);
            System.out.println("Subject added to student successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    public void displayStudent(String studentId) {
        Student student = searchById(studentId);
        if (student != null) {
            System.out.println(student);
            student.displaySubjects();
        } else {
            System.out.println("Student not found!");
        }
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
        } else {
            System.out.println("All Students:");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    public void showMenu() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. Search Student by ID");
        System.out.println("3. Delete Student");
        System.out.println("4. Add Subject to Student");
        System.out.println("5. Display Student Info");
        System.out.println("6. Display All Students");
        System.out.println("7. Exit");
        System.out.print("Choose an option: ");
    }

    public void run() {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter student ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter student major: ");
                    String major = scanner.nextLine();
                    addStudent(new Student(name, id, major));
                    break;
                case 2:
                    System.out.print("Enter student ID: ");
                    id = scanner.nextLine();
                    Student student = searchById(id);
                    if (student != null) {
                        System.out.println("Found: " + student);
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;
                case 3:
                    System.out.print("Enter student ID to delete: ");
                    id = scanner.nextLine();
                    deleteStudent(id);
                    break;
                case 4:
                    System.out.print("Enter student ID: ");
                    id = scanner.nextLine();
                    System.out.print("Enter subject name: ");
                    String subjName = scanner.nextLine();
                    System.out.print("Enter subject hours: ");
                    int hours = scanner.nextInt();
                    System.out.print("Enter subject grade: ");
                    double grade = scanner.nextDouble();
                    scanner.nextLine(); // consume newline
                    try {
                        addSubjectToStudent(id, new Subject(subjName, hours, grade));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 5:
                    System.out.print("Enter student ID: ");
                    id = scanner.nextLine();
                    displayStudent(id);
                    break;
                case 6:
                    displayAllStudents();
                    break;
                case 7:
                    running = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.run();
    }
}