package gr.softeng.team14.view.event;

import java.util.List;

import gr.softeng.team14.domain.Event;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class EventPresenter {

    private EventView view;

    public void setView(EventView view) {
        this.view = view;
        loadEvents();
    }

    private void loadEvents() {
        // Λήψη του πρώτου καταστήματος όπως στον αρχικό κώδικα
        List<Store> stores = MemoryRepository.getInstance().getStores();

        if (!stores.isEmpty()) {
            Store store = stores.get(0);
            view.displayEvents(store.getEventList());
        }
    }

    // Όταν ο χρήστης πατήσει ένα event, ο Presenter αποφασίζει τι θα δείξει
    public void onEventSelected(Event event) {
        String message = "Περιγραφή: " + event.getDescription() + "\n\nΑπαιτήσεις: " + event.getRequirements();
        view.showEventDetails(event.getTitle(), message);
    }
}