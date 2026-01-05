package gr.softeng.team14.view.homepage;

public interface MainView {
    /**
     * Ενημερώνει το μήνυμα καλωσορίσματος στην οθόνη.
     * @param message Το μήνυμα (π.χ. "Γεια σου, Γιάννη").
     */
    void setWelcomeMessage(String message);
    /**
     * Ενημερώνει την ένδειξη του υπολοίπου του ψηφιακού πορτοφολιού.
     * @param balance Το υπόλοιπο μορφοποιημένο ως κείμενο (π.χ. "15.50 €").
     */
    void setBalance(String balance);

    /** Πλοηγεί τον χρήστη στη λίστα των καταστημάτων για κράτηση. */
    void navigateToStoreList();

    /** Πλοηγεί τον χρήστη στην οθόνη του ψηφιακού πορτοφολιού. */
    void navigateToWallet();

    /** Πλοηγεί τον χρήστη στην οθόνη προβολής εκδηλώσεων (Events). */
    void navigateToEvents();

    /** Πλοηγεί τον χρήστη στο ιστορικό κρατήσεων. */
    void navigateToHistory(); // <--- ΝΕΟ

    /**
     * Αποσυνδέει τον χρήστη και τον επιστρέφει στην οθόνη εισόδου (Login).
     */
    void navigateToLogin();
}