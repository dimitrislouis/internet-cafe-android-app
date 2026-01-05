package gr.softeng.team14.util;

import gr.softeng.team14.domain.User;

/**
 * Βοηθητική κλάση που διαχειρίζεται την τρέχουσα συνεδρία (Session) του χρήστη.
 * Ακολουθεί το πρότυπο Singleton για να υπάρχει μόνο ένα instance σε όλη την εφαρμογή.
 */
public class Session {
    private static Session instance;
    private User loggedUser;

    /**
     * Ιδιωτικός κατασκευαστής για να αποτραπεί η δημιουργία αντικειμένων εκτός της κλάσης.
     */
    private Session() {}

    /**
     * Επιστρέφει το μοναδικό στιγμιότυπο (instance) του Session.
     * @return Το αντικείμενο Session.
     */
    public static Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }

    /**
     * Ορίζει τον χρήστη που συνδέθηκε στην εφαρμογή.
     * @param user Ο χρήστης (Πελάτης ή Ιδιοκτήτης).
     */
    public void setLoggedUser(User user) {
        this.loggedUser = user;
    }

    /**
     * Επιστρέφει τον τρέχοντα συνδεδεμένο χρήστη.
     * @return Το αντικείμενο User ή null αν δεν υπάρχει σύνδεση.
     */
    public User getLoggedUser() {
        return loggedUser;
    }

    /**
     * Αποσυνδέει τον χρήστη καθαρίζοντας το session.
     */
    public void logout() {
        this.loggedUser = null;
    }

    /**
     * Ελέγχει αν υπάρχει συνδεδεμένος χρήστης.
     * @return true αν υπάρχει συνδεδεμένος χρήστης, αλλιώς false.
     */
    public boolean isLoggedIn() {
        return loggedUser != null;
    }
}