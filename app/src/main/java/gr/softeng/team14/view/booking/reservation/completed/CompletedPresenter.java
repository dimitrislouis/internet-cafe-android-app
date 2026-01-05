package gr.softeng.team14.view.booking.reservation.completed;

public class CompletedPresenter {

    private CompletedView view;

    public void setView(CompletedView view) {
        this.view = view;
    }


    public void loadConfirmation(String message) {
        if (message == null || message.isEmpty()) {
            view.showTransactionInfo("Η κράτηση ολοκληρώθηκε επιτυχώς!");
        } else {
            view.showTransactionInfo(message);
        }
    }


    public void onReturnPressed() {
        view.navigateHome();
    }
}