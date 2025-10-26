package services;

import models.Instructor;
import java.util.ArrayList;
import java.util.List;

public class InstructorService {
    private List<Instructor> instructors = new ArrayList<>();

    public InstructorService() {
        // Default instructor
        instructors.add(new Instructor("admin", "1234"));
    }

    public boolean login(String username, String password) {
        for (Instructor i : instructors) {
            if (i.login(username, password)) {
                return true;
            }
        }
        return false;
    }
}
