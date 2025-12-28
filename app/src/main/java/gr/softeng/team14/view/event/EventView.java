package gr.softeng.team14.view.event;

import java.util.List;
import gr.softeng.team14.domain.Event;

public interface EventView {
    void displayEvents(List<Event> events);
    void showEventDetails(String title, String message);
}