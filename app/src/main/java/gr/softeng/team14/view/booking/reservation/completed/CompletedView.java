package gr.softeng.team14.view.booking.reservation.completed;

/**
 * Interface που ορίζει τις μεθόδους που πρέπει να υλοποιεί το View της οθόνης ολοκλήρωσης κράτησης.
 * Επιτρέπει στον Presenter να εμφανίζει τα στοιχεία της συναλλαγής και να πλοηγεί τον χρήστη στην αρχική οθόνη.
 */
public interface CompletedView {

    /**
     * Εμφανίζει τις πληροφορίες της συναλλαγής στον χρήστη.
     * @param info Οι πληροφορίες της συναλλαγής.
     */
    void showTransactionInfo(String info);

    /**
     * Πλοηγεί τον χρήστη στην αρχική οθόνη.
     */
    void navigateHome();
}
