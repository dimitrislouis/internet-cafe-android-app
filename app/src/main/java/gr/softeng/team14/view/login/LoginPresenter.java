package gr.softeng.team14.view.login;

import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class LoginPresenter {

    private LoginView view;

    public void setView(LoginView view) {
        this.view = view;
    }

    public void login(String username, String password) {
        // Η λογική ελέγχου μεταφέρθηκε εδώ
        Customer c = MemoryRepository.getInstance().getCurrentCustomer();

        if (c.getUsername().equals(username) && c.getPassword().equals(password)) {
            view.showLoginSuccess();
        } else {
            view.showLoginError("Λάθος στοιχεία");
        }
    }
}