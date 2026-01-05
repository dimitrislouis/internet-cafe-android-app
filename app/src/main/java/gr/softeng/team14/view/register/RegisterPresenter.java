package gr.softeng.team14.view.register;

import gr.softeng.team14.dao.CustomerDAO;
import gr.softeng.team14.domain.Address;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.memorydao.MemoryCustomerDAO;

public class RegisterPresenter {

    private RegisterView view;
    private CustomerDAO customerDAO;

    public RegisterPresenter() {

        this.customerDAO = new MemoryCustomerDAO();
    }

    public void setView(RegisterView view) {
        this.view = view;
    }


    public void signUp(String name, String surname, String phone, String email,
                       String street,String num, String city, String zip,
                       String username, String password, String confirmPassword) {


        if (name.isEmpty() || surname.isEmpty() || email.isEmpty() ||
                username.isEmpty() || password.isEmpty() || street.isEmpty() || num.isEmpty() || city.isEmpty() || zip.isEmpty()) {
            view.showError("Παρακαλώ συμπληρώστε τα υποχρεωτικά πεδία.");
            return;
        }


        if (!password.equals(confirmPassword)) {
            view.showError("Οι κωδικοί πρόσβασης δεν ταιριάζουν.");
            return;
        }


        if (customerDAO.findByUsername(username) != null) {
            view.showError("Το username χρησιμοποιείται ήδη.");
            return;
        }


        Address address;
        try {
            int numInt = Integer.parseInt(num.trim());
            address = new Address(street, numInt, city, zip);
        } catch (Exception e) {
            view.showError("Σφάλμα στη διεύθυνση: " + e.getMessage());
            return;
        }


        try {
            String fullName = name + " " + surname;
            Customer newCustomer = new Customer(username, password, email, fullName, address);


            customerDAO.save(newCustomer);

            view.showSuccessMessage("Επιτυχής εγγραφή: " + username);
            view.finishActivity();

        } catch (Exception e) {
            view.showError("Σφάλμα κατά την εγγραφή: " + e.getMessage());
        }
    }
}