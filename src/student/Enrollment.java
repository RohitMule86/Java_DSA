package student;

import java.util.Date;

public class Enrollment {
    Student student;
    Course course;
    Date enrollmentDate;

    // Method to enroll a student in a course
    public void enroll(Student s, Course c) {
        this.student = s;
        this.course = c;
        this.enrollmentDate = new Date();  // Current date
    }

    // Display enrollment details
    public void displayEnrollment() {
        System.out.println("Enrollment Details:");
        student.displayStudent();
        course.displayCourse();
        System.out.println("Enrollment Date: " + enrollmentDate);
    }
}
