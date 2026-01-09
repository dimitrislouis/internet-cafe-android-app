package gr.softeng.team14.view.booking.reservation;

/**
 * Interface που ορίζει τις μεθόδους που πρέπει να υλοποιεί το View της οθόνης κράτησης.
 * Επιτρέπει στον Presenter να εμφανίζει πληροφορίες για τον επιλεγμένο υπολογιστή και να διαχειρίζεται τη ροή της κράτησης.
 */
public interface ReservationView {

    /**
     * Εμφανίζει το όνομα του επιλεγμένου υπολογιστή στην οθόνη.
     * @param pcName Το όνομα του υπολογιστή.
     */
    void showPCInfo(String pcName);

    /**
     * Εμφανίζει μήνυμα επιτυχίας στον χρήστη.
     * @param message Το μήνυμα επιτυχίας.
     */
    void showSuccessMessage(String message);

    /**
     * Εμφανίζει μήνυμα σφάλματος στον χρήστη.
     * @param message Το μήνυμα σφάλματος.
     */
    void showError(String message);

    /**
     * Τερματίζει την τρέχουσα δραστηριότητα (Activity) επιστρέφοντας στην προηγούμενη οθόνη.
     */
    void finishActivity();

    /**
     * Πλοηγεί τον χρήστη στην οθόνη ολοκλήρωσης της κράτησης.
     * @param message Το μήνυμα που θα μεταφερθεί στην επόμενη οθόνη.
     */
    void navigateToCompleted(String message);
}