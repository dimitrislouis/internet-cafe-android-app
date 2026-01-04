package gr.softeng.team14.view.booking;

import java.util.List;

import gr.softeng.team14.dao.StoreDAO;
import gr.softeng.team14.domain.PC;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.memorydao.MemoryStoreDAO;

public class BookingPresenter {

    private BookingView view;
    private StoreDAO storeDAO;

    public BookingPresenter() {
        this.storeDAO = new MemoryStoreDAO();
    }

    public void setView(BookingView view) {
        this.view = view;
    }

    public void loadPCs(int storeIndex) {
        try {
            List<Store> stores = storeDAO.findAll();

            if (storeIndex >= 0 && storeIndex < stores.size()) {
                Store store = stores.get(storeIndex);
                view.showPCList(store.getPCList());
            } else {
                view.showError("Το κατάστημα δεν βρέθηκε.");
            }
        } catch (Exception e) {
            view.showError("Σφάλμα κατά τη φόρτωση των υπολογιστών.");
        }
    }

    // ΝΕΟ: Όταν επιλεγεί ένα PC, λέμε στο View να αλλάξει οθόνη
    public void onPCSelected(PC pc) {
        if (view != null) {
            view.navigateToReservation(pc.getID());
        }
    }
}