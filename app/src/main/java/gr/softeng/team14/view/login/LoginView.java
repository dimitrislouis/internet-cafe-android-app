package gr.softeng.team14.view.login;

/**
 * Interface που ορίζει τις μεθόδους που πρέπει να υλοποιεί το View της οθόνης εισόδου.
 * Επιτρέπει στον Presenter να επικοινωνεί με το Activity χωρίς να εξαρτάται από αυτό.
 */
public interface LoginView {

    /**
     * Πλοηγεί τον χρήστη στην αρχική οθόνη πελατών (MainActivity).
     */
    void navigateToCustomerHome();

    /**
     * Πλοηγεί τον χρήστη στην αρχική οθόνη διαχειριστή (AdminActivity).
     */
    void navigateToAdminHome();

    /**
     * Εμφανίζει μήνυμα σφάλματος στον χρήστη.
     * @param message Το μήνυμα σφάλματος.
     */
    void showLoginError(String message);
}