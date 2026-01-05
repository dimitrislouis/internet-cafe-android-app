package gr.softeng.team14.view.booking.reservation;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.memorydao.MemoryCustomerDAO;
import gr.softeng.team14.memorydao.MemoryInitializer;
import gr.softeng.team14.util.Session;

public class ReservationPresenterTest {

    private ReservationPresenter presenter;
    private ReservationViewStub view;
    private Customer customer;

    @Before
    public void setUp() {
        new MemoryInitializer().prepareData();
        // user1 (50 ευρώ)
        customer = new MemoryCustomerDAO().findByUsername("user1");
        Session.getInstance().setLoggedUser(customer);

        view = new ReservationViewStub();
        presenter = new ReservationPresenter();
        presenter.setView(view);
    }

    @Test
    public void testReservationSuccess() {
        // Φόρτωση PC #1 (Διαθέσιμο)
        presenter.loadPC(1);

        // Κάνουμε κράτηση για 2 ώρες. Τιμή: 1.25 * 2 = 2.50 ευρώ
        presenter.confirmReservation("2");

        // Έλεγχος:
        // 1. Μειώθηκαν τα λεφτά; (50 - 2.5 = 47.5)
        Assert.assertEquals(47.5, customer.getDigitalWallet().getBalance(), 0.01);

        // 2. Προστέθηκε στο ιστορικό;
        Assert.assertEquals(1, customer.getReservationList().size());

        // 3. Εμφανίστηκε επιτυχία;
        Assert.assertTrue(view.successMsg.contains("Επιτυχία"));
    }

    @Test
    public void testReservationInsufficientFunds() {
        presenter.loadPC(1);
        // Προσπάθεια για 100 ώρες -> 125 ευρώ (έχει 50)
        presenter.confirmReservation("100");

        Assert.assertTrue(view.errorMsg.contains("Ανεπαρκές υπόλοιπο"));
        Assert.assertEquals(1, customer.getReservationList().size());
    }

    private static class ReservationViewStub implements ReservationView {
        String successMsg = "";
        String errorMsg = "";

        @Override
        public void showPCInfo(String pcName) {}
        @Override
        public void showSuccessMessage(String message) { successMsg = message; }
        @Override
        public void showError(String message) { errorMsg = message; }
        @Override
        public void finishActivity() {}
        @Override
        public void navigateToCompleted(String message) { successMsg = message; }
    }
}