
package services;

import models.Person;
import java.util.HashMap;
import java.util.Map;

public class AuthService {

    private Map<String, Person> users;
    private Map<String, String> passwords;

    public AuthService() {
        users = new HashMap<>();
        passwords = new HashMap<>();
    }

    // Register a user
    public boolean registerUser(Person person, String password) {

        String id = person.getUniversityId();

        if (users.containsKey(id)) {
            return false;
        }

        users.put(id, person);
        passwords.put(id, password);

        return true;
    }

    // Authenticate user
    public Person login(String universityId, String password) {

        if (users.containsKey(universityId)
                && passwords.get(universityId).equals(password)) {

            return users.get(universityId);
        }

        return null;
    }

    // Check whether a user exists
    public boolean userExists(String universityId) {
        return users.containsKey(universityId);
    }
}
