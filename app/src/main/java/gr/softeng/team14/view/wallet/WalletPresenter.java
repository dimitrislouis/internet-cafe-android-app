package gr.softeng.team14.view.wallet;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.User;
import gr.softeng.team14.util.Session;

/**
 * Presenter για την οθόνη του Πορτοφολιού (Wallet).
 * Διαχειρίζεται τη λογική για την κατάθεση και ανάληψη χρημάτων,
 * καθώς και την ενημέρωση του υπολοίπου στην οθόνη.
 */
public class WalletPresenter {

    private WalletView view;
    private Customer customer;

    /**
     * Κατασκευαστής (Constructor).
     * Ανακτά τον τρέχοντα συνδεδεμένο χρήστη από το Session.
     */
    public WalletPresenter() {
        User loggedUser = Session.getInstance().getLoggedUser();

        if (loggedUser instanceof Customer) {
            this.customer = (Customer) loggedUser;
        } else {
            this.customer = null;
        }
    }

    /**
     * Συνδέει το View με τον Presenter και αρχικοποιεί την οθόνη.
     * @param view Το View που υλοποιεί το WalletView interface.
     */
    public void setView(WalletView view) {
        this.view = view;

        if (customer == null) {
            view.showToast("Σφάλμα: Δεν βρέθηκε συνδεδεμένος πελάτης.");
            return;
        }

        updateBalanceDisplay();
    }

    /**
     * Πραγματοποιεί κατάθεση χρημάτων στο πορτοφόλι του πελάτη.
     * @param amountStr Το ποσό κατάθεσης σε μορφή String.
     */
    public void deposit(String amountStr) {
        if (customer == null) return;

        try {
            double amount = Double.parseDouble(amountStr);
            customer.getDigitalWallet().deposit(amount);

            updateBalanceDisplay();
            view.showToast("Η κατάθεση έγινε!");
        } catch (NumberFormatException e) {
            view.showToast("Παρακαλώ εισάγετε έγκυρο ποσό.");
        }
    }

    /**
     * Πραγματοποιεί ανάληψη χρημάτων από το πορτοφόλι του πελάτη.
     * @param amountStr Το ποσό ανάληψης σε μορφή String.
     */
    public void withdraw(String amountStr) {
        if (customer == null) return;

        try {
            double amount = Double.parseDouble(amountStr);
            customer.getDigitalWallet().withdraw(amount);

            updateBalanceDisplay();
            view.showToast("Η ανάληψη ολοκληρώθηκε!");
        } catch (NumberFormatException e) {
            view.showToast("Παρακαλώ εισάγετε έγκυρο ποσό.");
        } catch (IllegalStateException e) {
            view.showToast("Ανεπαρκές υπόλοιπο!");
        }
    }

    /**
     * Ενημερώνει το UI με το τρέχον υπόλοιπο του πελάτη.
     */
    private void updateBalanceDisplay() {
        if (view != null && customer != null) {
            String formattedBalance = String.format("%.2f €", customer.getDigitalWallet().getBalance());
            view.setBalance(formattedBalance);
        }
    }
}