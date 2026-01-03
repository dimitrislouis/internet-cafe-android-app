package gr.softeng.team14.util;

import gr.softeng.team14.domain.Customer;

public class Session {
    private static Session instance;
    private Customer loggedCustomer;

    private Session() {}

    public static Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }

    public void setLoggedCustomer(Customer customer) {
        this.loggedCustomer = customer;
    }

    public Customer getLoggedCustomer() {
        return loggedCustomer;
    }

    public void logout() {
        this.loggedCustomer = null;
    }

    public boolean isLoggedIn() {
        return loggedCustomer != null;
    }
}