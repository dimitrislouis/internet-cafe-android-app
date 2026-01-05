package gr.softeng.team14.memorydao;

import java.util.ArrayList;

import gr.softeng.team14.dao.UserDAO;
import gr.softeng.team14.domain.User;

/**
 * Υλοποίηση του DAO για τους Χρήστες (User).
 */
    public  class UserDAOMemory implements UserDAO {

        private static UserDAOMemory instance;
        private static ArrayList<User> users = new ArrayList<>();

        private UserDAOMemory() {}

        /**
         * Επιστρέφει το μοναδικό instance της κλάσης.
         * @return Το αντικείμενο UserDAOMemory.
         */
        public static UserDAOMemory getInstance() {
            if (instance == null) instance = new UserDAOMemory();
            return instance;
        }

    /**
     * Αποθηκεύει έναν χρήστη αν δεν υπάρχει ήδη στη λίστα.
     * @param user Ο χρήστης προς αποθήκευση.
     */
        public void save(User user) {
            if (!users.contains(user)) {   // θα δουλεύει σωστά ΜΟΝΟ αν το equals στο User είναι σωστό
                users.add(user);
            }
        }
    /**
     * Αναζητά χρήστη με βάση το username.
     * @param username Το όνομα χρήστη.
     * @return Το αντικείμενο User ή null.
     */
        public User findByUsername(String username) {
            for (User u : users) {
                if (u.getUsername().equals(username)) return u;
            }
            return null;
        }

        public boolean usernameExists(String username) {
            return findByUsername(username) != null;
        }

        public boolean emailExists(String email) {
            for (User u : users) {
                if (u.getEmail().equals(email)) return true;
            }
            return false;
        }
    }


