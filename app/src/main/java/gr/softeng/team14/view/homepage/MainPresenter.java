package gr.softeng.team14.view.homepage;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.User; // <--- Import User
import gr.softeng.team14.util.Session;

public class MainPresenter {

    private MainView view;

    public void setView(MainView view) {
        this.view = view;
        refreshInfo();
    }

    public void refreshInfo() {
        if (view == null) return;

        // ΑΛΛΑΓΗ: Παίρνουμε User και ελέγχουμε αν είναι Customer
        User loggedUser = Session.getInstance().getLoggedUser();

        if (loggedUser instanceof Customer) {
            Customer customer = (Customer) loggedUser;
            view.setWelcomeMessage("Γεια σου, " + customer.getFull_name());
            view.setBalance(String.format("%.2f €", customer.getDigitalWallet().getBalance()));
        } else {
            // Περίπτωση που δεν έχει συνδεθεί κανείς ή μπήκε Owner κατά λάθος σε αυτό το view
            view.setWelcomeMessage("Καλώς ήρθατε (Επισκέπτης)");
            view.setBalance("-");
        }
    }

    public void onBookPressed() {
        if (view != null) view.navigateToStoreList();
    }

    public void onWalletPressed() {
        if (view != null) view.navigateToWallet();
    }

    public void onEventsPressed() {
        if (view != null) view.navigateToEvents();
    }
}