package gr.softeng.team14.domain.memory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import gr.softeng.team14.domain.*;

public class MemoryRepository {
    private static MemoryRepository instance;
    private List<Store> stores = new ArrayList<>();
    private Customer currentCustomer;

    private MemoryRepository() {
        // Αρχικοποίηση Χρήστη
        Address addr = new Address("Σταδίου", 5, "Αθήνα", "10559");
        currentCustomer = new Customer("user1", "1234", "user@test.gr", "Νίκος Παππάς", addr);
        currentCustomer.getDigitalWallet().deposit(50.0);

        // Αρχικοποίηση Καταστήματος
        Store store1 = new Store(addr, "09:00 - 23:00");

        // Προσθήκη PC (Ένα διαθέσιμο και ένα Sold Out)
        store1.getPCList().add(new PC(store1, 1));
        PC busyPC = new PC(store1, 2);
        busyPC.setAvailable(false);
        store1.getPCList().add(busyPC);

        // Προσθήκη Event με τον 6-παραμετρικό constructor
        Event lolTourney = new Event(
                "LoL Tournament",
                "Accounts Level 30+",
                "Μεγάλο τουρνουά 5v5 με έπαθλα!",
                LocalDateTime.now().plusDays(2),
                "17:00",
                store1
        );
        store1.getEventList().add(lolTourney);

        stores.add(store1);
    }

    public static synchronized MemoryRepository getInstance() {
        if (instance == null) instance = new MemoryRepository();
        return instance;
    }

    public Customer getCurrentCustomer() { return currentCustomer; }
    public List<Store> getStores() { return stores; }
}