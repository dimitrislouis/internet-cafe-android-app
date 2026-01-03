package gr.softeng.team14.view.login;

import gr.softeng.team14.dao.CustomerDAO;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.memorydao.MemoryCustomerDAO;
import gr.softeng.team14.util.Session; // <--- Import

public class LoginPresenter {

    private LoginView view;
    private CustomerDAO customerDAO;

    public LoginPresenter() {
        this.customerDAO = new MemoryCustomerDAO();
    }

    public void setView(LoginView view) {
        this.view = view;
    }

    public void login(String username, String password) {
        Customer attachedCustomer = customerDAO.findByUsername(username);

        if (attachedCustomer == null) {
            view.showLoginError("Ο χρήστης δεν βρέθηκε.");
            return;
        }

        if (attachedCustomer.getPassword().equals(password)) {
            Session.getInstance().setLoggedCustomer(attachedCustomer);

            view.showLoginSuccess();
        } else {
            view.showLoginError("Λάθος κωδικός πρόσβασης.");
        }
    }
}