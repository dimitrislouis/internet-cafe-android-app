package gr.softeng.team14.view.admin.event;

import androidx.lifecycle.ViewModel;

public class AddEventViewModel extends ViewModel {
    private AddEventPresenter presenter;

    public AddEventViewModel() {
        this.presenter = new AddEventPresenter();
    }

    public AddEventPresenter getPresenter() {
        return presenter;
    }
}