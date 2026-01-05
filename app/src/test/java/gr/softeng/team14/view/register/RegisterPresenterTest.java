package gr.softeng.team14.view.register;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import gr.softeng.team14.memorydao.MemoryCustomerDAO;
import gr.softeng.team14.memorydao.MemoryInitializer;

/**
 * Κλάση ελέγχου για τον {@link RegisterPresenter}.
 * Δοκιμάζει τη διαδικασία εγγραφής νέου χρήστη, καλύπτοντας σενάρια επιτυχίας,
 * ασυμφωνίας κωδικών και προσπάθειας εγγραφής με ήδη υπάρχον username.
 */
public class RegisterPresenterTest {

    private RegisterPresenter presenter;
    private RegisterViewStub view;

    /**
     * Αρχικοποίηση δεδομένων και Presenter.
     */
    @Before
    public void setUp() {
        new MemoryInitializer().prepareData(); // Καθαρίζει και γεμίζει δεδομένα
        view = new RegisterViewStub();
        presenter = new RegisterPresenter();
        presenter.setView(view);
    }
    /**
     * Ελέγχει την επιτυχή εγγραφή ενός νέου χρήστη.
     * Επιβεβαιώνει ότι εμφανίζεται μήνυμα επιτυχίας και ότι ο χρήστης
     * έχει αποθηκευτεί σωστά στη βάση δεδομένων (DAO).
     */
    @Test
    public void testSignUpSuccess() {
        presenter.signUp("New", "User", "6900000000", "new@test.gr",
                "Street","11", "City", "12345",
                "newuser", "1234", "1234");

        Assert.assertEquals("Επιτυχής εγγραφή: newuser", view.successMsg);
        // Ελέγχουμε αν όντως μπήκε στη βάση
        Assert.assertNotNull(new MemoryCustomerDAO().findByUsername("newuser"));
    }
    /**
     * Ελέγχει την αποτυχία εγγραφής λόγω ασυμφωνίας κωδικών.
     * Επιβεβαιώνει ότι εμφανίζεται το κατάλληλο μήνυμα σφάλματος όταν
     * το Password και το Confirm Password είναι διαφορετικά.
     */
    @Test
    public void testSignUpPasswordMismatch() {
        presenter.signUp("N", "U", "1", "m", "s","3", "c", "1",
                "userX", "1234", "9999");
        Assert.assertEquals("Οι κωδικοί πρόσβασης δεν ταιριάζουν.", view.errorMsg);
    }
    /**
     * Ελέγχει την αποτυχία εγγραφής όταν το Username υπάρχει ήδη.
     * Προσπαθεί να εγγράψει χρήστη με username "user1" (που υπάρχει από την αρχικοποίηση)
     * και επιβεβαιώνει ότι το σύστημα απορρίπτει την εγγραφή.
     */
    @Test
    public void testSignUpExistingUsername() {
        // Το user1 υπάρχει ήδη από το MemoryInitializer
        presenter.signUp("N", "U", "1", "m", "s","3", "c", "1",
                "user1", "1234", "1234");
        Assert.assertEquals("Το username χρησιμοποιείται ήδη.", view.errorMsg);
    }

    /**
     * Ελέγχει εαν ο χρήστης έχει συμπληρώσει τα υποχρεωτικά πεδία.
     * Στη συγκεκριμένη περίπτωση, δεν έχει συμπληρώσει το surname.
     */
    @Test
    public void testFillNecessaryFields(){
        presenter.signUp( "U","", "1", "m", "s","3", "c", "1",
                "user1", "1234", "1234");
        Assert.assertEquals("Παρακαλώ συμπληρώστε τα υποχρεωτικά πεδία.", view.errorMsg);
    }

}