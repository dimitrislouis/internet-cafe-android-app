package gr.softeng.team14.view.register;

import androidx.lifecycle.ViewModel;

public class RegisterViewModel extends ViewModel {
    private RegisterPresenter presenter;

    public RegisterViewModel(){
        this.presenter = new RegisterPresenter();
    }

    public RegisterPresenter getPresenter() {
        return presenter;
    }
}
