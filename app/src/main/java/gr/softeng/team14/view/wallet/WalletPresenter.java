package gr.softeng.team14.view.wallet;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.User; // <--- Import User
import gr.softeng.team14.util.Session;

public class WalletPresenter {

    private WalletView view;
    private Customer customer;

    public WalletPresenter() {
        // ΑΛΛΑΓΗ: Παίρνουμε User και κάνουμε cast
        User loggedUser = Session.getInstance().getLoggedUser();

        if (loggedUser instanceof Customer) {
            this.customer = (Customer) loggedUser;
        } else {
            this.customer = null;
        }
    }

    public void setView(WalletView view) {
        this.view = view;

        if (customer == null) {
            view.showToast("Σφάλμα: Δεν βρέθηκε συνδεδεμένος πελάτης.");
            return;
        }

        updateBalanceDisplay();
    }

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

    private void updateBalanceDisplay() {
        if (view != null && customer != null) {
            String formattedBalance = String.format("%.2f €", customer.getDigitalWallet().getBalance());
            view.setBalance(formattedBalance);
        }
    }
}