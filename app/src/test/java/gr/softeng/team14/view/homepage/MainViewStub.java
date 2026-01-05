package gr.softeng.team14.view.homepage;

    public class MainViewStub implements MainView {
        String welcomeMsg = "";
        String balanceMsg = "";
        boolean navigateToLoginCalled = false;
        boolean navigateToStoreListCalled = false;
        boolean navigateToWalletCalled = false;
        boolean navigateToEventsCalled = false;
        boolean navigateToHistoryCalled = false;

        @Override
        public void setWelcomeMessage(String message) { welcomeMsg = message; }
        @Override
        public void setBalance(String balance) { balanceMsg = balance; }
        @Override
        public void navigateToStoreList() {navigateToStoreListCalled = true;}
        @Override
        public void navigateToWallet() {navigateToWalletCalled = true;}
        @Override
        public void navigateToEvents() {navigateToEventsCalled = true;}
        @Override
        public void navigateToHistory() {navigateToHistoryCalled = true;}
        @Override
        public void navigateToLogin() { navigateToLoginCalled = true; }
    }

