
package models;

public class Admin extends Person {

    private String adminLevel;

    public Admin(String name, String email,
                 String universityId, String adminLevel) {

        super(name, email, universityId);

        this.adminLevel = adminLevel;
    }

    public String getAdminLevel() {
        return adminLevel;
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}

