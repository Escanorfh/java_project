import java.util.*;
import java.util.Scanner;

public class StudentManagementSystem {
    private Map<String, Student> students;
    private Scanner scanner;
    private DataStorage dataStorage;

    public StudentManagementSystem() {
        students = new HashMap<>();
        scanner = new Scanner(System.in);
        dataStorage = new DataStorage();

        // تحميل البيانات المخزنة عند البدء
        List<Student> loaded = dataStorage.loadStudents();
        for (Student s : loaded) {
            students.put(s.getId(), s);
        }
        System.out.println("🚀 System started successfully!");
    }

    public void addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            System.out.println("⚠️ Student ID already exists!");
            return;
        }
        students.put(student.getId(), student);
        dataStorage.saveStudents(new ArrayList<>(students.values()));
        System.out.println("✅ Student added successfully!");
    }

    public Student searchById(String id) {
        return students.get(id);
    }

    public boolean deleteStudent(String id) {
        if (students.remove(id) != null) {
            dataStorage.saveStudents(new ArrayList<>(students.values()));
            System.out.println("✅ Student deleted successfully!");
            return true;
        }
        System.out.println("⚠️ Student not found!");
        return false;
    }

    public void addSubjectToStudent(String studentId, Subject subject) {
        Student student = searchById(studentId);
        if (student != null) {
            student.addSubject(subject);
            dataStorage.saveStudents(new ArrayList<>(students.values()));
            System.out.println("✅ Subject added successfully!");
        } else {
            System.out.println("⚠️ Student not found!");
        }
    }

    public void displayStudent(String studentId) {
        Student student = searchById(studentId);
        if (student != null) {
            System.out.println(student);
            student.displaySubjects();
        } else {
            System.out.println("⚠️ Student not found!");
        }
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("📭 No students in the system.");
        } else {
            System.out.println("👥 All Students:");
            for (Student s : students.values()) {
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
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter student name: "); String name = scanner.nextLine();
                        System.out.print("Enter student ID: "); String id = scanner.nextLine();
                        System.out.print("Enter student major: "); String major = scanner.nextLine();
                        addStudent(new Student(name, id, major));
                        break;
                    case 2:
                        System.out.print("Enter student ID: "); id = scanner.nextLine();
                        Student s = searchById(id);
                        System.out.println(s != null ? "Found: " + s : "⚠️ Student not found!");
                        break;
                    case 3:
                        System.out.print("Enter student ID to delete: "); id = scanner.nextLine();
                        deleteStudent(id);
                        break;
                    case 4:
                        System.out.print("Enter student ID: "); id = scanner.nextLine();
                        System.out.print("Enter subject name: "); String subj = scanner.nextLine();
                        System.out.print("Enter subject hours: "); int hrs = scanner.nextInt();
                        System.out.print("Enter subject grade: "); double grd = scanner.nextDouble();
                        scanner.nextLine();
                        try { addSubjectToStudent(id, new Subject(subj, hrs, grd)); }
                        catch (IllegalArgumentException e) { System.out.println("❌ " + e.getMessage()); }
                        break;
                    case 5:
                        System.out.print("Enter student ID: "); id = scanner.nextLine();
                        displayStudent(id);
                        break;
                    case 6:
                        displayAllStudents();
                        break;
                    case 7:
                        running = false;
                        System.out.println("👋 Exiting...");
                        break;
                    default:
                        System.out.println("⚠️ Invalid option!");
                }
            } catch (InputMismatchException e) {
                System.out.println("⚠️ Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        new StudentManagementSystem().run();
    }
}