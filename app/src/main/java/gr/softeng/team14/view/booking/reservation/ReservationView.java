package gr.softeng.team14.view.booking.reservation;

public interface ReservationView {
    void showPCInfo(String pcName);
    void showSuccessMessage(String message);
    void showError(String message);
    void finishActivity();


    void navigateToCompleted(String message);
}