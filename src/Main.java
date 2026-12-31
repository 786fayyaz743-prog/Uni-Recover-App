
import models.Student;
import models.Person;
import services.AuthService;

public class Main {

    public static void main(String[] args) {

        try {
            // Create authentication service
            AuthService auth = new AuthService();

            // Register a student
            Student student = new Student(
                    "Ali",
                    "ali@university.edu",
                    "ST101",
                    "Software Engineering",
                    "3"
            );

            boolean registered =
                    auth.registerUser(student, "test123");

            System.out.println("Registered: " + registered);

            // Save authentication data
            auth.saveToFile("data/auth.dat");

            System.out.println("User data saved!");

            // Load authentication data
            AuthService loadedAuth =
                    AuthService.loadFromFile("data/auth.dat");

            System.out.println("User data loaded!");

            // Login using the loaded data
            Person loggedIn = loadedAuth.login(
                    "ST101", "test123"
            );

            if (loggedIn != null) {
                System.out.println("Login Successful!");
                System.out.println("Name: " + loggedIn.getName());
                System.out.println("Role: " + loggedIn.getRole());
            } else {
                System.out.println("Login Failed!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
