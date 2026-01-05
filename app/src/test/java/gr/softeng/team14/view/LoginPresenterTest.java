package gr.softeng.team14.view.login;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import gr.softeng.team14.memorydao.MemoryInitializer;
import gr.softeng.team14.util.Session;

public class LoginPresenterTest {

    private LoginPresenter presenter;
    private LoginViewStub view;

    @Before
    public void setUp() {
        // Αρχικοποίηση δεδομένων (Admin, user1, user2)
        new MemoryInitializer().prepareData();
        view = new LoginViewStub();
        presenter = new LoginPresenter();
        presenter.setView(view);
    }

    @Test
    public void testLoginSuccessCustomer() {
        presenter.login("user1", "1234");
        // Ελέγχουμε αν πήγαμε στο Customer Home
        Assert.assertTrue(view.navigateToCustomerCalled);
        // Ελέγχουμε αν το Session ενημερώθηκε
        Assert.assertNotNull(Session.getInstance().getLoggedUser());
        Assert.assertEquals("user1", Session.getInstance().getLoggedUser().getUsername());
    }

    @Test
    public void testLoginSuccessOwner() {
        presenter.login("admin", "admin123");
        Assert.assertTrue(view.navigateToAdminCalled);
    }

    @Test
    public void testLoginFailure() {
        presenter.login("user1", "wrongpass");
        Assert.assertEquals("Λάθος όνομα χρήστη ή κωδικός.", view.errorMsg);
    }

    // --- Stub View για να "κατασκοπεύουμε" τι κάνει ο Presenter ---
    private static class LoginViewStub implements LoginView {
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
}