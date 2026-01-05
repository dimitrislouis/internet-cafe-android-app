package gr.softeng.team14.view.login;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import gr.softeng.team14.memorydao.MemoryInitializer;
import gr.softeng.team14.util.Session;
/**
 * Κλάση ελέγχου για τον {@link LoginPresenter}.
 * Ελέγχει τη λογική της διαδικασίας σύνδεσης χρηστών (Πελατών και Ιδιοκτητών)
 * καθώς και τη διαχείριση σφαλμάτων σε περίπτωση λανθασμένων στοιχείων.
 */
public class LoginPresenterTest {

    private LoginPresenter presenter;
    private LoginViewStub view;

    /**
     * Αρχικοποίηση των δεδομένων και του περιβάλλοντος δοκιμής πριν από κάθε έλεγχο.
     * Δημιουργεί τα dummy δεδομένα (Admin, user1, user2) και συνδέει τον Presenter με το Stub View.
     */
    @Before
    public void setUp() {
        // Αρχικοποίηση δεδομένων (Admin, user1, user2)
        new MemoryInitializer().prepareData();
        view = new LoginViewStub();
        presenter = new LoginPresenter();
        presenter.setView(view);
    }

    /**
     * Ελέγχει την επιτυχή σύνδεση ενός Πελάτη (Customer).
     * Επιβεβαιώνει ότι:
     * Ο χρήστης πλοηγείται στην αρχική οθόνη πελατών.
     * Το Session ενημερώνεται σωστά με τον συνδεδεμένο χρήστη.
     */
    @Test
    public void testLoginSuccessCustomer() {
        presenter.login("user1", "1234");
        // Ελέγχουμε αν πήγαμε στο Customer Home
        Assert.assertTrue(view.navigateToCustomerCalled);
        // Ελέγχουμε αν το Session ενημερώθηκε
        Assert.assertNotNull(Session.getInstance().getLoggedUser());
        Assert.assertEquals("user1", Session.getInstance().getLoggedUser().getUsername());
    }

    /**
     * Ελέγχει την επιτυχή σύνδεση ενός Ιδιοκτήτη (Owner).
     * Επιβεβαιώνει ότι ο χρήστης πλοηγείται στην οθόνη διαχείρισης (Admin Home).
     */
    @Test
    public void testLoginSuccessOwner() {
        presenter.login("admin", "admin123");
        Assert.assertTrue(view.navigateToAdminCalled);
    }

    /**
     * Ελέγχει τη συμπεριφορά του συστήματος σε περίπτωση αποτυχίας σύνδεσης.
     * Δοκιμάζει την εισαγωγή λανθασμένου κωδικού και επιβεβαιώνει ότι
     * εμφανίζεται το κατάλληλο μήνυμα σφάλματος στο View.
     */
    @Test
    public void testLoginFailure() {
        presenter.login("user1", "wrongpass");
        Assert.assertEquals("Λάθος όνομα χρήστη ή κωδικός.", view.errorMsg);
    }

    // --- Stub View για να "κατασκοπεύουμε" τι κάνει ο Presenter ---

}