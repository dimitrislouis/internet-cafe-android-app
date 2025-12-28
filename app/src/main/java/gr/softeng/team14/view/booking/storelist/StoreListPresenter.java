package gr.softeng.team14.view.booking.storelist;

import java.util.List;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class StoreListPresenter {

    private StoreListView view;

    public void setView(StoreListView view) {
        this.view = view;
        loadStores();
    }

    private void loadStores() {
        List<Store> stores = MemoryRepository.getInstance().getStores();
        if (view != null) {
            view.showStoreList(stores);
        }
    }

    public void onStoreSelected(int index) {
        // Εδώ θα μπορούσαμε να κάνουμε ελέγχους (π.χ. αν είναι ανοιχτό το κατάστημα)
        // Προς το παρόν απλά προχωράμε στην κράτηση
        if (view != null) {
            view.navigateToBooking(index);
        }
    }
}