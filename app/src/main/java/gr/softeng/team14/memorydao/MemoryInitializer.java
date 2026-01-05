package gr.softeng.team14.memorydao;

import java.time.LocalDateTime;

import gr.softeng.team14.dao.CustomerDAO;
import gr.softeng.team14.dao.EventDAO;
import gr.softeng.team14.dao.Initializer;
import gr.softeng.team14.dao.OwnerDAO;
import gr.softeng.team14.dao.StoreDAO;
import gr.softeng.team14.domain.Address;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.Event;
import gr.softeng.team14.domain.Owner;
import gr.softeng.team14.domain.PC;
import gr.softeng.team14.domain.Store;

/**
 * Κλάση υπεύθυνη για την αρχικοποίηση δεδομένων στη μνήμη (Mock Data).
 * Δημιουργεί καταστήματα, PC, πελάτες και events ώστε η εφαρμογή να μην είναι άδεια
 * κατά την πρώτη εκτέλεση.
 */
public class MemoryInitializer extends Initializer {

    /**
     * Διαγράφει όλα τα δεδομένα από τη μνήμη.
     */
    @Override
    public void eraseData() {

        getStoreDAO().findAll().forEach(store -> getStoreDAO().delete(store));
        getCustomerDAO().findAll().forEach(customer -> getCustomerDAO().delete(customer));
        getEventDAO().findAll().forEach(event -> getEventDAO().delete(event));
        getOwnerDAO().findAll().forEach(owner -> getOwnerDAO().delete(owner));
    }
    /**
     * Δημιουργεί τα αρχικά δεδομένα δοκιμής.
     * 3 Καταστήματα (Αθήνα, Μαρούσι, Γλυφάδα) με υπολογιστές.
     * 1 Event (LoL Tournament).
     * 1 Ιδιοκτήτη (admin).
     * 2 Πελάτες (user1, user2) με αρχικό χρηματικό υπόλοιπο.
     */
    @Override
    public void prepareData() {


        Address addr1 = new Address("Σταδίου", 5, "Αθήνα", "10559");
        Store store1 = new Store(addr1, "09:00 - 23:00");


        for (int i = 1; i <= 10; i++) {
            PC pc = new PC(store1, i);

            if (i == 2) {
                pc.setAvailable(false);
            }
            store1.getPCList().add(pc);
        }


        Event lolTourney = new Event(
                "LoL Tournament",
                "Accounts Level 30+",
                "Μεγάλο τουρνουά 5v5 με έπαθλα!",
                LocalDateTime.now().plusDays(2),
                "17:00",
                store1
        );
        store1.getEventList().add(lolTourney);
        getEventDAO().save(lolTourney);
        getStoreDAO().save(store1);



        Address addr2 = new Address("Κηφισίας", 120, "Μαρούσι", "15125");
        Store store2 = new Store(addr2, "10:00 - 02:00");


        for (int i = 11; i <= 20; i++) {
            store2.getPCList().add(new PC(store2, i));
        }
        getStoreDAO().save(store2);



        Address addr3 = new Address("Μεταξά", 15, "Γλυφάδα", "16675");
        Store store3 = new Store(addr3, "24 Ωρες");


        for (int i = 21; i <= 30; i++) {
            store3.getPCList().add(new PC(store3, i));
        }
        getStoreDAO().save(store3);



        Owner owner = new Owner("admin", "admin123", "owner@test.gr", "Ιδιοκτήτης Καταστήματος");
        getOwnerDAO().save(owner);


        Customer c1 = new Customer("user1", "1234", "user1@test.gr", "Νίκος Παππάς", addr1);
        c1.getDigitalWallet().deposit(50.0); // Αρχικό υπόλοιπο 50€
        getCustomerDAO().save(c1);


        Customer c2 = new Customer("user2", "1234", "user2@test.gr", "Μαρία Παπαδοπούλου", addr1);
        c2.getDigitalWallet().deposit(100.0); // Αρχικό υπόλοιπο 100€
        getCustomerDAO().save(c2);
    }



    private CustomerDAO getCustomerDAO() {
        return new MemoryCustomerDAO();
    }

    private StoreDAO getStoreDAO() {
        return new MemoryStoreDAO();
    }

    private EventDAO getEventDAO() {
        return new MemoryEventDAO();
    }

    private OwnerDAO getOwnerDAO() {
        return new MemoryOwnerDAO();
    }
}