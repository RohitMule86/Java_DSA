package student;

public class Student {
    int studentID;
    String studentName;
    String course;

    // Method to add student details
    public void addStudent(int id, String name, String course) {
        this.studentID = id;
        this.studentName = name;
        this.course = course;
    }

    // Method to display student details
    public void displayStudent() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Student Name: " + studentName);
        System.out.println("Course: " + course);
    }

    // Method to update course
    public void updateCourse(String newCourse) {
        this.course = newCourse;
        System.out.println("Course updated to: " + newCourse);
    }
}
