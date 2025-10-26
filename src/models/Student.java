package models;

public class Student {
    private String username;
    private String name;

    public Student(String username, String name) {
        this.username = username;
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Student: " + name + " (" + username + ")";
    }
}
