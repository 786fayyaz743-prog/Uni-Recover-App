
package models;

public class Student extends Person {

    private String department;
    private String semester;

    public Student(String name, String email,
                   String universityId,
                   String department, String semester) {

        super(name, email, universityId);

        this.department = department;
        this.semester = semester;
    }

    public String getDepartment() {
        return department;
    }

    public String getSemester() {
        return semester;
    }

    @Override
    public String getRole() {
        return "Student";
    }
}

