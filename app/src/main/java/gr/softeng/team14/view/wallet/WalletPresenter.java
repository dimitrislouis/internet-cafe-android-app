package gr.softeng.team14.view.wallet;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class WalletPresenter {

    private WalletView view;
    private Customer customer;

    public WalletPresenter() {
        // Λαμβάνουμε τον πελάτη κατά την αρχικοποίηση (ή όποτε χρειαστεί)
        this.customer = MemoryRepository.getInstance().getCurrentCustomer();
    }

    public void setView(WalletView view) {
        this.view = view;
        // Μόλις συνδεθεί το view, ενημερώνουμε αμέσως το UI με το τρέχον υπόλοιπο
        updateBalanceDisplay();
    }

    public void deposit(String amountStr) {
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
        try {
            double amount = Double.parseDouble(amountStr);
            customer.getDigitalWallet().withdraw(amount);

            updateBalanceDisplay();
            view.showToast("Η ανάληψη ολοκληρώθηκε!");
        } catch (NumberFormatException e) {
            view.showToast("Παρακαλώ εισάγετε έγκυρο ποσό.");
        } catch (IllegalStateException e) {
            // Εδώ πιάνουμε το exception αν δεν υπάρχει επαρκές υπόλοιπο
            view.showToast("Ανεπαρκές υπόλοιπο!");
        }
    }

    private void updateBalanceDisplay() {
        if (view != null) {
            String formattedBalance = String.format("%.2f €", customer.getDigitalWallet().getBalance());
            view.setBalance(formattedBalance);
        }
    }
}