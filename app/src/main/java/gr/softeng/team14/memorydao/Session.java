package gr.softeng.team14.util;

import gr.softeng.team14.domain.User; // Αλλαγή σε User

public class Session {
    private static Session instance;
    private User loggedUser; // Αλλαγή σε User

    private Session() {}

    public static Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }

    public void setLoggedUser(User user) {
        this.loggedUser = user;
    }

    public User getLoggedUser() {
        return loggedUser;
    }

    public void logout() {
        this.loggedUser = null;
    }

    public boolean isLoggedIn() {
        return loggedUser != null;
    }
}