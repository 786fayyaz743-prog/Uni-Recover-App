
import models.Student;
import models.Admin;
import models.Person;
import services.AuthService;

public class Main {

    public static void main(String[] args) {

        AuthService authService = new AuthService();

        Student student = new Student(
                "Ali",
                "ali@university.edu",
                "ST101",
                "Software Engineering",
                "3rd"
        );

        Admin admin = new Admin(
                "Ahmed",
                "admin@university.edu",
                "AD101",
                "Super Admin"
        );

        // Register demo users
        authService.registerUser(student, "12345");
        authService.registerUser(admin, "admin123");

        // Test student login
        Person user1 = authService.login("ST101", "12345");

        if (user1 != null) {
            System.out.println("Login successful!");
            System.out.println("Name: " + user1.getName());
            System.out.println("Role: " + user1.getRole());
        } else {
            System.out.println("Invalid login!");
        }

        // Test incorrect password
        Person user2 = authService.login("ST101", "wrong");

        if (user2 == null) {
            System.out.println("Incorrect password rejected.");
        }
    }
}
