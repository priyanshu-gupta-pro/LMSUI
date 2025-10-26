package services;

import models.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public boolean registerStudent(String username, String name) {
        for (Student s : students) {
            if (s.getUsername().equals(username)) {
                return false; // duplicate
            }
        }
        students.add(new Student(username, name));
        return true;
    }

    public List<Student> getAllStudents() {
        return students;
    }
}
