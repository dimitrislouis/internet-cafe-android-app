package gr.softeng.team14.view.admin.event;

public interface AddEventView {
    void showSuccess(String message);
    void showError(String message);
    void finishActivity();
}