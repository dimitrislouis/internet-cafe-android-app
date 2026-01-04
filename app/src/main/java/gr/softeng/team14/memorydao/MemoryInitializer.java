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

public class MemoryInitializer extends Initializer {

    @Override
    public void eraseData() {
        // Καθαρισμός όλων των λιστών στη μνήμη
        getStoreDAO().findAll().forEach(store -> getStoreDAO().delete(store));
        getCustomerDAO().findAll().forEach(customer -> getCustomerDAO().delete(customer));
        getEventDAO().findAll().forEach(event -> getEventDAO().delete(event));
        getOwnerDAO().findAll().forEach(owner -> getOwnerDAO().delete(owner));
    }

    @Override
    public void prepareData() {
        // --- 1. Δημιουργία Καταστήματος & PC ---
        Address addr = new Address("Σταδίου", 5, "Αθήνα", "10559");
        Store store1 = new Store(addr, "09:00 - 23:00");

        // Προσθήκη PC
        store1.getPCList().add(new PC(store1, 1)); // PC 1 (Διαθέσιμο)

        PC busyPC = new PC(store1, 2);
        busyPC.setAvailable(false);
        store1.getPCList().add(busyPC); // PC 2 (Μη διαθέσιμο)

        // --- 2. Δημιουργία Event ---
        Event lolTourney = new Event(
                "LoL Tournament",
                "Accounts Level 30+",
                "Μεγάλο τουρνουά 5v5 με έπαθλα!",
                LocalDateTime.now().plusDays(2),
                "17:00",
                store1
        );

        // Σύνδεση Event με Store και αποθήκευση
        store1.getEventList().add(lolTourney);
        getEventDAO().save(lolTourney);

        // Αποθήκευση Καταστήματος
        getStoreDAO().save(store1);


        // --- 3. Δημιουργία Χρηστών ---

        // Α. Ιδιοκτήτης (Admin)
        Owner owner = new Owner("admin", "admin123", "owner@test.gr", "Ιδιοκτήτης Καταστήματος");
        getOwnerDAO().save(owner);

        // Β. Πελάτης 1 (user1)
        Customer c1 = new Customer("user1", "1234", "user1@test.gr", "Νίκος Παππάς", addr);
        c1.getDigitalWallet().deposit(50.0); // Αρχικό υπόλοιπο 50€
        getCustomerDAO().save(c1);

        // Γ. Πελάτης 2 (user2)
        Customer c2 = new Customer("user2", "1234", "user2@test.gr", "Μαρία Παπαδοπούλου", addr);
        c2.getDigitalWallet().deposit(100.0); // Αρχικό υπόλοιπο 100€
        getCustomerDAO().save(c2);
    }

    // --- Helper Methods για πρόσβαση στα DAOs ---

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