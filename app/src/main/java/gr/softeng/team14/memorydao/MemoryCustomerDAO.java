package gr.softeng.team14.memorydao;

import java.util.ArrayList;
import java.util.List;
import gr.softeng.team14.dao.CustomerDAO;
import gr.softeng.team14.domain.Customer;

public class MemoryCustomerDAO implements CustomerDAO {
    protected static List<Customer> entities = new ArrayList<>();

    @Override
    public void save(Customer entity) {
        if (!entities.contains(entity)) {
            entities.add(entity);
        }
    }

    @Override
    public void delete(Customer entity) {
        entities.remove(entity);
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(entities);
    }

    @Override
    public Customer findByUsername(String username) {
        for (Customer customer : entities) {
            if (customer.getUsername().equals(username)) {
                return customer;
            }
        }
        return null;
    }
}