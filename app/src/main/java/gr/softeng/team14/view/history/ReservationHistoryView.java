package gr.softeng.team14.view.history;

import java.util.List;
import gr.softeng.team14.domain.Reservation;

public interface ReservationHistoryView {
    void showHistory(List<Reservation> history);
}