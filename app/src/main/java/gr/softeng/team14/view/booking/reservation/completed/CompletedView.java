package gr.softeng.team14.view.booking.reservation.completed;

public interface CompletedView {
    /**
     * Εμφανίζει τις λεπτομέρειες της κράτησης (π.χ. Κόστος).
     */
    void showTransactionInfo(String info);

    /**
     * Επιστρέφει στην αρχική οθόνη.
     */
    void navigateHome();
}