package gr.softeng.team14.domain;

public class Employee extends User{
    private Store store;
    public Employee(String username, String password, String email, String full_name, Store store) {
        super(username, password, email, full_name);
        this.store = store;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }
}
