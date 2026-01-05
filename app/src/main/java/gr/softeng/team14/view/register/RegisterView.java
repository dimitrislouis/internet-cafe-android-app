package gr.softeng.team14.view.register;

public interface RegisterView {

    /**
     * Εμφανίζει μήνυμα επιτυχίας στον χρήστη.
     * @param message Το μήνυμα που θα εμφανιστεί (π.χ. σε Toast).
     */
    void showSuccessMessage(String message);

    /**
     * Εμφανίζει μήνυμα σφάλματος στον χρήστη.
     * @param message Το μήνυμα σφάλματος (π.χ. "Οι κωδικοί δεν ταιριάζουν").
     */
    void showError(String message);

    /**
     * Τερματίζει τη δραστηριότητα (Activity) και επιστρέφει στην προηγούμενη οθόνη.
     * Καλείται συνήθως μετά από επιτυχή εγγραφή.
     */
    void finishActivity();

}