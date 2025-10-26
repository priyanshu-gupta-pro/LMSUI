package models;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String courseName;
    private String instructor;
    private List<String> enrolledStudents = new ArrayList<>();

    public Course(String courseName, String instructor) {
        this.courseName = courseName;
        this.instructor = instructor;
    }

    public String getCourseName() {
        return courseName;
    }

    public void enrollStudent(String studentUsername) {
        if (!enrolledStudents.contains(studentUsername)) {
            enrolledStudents.add(studentUsername);
        }
    }

    @Override
    public String toString() {
        return courseName + " (Instructor: " + instructor + ")";
    }
}
