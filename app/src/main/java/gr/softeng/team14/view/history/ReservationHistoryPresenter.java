package gr.softeng.team14.view.history;

import java.util.Collections;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.User;
import gr.softeng.team14.util.Session;

public class ReservationHistoryPresenter {
    private ReservationHistoryView view;

    public void setView(ReservationHistoryView view) {
        this.view = view;
        loadHistory();
    }

    private void loadHistory() {
        User user = Session.getInstance().getLoggedUser();
        if (user instanceof Customer) {
            Customer customer = (Customer) user;
            view.showHistory(customer.getReservationList());
        } else {
            view.showHistory(Collections.emptyList());
        }
    }
}