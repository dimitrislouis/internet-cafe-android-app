package gr.softeng.team14.view.history;

import androidx.lifecycle.ViewModel;

public class ReservationHistoryViewModel extends ViewModel {
    private ReservationHistoryPresenter presenter;

    public ReservationHistoryViewModel() {
        this.presenter = new ReservationHistoryPresenter();
    }

    public ReservationHistoryPresenter getPresenter() {
        return presenter;
    }
}