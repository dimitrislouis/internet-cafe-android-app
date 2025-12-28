package gr.softeng.team14.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Event {

    private Store store;
    private String title;
    private String requirements;
    private String description;
    private LocalDateTime date;

    private List<Customer> customerList = new ArrayList<>();


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getHour() {
        return hour;
    }

    public void setHour(String hour) {
        this.hour = hour;
    }

    private String hour;

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public List<Customer> getCustomerList() {
        return this.customerList;
    }

    public void addCustomer(Customer customer) {
        customerList.add(customer);

    }



    public Event(String title, String requirements, String description, LocalDateTime date, String hour, Store store){
        this.title = title;
        this.requirements = requirements;
        this.description = description;
        this.date = date;
        this.hour = hour;
        this.store = store;
    }

}
