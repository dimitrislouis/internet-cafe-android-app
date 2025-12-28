package gr.softeng.team14.view.wallet;

import androidx.lifecycle.ViewModel;

public class WalletViewModel extends ViewModel {
    private WalletPresenter presenter;

    public WalletViewModel() {
        this.presenter = new WalletPresenter();
    }

    public WalletPresenter getPresenter() {
        return presenter;
    }
}