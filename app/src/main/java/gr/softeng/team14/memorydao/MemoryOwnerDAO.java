package gr.softeng.team14.memorydao;

import java.util.ArrayList;
import java.util.List;
import gr.softeng.team14.dao.OwnerDAO;
import gr.softeng.team14.domain.Owner;

/**
 * Υλοποίηση του DAO για τους ιδιοκτήτες (Owner).
 */
public class MemoryOwnerDAO implements OwnerDAO {
    protected static List<Owner> entities = new ArrayList<>();

    @Override
    public void save(Owner entity) {
        if (!entities.contains(entity)) {
            entities.add(entity);
        }
    }

    @Override
    public void delete(Owner entity) {
        entities.remove(entity);
    }

    @Override
    public List<Owner> findAll() {
        return new ArrayList<>(entities);
    }

    /**
     * Αναζητά ιδιοκτήτη με βάση το username.
     * @param username Το όνομα χρήστη προς αναζήτηση.
     * @return Το αντικείμενο Owner αν βρεθεί, αλλιώς null.
     */
    @Override
    public Owner findByUsername(String username) {
        for (Owner owner : entities) {
            if (owner.getUsername().equals(username)) {
                return owner;
            }
        }
        return null;
    }
}