package gr.softeng.team14.view.login;

public class LoginViewStub implements LoginView {
    boolean navigateToCustomerCalled = false;
    boolean navigateToAdminCalled = false;
    String errorMsg = "";

    @Override
    public void navigateToCustomerHome() { navigateToCustomerCalled = true; }
    @Override
    public void navigateToAdminHome() { navigateToAdminCalled = true; }
    @Override
    public void showLoginError(String message) { errorMsg = message; }
}
