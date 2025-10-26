package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import services.*;
import models.*;

public class AppWindow {
    private JFrame frame;
    private StudentService studentService = new StudentService();
    private InstructorService instructorService = new InstructorService();
    private CourseService courseService = new CourseService();

    public void start() {
        frame = new JFrame("LMS - Course Management");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(6, 1, 10, 10));

        JButton regBtn = new JButton("Register Student");
        JButton loginBtn = new JButton("Instructor Login");
        JButton viewBtn = new JButton("View Courses");
        JButton enrollBtn = new JButton("Enroll in Course");
        JButton exitBtn = new JButton("Exit");

        frame.add(new JLabel("Welcome to LMS", SwingConstants.CENTER));
        frame.add(regBtn);
        frame.add(loginBtn);
        frame.add(viewBtn);
        frame.add(enrollBtn);
        frame.add(exitBtn);

        // Actions
        regBtn.addActionListener(e -> registerStudent());
        loginBtn.addActionListener(e -> instructorLogin());
        viewBtn.addActionListener(e -> viewCourses());
        enrollBtn.addActionListener(e -> enrollStudent());
        exitBtn.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    private void registerStudent() {
        String username = JOptionPane.showInputDialog(frame, "Enter username:");
        String name = JOptionPane.showInputDialog(frame, "Enter name:");
        if (studentService.registerStudent(username, name)) {
            JOptionPane.showMessageDialog(frame, "Student registered successfully!");
        } else {
            JOptionPane.showMessageDialog(frame, "Username already exists!");
        }
    }

    private void instructorLogin() {
        String user = JOptionPane.showInputDialog(frame, "Instructor username:");
        String pass = JOptionPane.showInputDialog(frame, "Password:");
        if (instructorService.login(user, pass)) {
            String course = JOptionPane.showInputDialog(frame, "Enter new course name:");
            courseService.createCourse(course, user);
            JOptionPane.showMessageDialog(frame, "Course created successfully!");
        } else {
            JOptionPane.showMessageDialog(frame, "Invalid credentials!");
        }
    }

    private void viewCourses() {
        StringBuilder sb = new StringBuilder();
        for (Course c : courseService.getAllCourses()) {
            sb.append(c.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(frame, sb.length() > 0 ? sb.toString() : "No courses yet!");
    }

    private void enrollStudent() {
        String user = JOptionPane.showInputDialog(frame, "Enter your username:");
        String courseName = JOptionPane.showInputDialog(frame, "Enter course name:");
        Course c = courseService.getCourse(courseName);
        if (c != null) {
            c.enrollStudent(user);
            JOptionPane.showMessageDialog(frame, "Enrolled successfully!");
        } else {
            JOptionPane.showMessageDialog(frame, "Course not found!");
        }
    }
}
