import java.util.Scanner;
import models.*;
import services.*;
import ui.AppWindow;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new AppWindow().start();
        });
        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();
        InstructorService instructorService = new InstructorService();
        CourseService courseService = new CourseService();

        while (true) {
            System.out.println("\n=== Course Management System ===");
            System.out.println("1. Register Student");
            System.out.println("2. Instructor Login");
            System.out.println("3. View Courses");
            System.out.println("4. Enroll in Course");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter username: ");
                    String u = sc.nextLine();
                    System.out.print("Enter name: ");
                    String n = sc.nextLine();
                    if (studentService.registerStudent(u, n)) {
                        System.out.println(" Registered successfully!");
                    } else {
                        System.out.println("Username already exists!");
                    }
                    break;

                case 2:
                    System.out.print("Instructor username: ");
                    String iu = sc.nextLine();
                    System.out.print("Password: ");
                    String pw = sc.nextLine();
                    if (instructorService.login(iu, pw)) {
                        System.out.println("Login successful!");
                        System.out.print("Enter course name to create: ");
                        String cn = sc.nextLine();
                        courseService.createCourse(cn, iu);
                        System.out.println("Course created: " + cn);
                    } else {
                        System.out.println("Invalid credentials!");
                    }
                    break;

                case 3:
                    System.out.println("\nAvailable Courses:");
                    for (Course c : courseService.getAllCourses()) {
                        System.out.println("- " + c);
                    }
                    break;

                case 4:
                    System.out.print("Enter your username: ");
                    String stuU = sc.nextLine();
                    System.out.print("Enter course name: ");
                    String courseN = sc.nextLine();
                    Course course = courseService.getCourse(courseN);
                    if (course != null) {
                        course.enrollStudent(stuU);
                        System.out.println("🎓 Enrolled successfully!");
                    } else {
                        System.out.println("Course not found!");
                    }
                    break;

                case 0:
                    System.out.println(" Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
