package gr.softeng.team14.view.admin.stats;

/**
 * Interface που ορίζει τη μέθοδο που πρέπει να υλοποιεί το View για την προβολή στατιστικών.
 * Επιτρέπει στον Presenter να εμφανίζει τα υπολογισμένα δεδομένα στην οθόνη.
 */
public interface StatisticsView {

    /**
     * Εμφανίζει τα στατιστικά στοιχεία στην οθόνη.
     * @param stats Τα στατιστικά δεδομένα μορφοποιημένα σε κείμενο.
     */
    void showStats(String stats);
}