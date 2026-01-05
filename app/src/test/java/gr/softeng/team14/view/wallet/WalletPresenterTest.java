package gr.softeng.team14.view.wallet;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.memorydao.MemoryCustomerDAO;
import gr.softeng.team14.memorydao.MemoryInitializer;
import gr.softeng.team14.util.Session;

/**
 * Κλάση ελέγχου για τον {@link WalletPresenter}.
 * Ελέγχει τις λειτουργίες του ψηφιακού πορτοφολιού, συγκεκριμένα την κατάθεση
 * και την ανάληψη χρημάτων, καθώς και τους ελέγχους επάρκειας υπολοίπου.
 */
public class WalletPresenterTest {

    private WalletPresenter presenter;
    private WalletViewStub view;
    private Customer customer;

    /**
     * Προετοιμασία περιβάλλοντος.
     * Καθαρίζει τα δεδομένα, τα αρχικοποιεί ξανά και συνδέει τον χρήστη "user1".
     */
    @Before
    public void setUp() {
        MemoryInitializer initializer = new MemoryInitializer();
        initializer.eraseData(); // <--- ΣΗΜΑΝΤΙΚΗ ΠΡΟΣΘΗΚΗ: Καθαρισμός προηγούμενων δεδομένων
        initializer.prepareData();

        // Συνδέουμε τον user1 (που έχει 50 ευρώ αρχικά)
        customer = new MemoryCustomerDAO().findByUsername("user1");
        Session.getInstance().setLoggedUser(customer);

        view = new WalletViewStub();
        presenter = new WalletPresenter();
        presenter.setView(view);
    }

    /**
     * Ελέγχει τη λειτουργία της κατάθεσης (Deposit).
     * Επιβεβαιώνει ότι το υπόλοιπο αυξάνεται σωστά μετά από μια κατάθεση
     * και ότι εμφανίζεται μήνυμα επιτυχίας.
     */
    @Test
    public void testDeposit() {
        presenter.deposit("20");
        // 50 + 20 = 70
        Assert.assertEquals(70.0, customer.getDigitalWallet().getBalance(), 0.01);
        Assert.assertEquals("Η κατάθεση έγινε!", view.toastMsg);
    }

    /**
     * Ελέγχει την επιτυχή ανάληψη (Withdraw).
     * Επιβεβαιώνει ότι το υπόλοιπο μειώνεται σωστά όταν υπάρχει επάρκεια χρημάτων.
     */
    @Test
    public void testWithdrawSuccess() {
        presenter.withdraw("10");
        // 50 - 10 = 40
        Assert.assertEquals(40.0, customer.getDigitalWallet().getBalance(), 0.01);
        Assert.assertEquals("Η ανάληψη ολοκληρώθηκε!", view.toastMsg);
    }

    /**
     * Ελέγχει την αποτυχία ανάληψης λόγω ανεπαρκούς υπολοίπου.
     * Επιβεβαιώνει ότι αν ζητηθεί ποσό μεγαλύτερο από το διαθέσιμο,
     * το υπόλοιπο παραμένει αμετάβλητο και εμφανίζεται μήνυμα σφάλματος.
     */
    @Test
    public void testWithdrawFailure() {
        presenter.withdraw("100"); // Έχει μόνο 50
        Assert.assertEquals(50.0, customer.getDigitalWallet().getBalance(), 0.01); // Δεν άλλαξε
        Assert.assertEquals("Ανεπαρκές υπόλοιπο!", view.toastMsg);
    }

    // --- Stub View ---

}