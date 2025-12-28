package gr.softeng.team14.view.booking.reservation.completed;

import androidx.lifecycle.ViewModel;

public class CompletedViewModel extends ViewModel {
    private CompletedPresenter presenter;

    public CompletedViewModel() {
        this.presenter = new CompletedPresenter();
    }

    public CompletedPresenter getPresenter() {
        return presenter;
    }
}