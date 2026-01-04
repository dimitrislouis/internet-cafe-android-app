package gr.softeng.team14.view.homepage;

public interface MainView {
    void setWelcomeMessage(String message);
    void setBalance(String balance);

    void navigateToStoreList();
    void navigateToWallet();
    void navigateToEvents();
    void navigateToHistory(); // <--- ΝΕΟ
    void navigateToLogin();
}