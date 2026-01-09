package gr.softeng.team14.view.admin.event;
/**
 * Interface που ορίζει τις μεθόδους που πρέπει να υλοποιεί το View για την προσθήκη γεγονότος.
 * Επιτρέπει στον Presenter να ενημερώνει τον χρήστη για την έκβαση της προσθήκης και να διαχειρίζεται το κλείσιμο της οθόνης.
 */
public interface AddEventView {
    /**
     * Εμφανίζει μήνυμα επιτυχίας στον χρήστη.
     * @param message Το μήνυμα επιτυχίας.
     */
    void showSuccess(String message);
    /**
     * Εμφανίζει μήνυμα σφάλματος στον χρήστη.
     * @param message Το μήνυμα σφάλματος.
     */
    void showError(String message);
    /**
     * Τερματίζει την τρέχουσα δραστηριότητα (Activity) επιστρέφοντας στην προηγούμενη οθόνη.
     */
    void finishActivity();
}