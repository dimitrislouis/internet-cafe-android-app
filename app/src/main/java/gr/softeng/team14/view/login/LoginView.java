package gr.softeng.team14.view.login;

public interface LoginView {
    void navigateToCustomerHome(); // Πάει MainActivity
    void navigateToAdminHome();    // Πάει AdminActivity (ΝΕΟ)
    void showLoginError(String message);
}