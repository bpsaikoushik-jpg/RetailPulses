package auth;

import java.util.HashMap;

public class AuthService {

    private HashMap<String, User> users = new HashMap<>();

    public AuthService() {
        users.put("admin", new User("admin", "admin123", "ADMIN"));
        users.put("cashier", new User("cashier", "cash123", "CASHIER"));
    }

    public User login(String username, String password) {
        if (users.containsKey(username)) {
            User u = users.get(username);
            if (u.getPassword().equals(password))
                return u;
        }
        return null;
    }
}
