package gr.softeng.team14.view.register;

public interface RegisterView {
    void showSuccessMessage(String message);
    void showError(String message);
    void gotoLogin();
    //void finishActivity();
}