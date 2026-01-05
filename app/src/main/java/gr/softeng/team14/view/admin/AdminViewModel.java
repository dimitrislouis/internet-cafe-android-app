package gr.softeng.team14.view.admin;

import androidx.lifecycle.ViewModel;

public class AdminViewModel extends ViewModel {
    private AdminPresenter presenter;

    public AdminViewModel() {
        this.presenter = new AdminPresenter();
    }

    public AdminPresenter getPresenter() {
        return presenter;
    }
}