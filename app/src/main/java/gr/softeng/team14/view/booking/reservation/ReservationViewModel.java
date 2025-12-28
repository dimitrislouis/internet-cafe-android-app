package gr.softeng.team14.view.booking.reservation;

import androidx.lifecycle.ViewModel;

public class ReservationViewModel extends ViewModel {
    private ReservationPresenter presenter;

    public ReservationViewModel() {
        // Δημιουργούμε τον Presenter εδώ
        this.presenter = new ReservationPresenter();
    }

    public ReservationPresenter getPresenter() {
        return presenter;
    }
}