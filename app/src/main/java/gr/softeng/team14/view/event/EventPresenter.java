package gr.softeng.team14.view.event;

import java.util.List;

import gr.softeng.team14.dao.EventDAO;
import gr.softeng.team14.domain.Event;
import gr.softeng.team14.memorydao.MemoryEventDAO;

public class EventPresenter {

    private EventView view;
    private EventDAO eventDAO;

    public EventPresenter() {
        this.eventDAO = new MemoryEventDAO();
    }

    public void setView(EventView view) {
        this.view = view;
        loadEvents();
    }

    private void loadEvents() {
        List<Event> events = eventDAO.findAll();
        view.displayEvents(events);
    }

    public void onEventSelected(Event event) {
        String message = "Περιγραφή: " + event.getDescription() + "\n\nΑπαιτήσεις: " + event.getRequirements();
        view.showEventDetails(event.getTitle(), message);
    }
}