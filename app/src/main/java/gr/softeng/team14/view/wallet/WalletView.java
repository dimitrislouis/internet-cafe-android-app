package gr.softeng.team14.view.wallet;

public interface WalletView {

    /**
     * Ενημερώνει την ένδειξη του υπολοίπου στην οθόνη.
     * @param amount Το υπόλοιπο μορφοποιημένο ως κείμενο (π.χ. "50.00 €").
     */
    void setBalance(String amount);

    /**
     * Εμφανίζει ένα σύντομο μήνυμα (Toast) στον χρήστη.
     * Χρησιμοποιείται για επιβεβαίωση συναλλαγών ή εμφάνιση σφαλμάτων.
     * @param message Το κείμενο του μηνύματος.
     */
    void showToast(String message);
}