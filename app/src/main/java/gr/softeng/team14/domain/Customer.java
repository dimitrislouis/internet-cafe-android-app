package gr.softeng.team14.domain;

public class Customer extends User{
    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    private Address address;
    public Customer(String username, String password, String email, String full_name, Address address) {
        super(username, password, email, full_name);
        this.address = address;
    }
}
