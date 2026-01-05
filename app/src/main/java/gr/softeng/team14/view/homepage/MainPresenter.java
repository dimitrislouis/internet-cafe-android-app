package gr.softeng.team14.view.homepage;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.User;
import gr.softeng.team14.util.Session;

public class MainPresenter {

    private MainView view;

    public void setView(MainView view) {
        this.view = view;
        refreshInfo();
    }

    public void refreshInfo() {
        if (view == null) return;

        User loggedUser = Session.getInstance().getLoggedUser();

        if (loggedUser instanceof Customer) {
            Customer customer = (Customer) loggedUser;
            view.setWelcomeMessage("Γεια σου, " + customer.getFull_name());
            view.setBalance(String.format("%.2f €", customer.getDigitalWallet().getBalance()));
        } else {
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


    public void onHistoryPressed() {
        if (view != null) view.navigateToHistory();
    }

    public void onLogoutPressed() {
        Session.getInstance().logout();
        if (view != null) view.navigateToLogin();
    }
}