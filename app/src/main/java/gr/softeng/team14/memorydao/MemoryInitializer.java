package gr.softeng.team14.memorydao;

import java.time.LocalDateTime;

import gr.softeng.team14.dao.CustomerDAO;
import gr.softeng.team14.dao.EventDAO;
import gr.softeng.team14.dao.Initializer;
import gr.softeng.team14.dao.StoreDAO;
import gr.softeng.team14.domain.Address;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.Event;
import gr.softeng.team14.domain.PC;
import gr.softeng.team14.domain.Store;

public class MemoryInitializer extends Initializer {

    @Override
    public void eraseData() {
        getStoreDAO().findAll().forEach(store -> getStoreDAO().delete(store));
        getCustomerDAO().findAll().forEach(customer -> getCustomerDAO().delete(customer));
        getEventDAO().findAll().forEach(event -> getEventDAO().delete(event));
    }

    @Override
    public void prepareData() {
        // 1. Δημιουργία Address
        Address addr = new Address("Σταδίου", 5, "Αθήνα", "10559");

        // 2. Δημιουργία Default Χρήστη
        Customer currentCustomer = new Customer("user1", "1234", "user@test.gr", "Νίκος Παππάς", addr);
        currentCustomer.getDigitalWallet().deposit(50.0);

        // Αποθήκευση Customer
        getCustomerDAO().save(currentCustomer);

        // 3. Αρχικοποίηση Καταστήματος
        Store store1 = new Store(addr, "09:00 - 23:00");

        // 4. Προσθήκη PC
        store1.getPCList().add(new PC(store1, 1));

        PC busyPC = new PC(store1, 2);
        busyPC.setAvailable(false);
        store1.getPCList().add(busyPC);

        // 5. Προσθήκη Event
        Event lolTourney = new Event(
                "LoL Tournament",
                "Accounts Level 30+",
                "Μεγάλο τουρνουά 5v5 με έπαθλα!",
                LocalDateTime.now().plusDays(2),
                "17:00",
                store1
        );
        store1.getEventList().add(lolTourney);

        // Αποθήκευση Event
        getEventDAO().save(lolTourney);

        // Αποθήκευση Store
        getStoreDAO().save(store1);
    }

    private CustomerDAO getCustomerDAO() { return new MemoryCustomerDAO(); }
    private StoreDAO getStoreDAO() { return new MemoryStoreDAO(); }
    private EventDAO getEventDAO() { return new MemoryEventDAO(); }
}