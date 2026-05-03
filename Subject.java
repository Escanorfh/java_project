public class Subject {
    private String name;
    private int hours;
    private double grade;

    public Subject(String name, int hours, double grade) {
        this.name = name;
        this.hours = hours;
        setGrade(grade); // Use setter for validation
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            this.grade = grade;
        } else {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
    }

    public String getGradeLetter() {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }

    @Override
    public String toString() {
        return "Subject: " + name + ", Hours: " + hours + ", Grade: " + grade + " (" + getGradeLetter() + ")";
    }
}