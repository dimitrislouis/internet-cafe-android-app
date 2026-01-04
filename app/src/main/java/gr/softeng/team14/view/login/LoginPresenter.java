package gr.softeng.team14.view.login;

import gr.softeng.team14.dao.CustomerDAO;
import gr.softeng.team14.dao.OwnerDAO;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.Owner;
import gr.softeng.team14.memorydao.MemoryCustomerDAO;
import gr.softeng.team14.memorydao.MemoryOwnerDAO;
import gr.softeng.team14.util.Session;

public class LoginPresenter {

    private LoginView view;
    private CustomerDAO customerDAO;
    private OwnerDAO ownerDAO;

    public LoginPresenter() {
        this.customerDAO = new MemoryCustomerDAO();
        this.ownerDAO = new MemoryOwnerDAO();
    }

    public void setView(LoginView view) {
        this.view = view;
    }

    public void login(String username, String password) {
        // 1. Έλεγχος αν είναι Πελάτης
        Customer customer = customerDAO.findByUsername(username);
        if (customer != null && customer.getPassword().equals(password)) {
            Session.getInstance().setLoggedUser(customer);
            view.navigateToCustomerHome();
            return;
        }

        // 2. Έλεγχος αν είναι Ιδιοκτήτης
        Owner owner = ownerDAO.findByUsername(username);
        if (owner != null && owner.getPassword().equals(password)) {
            Session.getInstance().setLoggedUser(owner);
            view.navigateToAdminHome();
            return;
        }

        view.showLoginError("Λάθος όνομα χρήστη ή κωδικός.");
    }
}