package student;

public class Course {
    String courseCode;
    String courseName;
    String courseDuration;

    // Method to add course
    public void addCourse(String code, String name, String duration) {
        this.courseCode = code;
        this.courseName = name;
        this.courseDuration = duration;
    }

    // Method to display course
    public void displayCourse() {
        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Duration: " + courseDuration);
    }

    // Method to update course duration
    public void updateDuration(String newDuration) {
        this.courseDuration = newDuration;
        System.out.println("Duration updated to: " + newDuration);
    }
}
