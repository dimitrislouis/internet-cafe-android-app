package gr.softeng.team14.view.booking.reservation;

import java.time.LocalDateTime;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.PC;
import gr.softeng.team14.domain.Reservation;
import gr.softeng.team14.domain.Store; // Προστέθηκε αυτό το import
import gr.softeng.team14.domain.memory.MemoryRepository;

public class ReservationPresenter {

    private ReservationView view;
    private PC selectedPC;

    public void setView(ReservationView view) {
        this.view = view;
    }

    /**
     * Φόρτωση του PC με βάση το ID που ήρθε από το Intent
     */
    public void loadPC(int pcId) {
        boolean found = false;

        // ΔΙΟΡΘΩΣΗ: Ψάχνουμε σε όλα τα καταστήματα
        // 1. Loop στα καταστήματα
        for (Store store : MemoryRepository.getInstance().getStores()) {
            // 2. Loop στα PC του κάθε καταστήματος
            for (PC pc : store.getPCList()) {
                if (pc.getID() == pcId) {
                    this.selectedPC = pc;
                    found = true;
                    break; // Βρέθηκε το PC
                }
            }
            if (found) break; // Σταματάμε το ψάξιμο
        }

        if (found) {
            view.showPCInfo("Υπολογιστής #" + selectedPC.getID());
        } else {
            view.showError("Ο υπολογιστής δεν βρέθηκε.");
            view.finishActivity();
        }
    }

    /**
     * Λογική εκτέλεσης της κράτησης
     */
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

        // Εδώ χρειάζεται να έχεις προσθέσει τα imports για Customer και MemoryRepository
        Customer customer = MemoryRepository.getInstance().getCurrentCustomer();

        if (customer == null) {
            view.showError("Σφάλμα: Δεν βρέθηκε συνδεδεμένος χρήστης.");
            return;
        }

        Reservation res = new Reservation(LocalDateTime.now(), duration, selectedPC);
        double cost = res.getTotalPrice();

        try {
            customer.getDigitalWallet().withdraw(cost);
            selectedPC.setAvailable(false);

            // Προαιρετικά: MemoryRepository.getInstance().addReservation(res);

            view.showSuccessMessage("Επιτυχία! Κόστος: " + cost + "€");
            view.finishActivity();
        } catch (IllegalStateException e) {
            view.showError("Ανεπαρκές υπόλοιπο: " + e.getMessage());
        }
    }
}