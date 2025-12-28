package gr.softeng.team14.view.booking;

import androidx.lifecycle.ViewModel;

public class BookingViewModel extends ViewModel {
    private BookingPresenter presenter;

    public BookingViewModel() {
        this.presenter = new BookingPresenter();
    }

    public BookingPresenter getPresenter() {
        return presenter;
    }
}