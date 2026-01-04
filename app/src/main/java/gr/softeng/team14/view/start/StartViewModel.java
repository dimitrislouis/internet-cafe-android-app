package gr.softeng.team14.view.start;

import androidx.lifecycle.ViewModel;

public class StartViewModel extends ViewModel {
    private StartPresenter presenter;

    public StartViewModel() {
        this.presenter = new StartPresenter();
    }

    public StartPresenter getPresenter() {
        return presenter;
    }
}