package gr.softeng.team14.view.register;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import gr.softeng.team14.memorydao.MemoryCustomerDAO;
import gr.softeng.team14.memorydao.MemoryInitializer;

public class RegisterPresenterTest {

    private RegisterPresenter presenter;
    private RegisterViewStub view;

    @Before
    public void setUp() {
        new MemoryInitializer().prepareData(); // Καθαρίζει και γεμίζει δεδομένα
        view = new RegisterViewStub();
        presenter = new RegisterPresenter();
        presenter.setView(view);
    }

    @Test
    public void testSignUpSuccess() {
        presenter.signUp("New", "User", "6900000000", "new@test.gr",
                "Street", "City", "12345",
                "newuser", "1234", "1234");

        Assert.assertEquals("Επιτυχής εγγραφή: newuser", view.successMsg);
        // Ελέγχουμε αν όντως μπήκε στη βάση
        Assert.assertNotNull(new MemoryCustomerDAO().findByUsername("newuser"));
    }

    @Test
    public void testSignUpPasswordMismatch() {
        presenter.signUp("N", "U", "1", "m", "s", "c", "1",
                "userX", "1234", "9999");
        Assert.assertEquals("Οι κωδικοί πρόσβασης δεν ταιριάζουν.", view.errorMsg);
    }

    @Test
    public void testSignUpExistingUsername() {
        // Το user1 υπάρχει ήδη από το MemoryInitializer
        presenter.signUp("N", "U", "1", "m", "s", "c", "1",
                "user1", "1234", "1234");
        Assert.assertEquals("Το username χρησιμοποιείται ήδη.", view.errorMsg);
    }

    private static class RegisterViewStub implements RegisterView {
        String successMsg = "";
        String errorMsg = "";

        @Override
        public void showSuccessMessage(String message) { successMsg = message; }
        @Override
        public void showError(String message) { errorMsg = message; }
        @Override
        public void finishActivity() {}
    }
}