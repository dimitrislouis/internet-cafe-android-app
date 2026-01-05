package gr.softeng.team14.view.homepage;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.memorydao.MemoryCustomerDAO;
import gr.softeng.team14.memorydao.MemoryInitializer;
import gr.softeng.team14.util.Session;

public class MainPresenterTest {

    private MainPresenter presenter;
    private MainViewStub view;

    @Before
    public void setUp() {
        // ΣΗΜΑΝΤΙΚΟ: Καθαρισμός δεδομένων πριν από κάθε test
        MemoryInitializer initializer = new MemoryInitializer();
        initializer.eraseData();
        initializer.prepareData();

        view = new MainViewStub();
        presenter = new MainPresenter();
    }

    @Test
    public void testRefreshInfo() {
        // Συνδέουμε τον user1
        Customer c = new MemoryCustomerDAO().findByUsername("user1");
        Session.getInstance().setLoggedUser(c);

        presenter.setView(view);

        Assert.assertEquals("Γεια σου, Νίκος Παππάς", view.welcomeMsg);
        Assert.assertEquals("50.00 €", view.balanceMsg);
    }

    @Test
    public void testLogout() {
        presenter.setView(view);
        presenter.onLogoutPressed();

        Assert.assertNull(Session.getInstance().getLoggedUser());
        Assert.assertTrue(view.navigateToLoginCalled);
    }

    // --- Stub View ---
    private static class MainViewStub implements MainView {
        String welcomeMsg = "";
        String balanceMsg = "";
        boolean navigateToLoginCalled = false;

        @Override
        public void setWelcomeMessage(String message) { welcomeMsg = message; }
        @Override
        public void setBalance(String balance) { balanceMsg = balance; }
        @Override
        public void navigateToStoreList() {}
        @Override
        public void navigateToWallet() {}
        @Override
        public void navigateToEvents() {}
        @Override
        public void navigateToHistory() {}
        @Override
        public void navigateToLogin() { navigateToLoginCalled = true; }
    }
}