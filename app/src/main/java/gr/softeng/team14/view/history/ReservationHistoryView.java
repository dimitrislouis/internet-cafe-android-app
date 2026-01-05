package gr.softeng.team14.view.history;

import java.util.List;
import gr.softeng.team14.domain.Reservation;

public interface ReservationHistoryView {
    /**
     * Εμφανίζει τη λίστα με το ιστορικό των κρατήσεων.
     * Καλείται από τον Presenter αφού ανακτήσει τα δεδομένα από τον τρέχοντα χρήστη.
     * @param history Η λίστα με τις κρατήσεις {@link Reservation} προς εμφάνιση.
     */
    void showHistory(List<Reservation> history);
}