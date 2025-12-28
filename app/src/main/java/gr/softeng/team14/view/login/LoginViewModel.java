package gr.softeng.team14.view.login;

import androidx.lifecycle.ViewModel;

public class LoginViewModel extends ViewModel {
    private LoginPresenter presenter;

    public LoginViewModel() {
        this.presenter = new LoginPresenter();
    }

    public LoginPresenter getPresenter() {
        return presenter;
    }
}