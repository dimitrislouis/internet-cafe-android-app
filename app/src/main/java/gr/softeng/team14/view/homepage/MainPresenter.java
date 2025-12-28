package gr.softeng.team14.view.homepage;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class MainPresenter {

    private MainView view;

    public void setView(MainView view) {
        this.view = view;
        // Όταν συνδεθεί το view, φορτώνουμε τα δεδομένα
        refreshInfo();
    }

    // Καλέστε αυτό στο setView και στο onResume του Activity
    public void refreshInfo() {
        if (view == null) return;

        Customer customer = MemoryRepository.getInstance().getCurrentCustomer();

        if (customer != null) {
            view.setWelcomeMessage("Γεια σου, " + customer.getFull_name());
            view.setBalance(String.format("%.2f €", customer.getDigitalWallet().getBalance()));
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