package gr.softeng.team14.memorydao;

import java.util.ArrayList;
import java.util.List;
import gr.softeng.team14.dao.CustomerDAO;
import gr.softeng.team14.domain.Customer;

/**
 * Υλοποίηση του CustomerDAO που αποθηκεύει τα δεδομένα στη μνήμη (RAM).
 * Χρησιμοποιεί μια static λίστα για να διατηρεί τους πελάτες όσο τρέχει η εφαρμογή.
 */
public class MemoryCustomerDAO implements CustomerDAO {

    /** Η λίστα που κρατάει όλους τους πελάτες στη μνήμη. */
    protected static List<Customer> entities = new ArrayList<>();

    /**
     * Αποθηκεύει έναν πελάτη στη μνήμη αν δεν υπάρχει ήδη.
     * @param entity Ο πελάτης προς αποθήκευση.
     */
    @Override
    public void save(Customer entity) {
        if (!entities.contains(entity)) {
            entities.add(entity);
        }
    }

    /**
     * Διαγράφει έναν πελάτη από τη μνήμη.
     * @param entity Ο πελάτης προς διαγραφή.
     */
    @Override
    public void delete(Customer entity) {
        entities.remove(entity);
    }

    /**
     * Επιστρέφει όλους τους αποθηκευμένους πελάτες.
     * @return Μια λίστα με αντικείμενα Customer.
     */
    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(entities);
    }

    /**
     * Αναζητά έναν πελάτη με βάση το όνομα χρήστη (username).
     * @param username Το όνομα χρήστη προς αναζήτηση.
     * @return Το αντικείμενο Customer αν βρεθεί, αλλιώς null.
     */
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