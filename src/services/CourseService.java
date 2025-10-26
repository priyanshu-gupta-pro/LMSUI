package services;

import models.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private List<Course> courses = new ArrayList<>();

    public void createCourse(String name, String instructor) {
        courses.add(new Course(name, instructor));
    }

    public Course getCourse(String name) {
        for (Course c : courses) {
            if (c.getCourseName().equalsIgnoreCase(name))
                return c;
        }
        return null;
    }

    public List<Course> getAllCourses() {
        return courses;
    }
}
