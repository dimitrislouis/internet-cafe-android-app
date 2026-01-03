package gr.softeng.team14.view.booking.storelist;

import java.util.List;

import gr.softeng.team14.dao.StoreDAO;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.memorydao.MemoryStoreDAO;

public class StoreListPresenter {

    private StoreListView view;
    private StoreDAO storeDAO;

    public StoreListPresenter() {

        this.storeDAO = new MemoryStoreDAO();
    }

    public void setView(StoreListView view) {
        this.view = view;
        loadStores();
    }

    private void loadStores() {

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