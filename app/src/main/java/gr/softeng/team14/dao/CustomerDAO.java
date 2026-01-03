package gr.softeng.team14.dao;

import gr.softeng.team14.domain.Customer;

public interface CustomerDAO extends DAO<Customer> {
    Customer findByUsername(String username);
}