package gr.softeng.team14.view.booking.reservation;

import java.time.LocalDateTime;
import java.util.List;

import gr.softeng.team14.dao.StoreDAO;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.PC;
import gr.softeng.team14.domain.Reservation;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.domain.User; // Import User
import gr.softeng.team14.memorydao.MemoryStoreDAO;
import gr.softeng.team14.util.Session;

public class ReservationPresenter {

    private ReservationView view;
    private PC selectedPC;
    private StoreDAO storeDAO;

    public ReservationPresenter() {
        this.storeDAO = new MemoryStoreDAO();
    }

    public void setView(ReservationView view) {
        this.view = view;
    }

    public void loadPC(int pcId) {
        boolean found = false;
        List<Store> stores = storeDAO.findAll();

        for (Store store : stores) {
            for (PC pc : store.getPCList()) {
                if (pc.getID() == pcId) {
                    this.selectedPC = pc;
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        if (found) {
            view.showPCInfo("Υπολογιστής #" + selectedPC.getID());
        } else {
            view.showError("Ο υπολογιστής δεν βρέθηκε.");
            view.finishActivity();
        }
    }

    public void confirmReservation(String durationStr) {
        if (selectedPC == null) {
            view.showError("Δεν έχει επιλεγεί υπολογιστής.");
            return;
        }

        if (durationStr.isEmpty()) {
            view.showError("Παρακαλώ εισάγετε διάρκεια.");
            return;
        }

        int duration;
        try {
            duration = Integer.parseInt(durationStr);
        } catch (NumberFormatException e) {
            view.showError("Μη έγκυρος αριθμός.");
            return;
        }

        if (duration <= 0) {
            view.showError("Η διάρκεια πρέπει να είναι τουλάχιστον 1 ώρα.");
            return;
        }

        // ΔΙΟΡΘΩΣΗ: Λήψη User και cast σε Customer
        User loggedUser = Session.getInstance().getLoggedUser();
        if (loggedUser == null || !(loggedUser instanceof Customer)) {
            view.showError("Σφάλμα: Δεν βρέθηκε έγκυρος λογαριασμός πελάτη.");
            return;
        }
        Customer customer = (Customer) loggedUser;

        Reservation res = new Reservation(LocalDateTime.now(), duration, selectedPC);
        double cost = res.getTotalPrice();

        try {
            // 1. Χρέωση
            customer.getDigitalWallet().withdraw(cost);

            // 2. Αποθήκευση στο Ιστορικό
            customer.getReservationList().add(res);

            // 3. Ενημέρωση PC
            selectedPC.setAvailable(false);

            String successMsg = "Επιτυχία! Χρεώθηκαν " + cost + "€ από το πορτοφόλι σας.";
            view.navigateToCompleted(successMsg);

        } catch (IllegalStateException e) {
            view.showError("Ανεπαρκές υπόλοιπο: " + e.getMessage());
        }
    }
}