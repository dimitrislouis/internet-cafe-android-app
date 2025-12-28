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
import gr.softeng.team14.view.wallet.WalletActivity;

public class MainActivity extends AppCompatActivity implements MainView {

    private MainViewModel viewModel;
    private MainPresenter presenter;

    private TextView txtWelcome;
    private TextView txtBalance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // UI Initialization
        txtWelcome = findViewById(R.id.txtWelcome);
        txtBalance = findViewById(R.id.txtBalance);
        Button btnBook = findViewById(R.id.btnBookPC);
        Button btnWallet = findViewById(R.id.btnGoToWallet);
        Button btnEvents = findViewById(R.id.btnViewEvents);

        // MVP Initialization
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        // Setup Listeners
        btnBook.setOnClickListener(v -> presenter.onBookPressed());
        btnWallet.setOnClickListener(v -> presenter.onWalletPressed());
        btnEvents.setOnClickListener(v -> presenter.onEventsPressed());
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Ζητάμε από τον Presenter να ξαναφορτώσει τα δεδομένα (π.χ. αν άλλαξε το υπόλοιπο)
        if (presenter != null) {
            presenter.refreshInfo();
        }
    }

    // --- View Implementation ---

    @Override
    public void setWelcomeMessage(String message) {
        txtWelcome.setText(message);
    }

    @Override
    public void setBalance(String balance) {
        txtBalance.setText(balance);
    }

    @Override
    public void navigateToStoreList() {
        startActivity(new Intent(this, StoreListActivity.class));
    }

    @Override
    public void navigateToWallet() {
        startActivity(new Intent(this, WalletActivity.class));
    }

    @Override
    public void navigateToEvents() {
        startActivity(new Intent(this, EventActivity.class));
    }
}