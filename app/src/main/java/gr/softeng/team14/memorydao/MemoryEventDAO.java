package gr.softeng.team14.memorydao;

import java.util.ArrayList;
import java.util.List;
import gr.softeng.team14.dao.EventDAO;
import gr.softeng.team14.domain.Event;

/**
 * Υλοποίηση του DAO για τα Εvent.
 */
public class MemoryEventDAO implements EventDAO {
    protected static List<Event> entities = new ArrayList<>();

    @Override
    public void save(Event entity) {
        if (!entities.contains(entity)) {
            entities.add(entity);
        }
    }

    @Override
    public void delete(Event entity) {
        entities.remove(entity);
    }

    @Override
    public List<Event> findAll() {
        return new ArrayList<>(entities);
    }
}