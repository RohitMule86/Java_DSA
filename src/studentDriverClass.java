import student.*;

public class studentDriverClass {
    public static void main(String[] args) {
        // Create Student object
        Student s1 = new Student();
        s1.addStudent(101, "Rahul Sharma", "B.Sc Computer Science");

        // Create Course object
        Course c1 = new Course();
        c1.addCourse("CS101", "Java Programming", "3 Months");

        // Enroll Student in Course
        Enrollment e1 = new Enrollment();
        e1.enroll(s1, c1);

        // Display all details
        e1.displayEnrollment();

        // Update course for student
        s1.updateCourse("B.Sc Data Science");
        c1.updateDuration("6 Months");

        // Display again after update
        System.out.println("\nAfter Updates:");
        e1.displayEnrollment();
    }
}
