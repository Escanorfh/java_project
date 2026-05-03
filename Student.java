import java.util.ArrayList;

public class Student {
    private String name;
    private String id;
    private String major;
    private ArrayList<Subject> subjects;

    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.subjects = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public void addSubject(Subject subject) {
        subjects.add(subject);
    }

    public double calculateGPA() {
        if (subjects.isEmpty()) return 0.0;
        double totalPoints = 0.0;
        int totalHours = 0;
        for (Subject s : subjects) {
            totalPoints += getGradePoint(s.getGrade()) * s.getHours();
            totalHours += s.getHours();
        }
        return totalHours == 0 ? 0.0 : totalPoints / totalHours;
    }

    private double getGradePoint(double grade) {
        if (grade >= 90) return 4.0;
        else if (grade >= 80) return 3.0;
        else if (grade >= 70) return 2.0;
        else if (grade >= 60) return 1.0;
        else return 0.0;
    }

    public void displaySubjects() {
        if (subjects.isEmpty()) {
            System.out.println("No subjects enrolled.");
        } else {
            System.out.println("Subjects:");
            for (Subject s : subjects) {
                System.out.println(s);
            }
        }
    }

    @Override
    public String toString() {
        return "Student: " + name + ", ID: " + id + ", Major: " + major + ", GPA: " + String.format("%.2f", calculateGPA());
    }
}