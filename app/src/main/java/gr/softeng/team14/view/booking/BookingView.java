package gr.softeng.team14.view.booking;

import java.util.List;
import gr.softeng.team14.domain.PC;

public interface BookingView {
    void showPCList(List<PC> pcList);
    void showError(String message);
    void showSuccessMessage(String message);

    // ΝΕΟ: Μέθοδος για μετάβαση στην κράτηση
    void navigateToReservation(int pcId);
}