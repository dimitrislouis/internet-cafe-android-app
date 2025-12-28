package gr.softeng.team14.view.booking.storelist;

import java.util.List;
import gr.softeng.team14.domain.Store;

public interface StoreListView {
    void showStoreList(List<Store> stores);
    void navigateToBooking(int storeIndex);
}