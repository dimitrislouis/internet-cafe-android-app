package gr.softeng.team14.view.register;

import gr.softeng.team14.domain.Address;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class RegisterPresenter {

    private RegisterView view;
    private MemoryRepository repository;

    public RegisterPresenter() {
        this.repository = MemoryRepository.getInstance();
    }

    public void setView(RegisterView view) {
        this.view = view;
    }

    /**
     * Η μέθοδος δέχεται τα δεδομένα από το Activity
     */
    public void signUp(String name, String surname, String phone, String email,
                       String street, String city, String zip,
                       String username, String password, String confirmPassword) {

        // 1. Έλεγχος Υποχρεωτικών Πεδίων
        if (name.isEmpty() || surname.isEmpty() || email.isEmpty() ||
                username.isEmpty() || password.isEmpty() || street.isEmpty()) {
            view.showError("Παρακαλώ συμπληρώστε τα υποχρεωτικά πεδία.");
            return;
        }

        // 2. Έλεγχος αν ταιριάζουν οι κωδικοί
        if (!password.equals(confirmPassword)) {
            view.showError("Οι κωδικοί πρόσβασης δεν ταιριάζουν.");
            return;
        }

        // 3. Δημιουργία Address
        Address address;
        try {
            // ΔΙΟΡΘΩΣΗ: Ο constructor της Address θέλει (String, int, String, String).
            // Επειδή στο XML παίρνουμε την οδό ως String (π.χ. "Πανεπιστημίου 10"),
            // βάζουμε το 0 ως αριθμό για να ικανοποιήσουμε τον constructor.
            address = new Address(street, 0, city, zip);

        } catch (Exception e) {
            view.showError("Σφάλμα στη διεύθυνση: " + e.getMessage());
            return;
        }

        // 4. Δημιουργία και Αποθήκευση Customer
        try {
            // Ενώνουμε Όνομα και Επώνυμο
            String fullName = name + " " + surname;

            // Δημιουργία Customer
            Customer newCustomer = new Customer(username, password, email, fullName, address);

            // Αποθήκευση στο MemoryRepository
            // ΠΡΟΣΟΧΗ: Βεβαιώσου ότι έχεις προσθέσει τη μέθοδο setCurrentCustomer στο MemoryRepository
            repository.setCurrentCustomer(newCustomer);

            view.showSuccessMessage("Επιτυχής εγγραφή: " + username);
            view.finishActivity();

        } catch (Exception e) {
            view.showError("Σφάλμα κατά την εγγραφή: " + e.getMessage());
        }
    }
}