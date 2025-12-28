package gr.softeng.team14.view.homepage;

import androidx.lifecycle.ViewModel;

public class MainViewModel extends ViewModel {
    private MainPresenter presenter;

    public MainViewModel() {
        this.presenter = new MainPresenter();
    }

    public MainPresenter getPresenter() {
        return presenter;
    }
}