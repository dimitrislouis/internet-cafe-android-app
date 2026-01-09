package gr.softeng.team14.view.booking;

import java.util.List;
import gr.softeng.team14.domain.PC;

/**
 * Interface που ορίζει τις μεθόδους που πρέπει να υλοποιεί το View της οθόνης επιλογής υπολογιστή.
 * Επιτρέπει στον Presenter να εμφανίζει τη λίστα των υπολογιστών και να διαχειρίζεται την πλοήγηση προς την κράτηση.
 */
public interface BookingView {

    /**
     * Εμφανίζει τη λίστα των υπολογιστών στην οθόνη.
     * @param pcList Η λίστα με τα αντικείμενα PC που θα προβληθούν.
     */
    void showPCList(List<PC> pcList);

    /**
     * Εμφανίζει μήνυμα σφάλματος στον χρήστη.
     * @param message Το μήνυμα σφάλματος.
     */
    void showError(String message);

    /**
     * Εμφανίζει μήνυμα επιτυχίας στον χρήστη.
     * @param message Το μήνυμα επιτυχίας.
     */
    void showSuccessMessage(String message);

    /**
     * Πλοηγεί τον χρήστη στην οθόνη κράτησης για τον επιλεγμένο υπολογιστή.
     * @param pcId Το αναγνωριστικό (ID) του υπολογιστή που επιλέχθηκε.
     */
    void navigateToReservation(int pcId);
}