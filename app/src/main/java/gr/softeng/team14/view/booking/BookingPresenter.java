package gr.softeng.team14.view.booking;

import java.util.List;

import gr.softeng.team14.domain.Store;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class BookingPresenter {

    private BookingView view;

    public void setView(BookingView view) {
        this.view = view;
    }

    public void loadPCs(int storeIndex) {
        try {
            List<Store> stores = MemoryRepository.getInstance().getStores();

            if (storeIndex >= 0 && storeIndex < stores.size()) {
                Store store = stores.get(storeIndex);
                // Επιστρέφουμε τη λίστα στο View για να την δείξει
                view.showPCList(store.getPCList());
            } else {
                view.showError("Το κατάστημα δεν βρέθηκε.");
            }
        } catch (Exception e) {
            view.showError("Σφάλμα κατά τη φόρτωση των υπολογιστών.");
        }
    }
}