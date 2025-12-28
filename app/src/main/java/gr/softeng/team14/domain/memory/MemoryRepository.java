package gr.softeng.team14.domain.memory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import gr.softeng.team14.domain.*;

public class MemoryRepository {
    private static MemoryRepository instance;

    // Λίστα Καταστημάτων
    private List<Store> stores = new ArrayList<>();

    // Λίστα Χρηστών (Η "βάση" μας)
    private List<Customer> users = new ArrayList<>();

    // Ο χρήστης που είναι συνδεδεμένος τώρα
    private Customer currentCustomer;

    private MemoryRepository() {
        // --- Αρχικοποίηση Δεδομένων ---

        // 1. Δημιουργία Address
        // Προσοχή: Βεβαιώσου ότι ο Constructor της Address ταιριάζει με αυτόν εδώ.
        // Αν η Address παίρνει (String, int, String, String), κράτα το έτσι.
        Address addr = new Address("Σταδίου", 5, "Αθήνα", "10559");

        // 2. Δημιουργία Default Χρήστη
        currentCustomer = new Customer("user1", "1234", "user@test.gr", "Νίκος Παππάς", addr);
        currentCustomer.getDigitalWallet().deposit(50.0);

        // Προσθήκη του default χρήστη στη λίστα χρηστών
        users.add(currentCustomer);

        // 3. Αρχικοποίηση Καταστήματος
        Store store1 = new Store(addr, "09:00 - 23:00");

        // 4. Προσθήκη PC (Ένα διαθέσιμο και ένα Sold Out)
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

        stores.add(store1);
    }

    public static synchronized MemoryRepository getInstance() {
        if (instance == null) instance = new MemoryRepository();
        return instance;
    }

    // --- Getters & Setters ---

    public Customer getCurrentCustomer() {
        return currentCustomer;
    }

    /**
     * ΑΥΤΗ ΕΙΝΑΙ Η ΜΕΘΟΔΟΣ ΠΟΥ ΕΛΕΙΠΕ.
     * Την καλεί ο RegisterPresenter για να "συνδέσει" τον νέο χρήστη.
     */
    public void setCurrentCustomer(Customer customer) {
        this.currentCustomer = customer;
        // Προσθέτουμε τον νέο χρήστη και στη λίστα όλων των χρηστών
        this.users.add(customer);
    }

    public List<Store> getStores() {
        return stores;
    }

    /**
     * Μέθοδος για να πάρεις όλους τους εγγεγραμμένους χρήστες (χρήσιμη για Login αργότερα)
     */
    public List<Customer> getUsers() {
        return users;
    }
}