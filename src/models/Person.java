
package models;

public abstract class Person implements java.io.Serializable {

    private String name;
    private String email;
    private String universityId;

    public Person(String name, String email, String universityId) {
        this.name = name;
        this.email = email;
        this.universityId = universityId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getUniversityId() {
        return universityId;
    }

    public abstract String getRole();
}
