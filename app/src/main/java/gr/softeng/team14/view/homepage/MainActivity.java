package gr.softeng.team14.view.homepage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import gr.softeng.team14.R;
import gr.softeng.team14.view.booking.storelist.StoreListActivity;
import gr.softeng.team14.view.event.EventActivity;
import gr.softeng.team14.view.history.ReservationHistoryActivity; // <--- Import
import gr.softeng.team14.view.login.LoginActivity;
import gr.softeng.team14.view.wallet.WalletActivity;

public class MainActivity extends AppCompatActivity implements MainView {

    private MainViewModel viewModel;
    private MainPresenter presenter;
    private TextView txtWelcome, txtBalance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtWelcome = findViewById(R.id.txtWelcome);
        txtBalance = findViewById(R.id.txtBalance);

        Button btnBook = findViewById(R.id.btnBookPC);
        Button btnWallet = findViewById(R.id.btnGoToWallet);
        Button btnEvents = findViewById(R.id.btnViewEvents);
        Button btnHistory = findViewById(R.id.btnHistory); // <--- ΝΕΟ
        Button btnLogout = findViewById(R.id.btnLogout);

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        btnBook.setOnClickListener(v -> presenter.onBookPressed());
        btnWallet.setOnClickListener(v -> presenter.onWalletPressed());
        btnEvents.setOnClickListener(v -> presenter.onEventsPressed());


        btnHistory.setOnClickListener(v -> presenter.onHistoryPressed());

        btnLogout.setOnClickListener(v -> presenter.onLogoutPressed());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (presenter != null) {
            presenter.refreshInfo();
        }
    }

    @Override public void setWelcomeMessage(String message) { txtWelcome.setText(message); }
    @Override public void setBalance(String balance) { txtBalance.setText(balance); }
    @Override public void navigateToStoreList() { startActivity(new Intent(this, StoreListActivity.class)); }
    @Override public void navigateToWallet() { startActivity(new Intent(this, WalletActivity.class)); }
    @Override public void navigateToEvents() { startActivity(new Intent(this, EventActivity.class)); }
    @Override public void navigateToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }


    @Override
    public void navigateToHistory() {
        startActivity(new Intent(this, ReservationHistoryActivity.class));
    }
}