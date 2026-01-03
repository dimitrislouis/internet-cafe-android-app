package gr.softeng.team14.view.booking;

import java.time.LocalDateTime;
import java.util.List;

import gr.softeng.team14.dao.CustomerDAO;
import gr.softeng.team14.dao.StoreDAO;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.PC;
import gr.softeng.team14.domain.Reservation;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.memorydao.MemoryCustomerDAO;
import gr.softeng.team14.memorydao.MemoryStoreDAO;

public class BookingPresenter {

    private BookingView view;
    private StoreDAO storeDAO;
    private CustomerDAO customerDAO;

    public BookingPresenter() {
        this.storeDAO = new MemoryStoreDAO();
        this.customerDAO = new MemoryCustomerDAO();
    }

    public void setView(BookingView view) {
        this.view = view;
    }

    public void loadPCs(int storeIndex) {
        List<Store> stores = storeDAO.findAll();
        if (storeIndex >= 0 && storeIndex < stores.size()) {
            view.showPCList(stores.get(storeIndex).getPCList());
        } else {
            view.showError("Το κατάστημα δεν βρέθηκε.");
        }
    }


    public void bookPC(PC pc) {

        Customer customer = customerDAO.findByUsername("user1");
        if (customer == null) {
            view.showError("Δεν βρέθηκε χρήστης.");
            return;
        }


        Reservation res = new Reservation(LocalDateTime.now(), 2, pc);
        double cost = res.getTotalPrice();

        try {

            customer.getDigitalWallet().withdraw(cost);

            pc.setAvailable(false);


            view.showSuccessMessage("Επιτυχής κράτηση! Κόστος: " + cost + "€");



        } catch (IllegalStateException e) {
            view.showError("Ανεπαρκές υπόλοιπο: " + e.getMessage());
        }
    }
}