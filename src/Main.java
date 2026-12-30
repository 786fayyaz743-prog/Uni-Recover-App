
import models.Person;
import models.Student;
import models.Admin;

public class Main {

    public static void main(String[] args) {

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

        Person p1 = student;
        Person p2 = admin;

        System.out.println("Student: " + p1.getRole());
        System.out.println("Admin: " + p2.getRole());
    }
}
