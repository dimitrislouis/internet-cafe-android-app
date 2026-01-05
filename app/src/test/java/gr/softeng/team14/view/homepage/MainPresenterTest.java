package gr.softeng.team14.view.homepage;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.memorydao.MemoryCustomerDAO;
import gr.softeng.team14.memorydao.MemoryInitializer;
import gr.softeng.team14.util.Session;

/**
 * Κλάση ελέγχου για τον {@link MainPresenter} (Αρχική Οθόνη).
 * Ελέγχει την ορθή εμφάνιση των πληροφοριών του χρήστη (όνομα, υπόλοιπο)
 * και τη λειτουργία της αποσύνδεσης (Logout).
 */
public class MainPresenterTest {

    private MainPresenter presenter;
    private MainViewStub view;

    /**
     * Προετοιμασία περιβάλλοντος δοκιμής.
     * Καθαρίζει και επαναδημιουργεί τα δεδομένα για να εξασφαλίσει καθαρή κατάσταση (clean state).
     */
    @Before
    public void setUp() {
        // ΣΗΜΑΝΤΙΚΟ: Καθαρισμός δεδομένων πριν από κάθε test
        MemoryInitializer initializer = new MemoryInitializer();
        initializer.eraseData();
        initializer.prepareData();

        view = new MainViewStub();
        presenter = new MainPresenter();
    }

    /**
     * Ελέγχει αν η οθόνη ενημερώνεται σωστά με τα στοιχεία του συνδεδεμένου χρήστη.
     * Συνδέει χειροκίνητα τον χρήστη "user1" στο Session και καλεί τη μέθοδο ενημέρωσης
     * του Presenter. Επιβεβαιώνει ότι το μήνυμα καλωσορίσματος και το υπόλοιπο είναι σωστά.
     */
    @Test
    public void testRefreshInfo() {
        // Συνδέουμε τον user1
        Customer c = new MemoryCustomerDAO().findByUsername("user1");
        Session.getInstance().setLoggedUser(c);

        presenter.setView(view);

        Assert.assertEquals("Γεια σου, Νίκος Παππάς", view.welcomeMsg);
        Assert.assertEquals("50,00 €", view.balanceMsg);
    }

    /**
     * Ελέγχει τη λειτουργία της αποσύνδεσης.
     * Επιβεβαιώνει ότι μετά το πάτημα του κουμπιού Logout, ο χρήστης αφαιρείται
     * από το Session και πλοηγείται στην οθόνη εισόδου.
     */
    @Test
    public void testLogout() {
        presenter.setView(view);
        presenter.onLogoutPressed();

        Assert.assertNull(Session.getInstance().getLoggedUser());
        Assert.assertTrue(view.navigateToLoginCalled);
    }

    /**
     * Ελέγχει τη λειτουργία πλοήγησης στην οθόνη κρατήσεων (Book).
     * Επιβεβαιώνει ότι όταν πατηθεί το κουμπί για νέα κράτηση,
     * ο χρήστης ανακατευθύνεται στη λίστα των διαθέσιμων καταστημάτων.
     */
    @Test
    public void testOnBookPressed() {
        presenter.setView(view);
        presenter.onBookPressed();

        Assert.assertTrue(view.navigateToStoreListCalled);
    }

    /**
     * Ελέγχει τη λειτουργία πλοήγησης στο ψηφιακό πορτοφόλι (Wallet).
     * Επιβεβαιώνει ότι όταν ο χρήστης επιλέξει το πορτοφόλι,
     * το View λαμβάνει την εντολή να ανοίξει την οθόνη του Wallet.
     */
    @Test
    public void testOnWalletPressed() {
        presenter.setView(view);
        presenter.onWalletPressed();

        Assert.assertTrue(view.navigateToWalletCalled);
    }

    /**
     * Ελέγχει τη λειτουργία πλοήγησης στην οθόνη εκδηλώσεων (Events).
     * Επιβεβαιώνει ότι όταν πατηθεί το κουμπί των εκδηλώσεων,
     * πραγματοποιείται η μετάβαση στην αντίστοιχη οθόνη προβολής των events.
     */
    @Test
    public void testOnEventsPressed() {
        presenter.setView(view);
        presenter.onEventsPressed();

        Assert.assertTrue(view.navigateToEventsCalled);
    }

    /**
     * Ελέγχει τη λειτουργία πλοήγησης στο ιστορικό (History).
     * Επιβεβαιώνει ότι όταν ο χρήστης επιλέξει να δει το ιστορικό του,
     * καλείται η σωστή μέθοδος πλοήγησης προς την οθόνη του ιστορικού.
     */
    @Test
    public void testOnHistoryPressed() {
        presenter.setView(view);
        presenter.onHistoryPressed();

        Assert.assertTrue(view.navigateToHistoryCalled);
    }

}