package gr.softeng.team14.view.login;

public interface LoginView {
    void navigateToCustomerHome();
    void navigateToAdminHome();
    void showLoginError(String message);
}