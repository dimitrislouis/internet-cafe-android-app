package gr.softeng.team14.view.event;

import androidx.lifecycle.ViewModel;

public class EventViewModel extends ViewModel {
    private EventPresenter presenter;

    public EventViewModel() {
        this.presenter = new EventPresenter();
    }

    public EventPresenter getPresenter() {
        return presenter;
    }
}