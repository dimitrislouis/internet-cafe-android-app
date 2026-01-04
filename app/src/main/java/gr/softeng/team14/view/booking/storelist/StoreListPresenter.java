package gr.softeng.team14.view.booking.storelist;

import java.util.List;

import gr.softeng.team14.dao.StoreDAO; // <--- Import
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.memorydao.MemoryStoreDAO; // <--- Import

public class StoreListPresenter {

    private StoreListView view;
    private StoreDAO storeDAO; // <--- Νέο πεδίο

    public StoreListPresenter() {
        // Αρχικοποιούμε το DAO
        this.storeDAO = new MemoryStoreDAO();
    }

    public void setView(StoreListView view) {
        this.view = view;
        loadStores();
    }

    private void loadStores() {
        // Ζητάμε τα δεδομένα από το DAO, όχι από το MemoryRepository
        List<Store> stores = storeDAO.findAll();

        if (view != null) {
            view.showStoreList(stores);
        }
    }

    public void onStoreSelected(int index) {
        if (view != null) {
            view.navigateToBooking(index);
        }
    }
}