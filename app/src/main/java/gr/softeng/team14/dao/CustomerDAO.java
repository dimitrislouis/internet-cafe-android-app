package gr.softeng.team14.dao;

import java.util.ArrayList;

import gr.softeng.team14.domain.Customer;

public interface CustomerDAO {

    void saveCustomer(Customer customer);

    void deleteCustomer(Customer customer);

     ArrayList<Customer> getCustomers();


}
