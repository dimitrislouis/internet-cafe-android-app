package gr.softeng.team14.view.booking.storelist;

import androidx.lifecycle.ViewModel;

public class StoreListViewModel extends ViewModel {
    private StoreListPresenter presenter;

    public StoreListViewModel() {
        this.presenter = new StoreListPresenter();
    }

    public StoreListPresenter getPresenter() {
        return presenter;
    }
}