package gr.softeng.team14.memorydao;

import java.util.ArrayList;
import java.util.List;
import gr.softeng.team14.dao.StoreDAO;
import gr.softeng.team14.domain.Store;

/**
 * Υλοποίηση του DAO για τα καταστήματα (Store).
 * Τα δεδομένα αποθηκεύονται σε μια στατική λίστα, η οποία χάνεται όταν τερματιστεί η εφαρμογή.
 */
public class MemoryStoreDAO implements StoreDAO {
    protected static List<Store> entities = new ArrayList<>();

    @Override
    public void save(Store entity) {
        if (!entities.contains(entity)) {
            entities.add(entity);
        }
    }

    @Override
    public void delete(Store entity) {
        entities.remove(entity);
    }

    @Override
    public List<Store> findAll() {
        return new ArrayList<>(entities);
    }
}