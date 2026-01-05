package gr.softeng.team14.view.admin.event;

import java.time.LocalDateTime;
import java.util.List;

import gr.softeng.team14.dao.EventDAO;
import gr.softeng.team14.dao.StoreDAO;
import gr.softeng.team14.domain.Event;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.memorydao.MemoryEventDAO;
import gr.softeng.team14.memorydao.MemoryStoreDAO;

public class AddEventPresenter {
    private AddEventView view;
    private EventDAO eventDAO;
    private StoreDAO storeDAO;

    public AddEventPresenter() {
        this.eventDAO = new MemoryEventDAO();
        this.storeDAO = new MemoryStoreDAO();
    }

    public void setView(AddEventView view) {
        this.view = view;
    }

    public void addEvent(String title, String desc, String req, String hour) {
        if (title.isEmpty() || desc.isEmpty() || hour.isEmpty()) {
            view.showError("Παρακαλώ συμπληρώστε όλα τα πεδία.");
            return;
        }

        List<Store> stores = storeDAO.findAll();
        if (stores.isEmpty()) {
            view.showError("Δεν βρέθηκαν καταστήματα.");
            return;
        }
        Store store = stores.get(0); // Προσθήκη στο 1ο κατάστημα (default)

        Event newEvent = new Event(title, req, desc, LocalDateTime.now().plusDays(1), hour, store);

        store.getEventList().add(newEvent);
        eventDAO.save(newEvent);

        view.showSuccess("Το Event προστέθηκε επιτυχώς!");
        view.finishActivity();
    }
}