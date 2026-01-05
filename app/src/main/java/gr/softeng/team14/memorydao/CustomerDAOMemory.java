package gr.softeng.team14.memorydao;

import java.util.ArrayList;

import gr.softeng.team14.dao.CustomerDAO;
import gr.softeng.team14.domain.Customer;

public class CustomerDAOMemory implements CustomerDAO {
    //private Customer currentCustomer;
    private static CustomerDAOMemory instance;
    protected static ArrayList<Customer> customers = new ArrayList<>();

    private CustomerDAOMemory() {
    }

    public static CustomerDAOMemory getInstance() {
        if (instance == null) {
            instance = new CustomerDAOMemory();
        }
        return instance;
    }
    public void saveCustomer(Customer customer){
        if(!customers.contains(customer)) {
            customers.add(customer);
        }
    }

    public void deleteCustomer(Customer customer){
        customers.remove(customer);
    }
    public ArrayList<Customer> getCustomers(){
        return customers;
    }
}
