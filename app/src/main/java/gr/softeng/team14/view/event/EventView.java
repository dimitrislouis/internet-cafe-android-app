package gr.softeng.team14.view.event;

import java.util.List;
import gr.softeng.team14.domain.Event;

public interface EventView {

    /**
     * Εμφανίζει μια λίστα από events στην οθόνη.
     * Καλείται από τον Presenter όταν φορτωθούν τα δεδομένα από τη βάση.
     * @param events Η λίστα με τα αντικείμενα {@link Event} που θα προβληθούν.
     */
    void displayEvents(List<Event> events);

    /**
     * Εμφανίζει λεπτομέρειες για ένα συγκεκριμένο γεγονός.
     * Χρησιμοποιείται για την εμφάνιση μηνύματος
     * όταν ο χρήστης επιλέγει ένα event από τη λίστα.
     * @param title   Ο τίτλος του Event
     * @param message Το κυρίως μήνυμα με τις λεπτομέρειες.
     */
    void showEventDetails(String title, String message);
}