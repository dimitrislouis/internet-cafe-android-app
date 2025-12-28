package gr.softeng.team14.view.wallet;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import gr.softeng.team14.R;

public class WalletActivity extends AppCompatActivity implements WalletView {

    private WalletViewModel viewModel;
    private WalletPresenter presenter;

    private TextView txtBalance;
    private EditText etAmount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet);

        // Αρχικοποίηση View Elements
        txtBalance = findViewById(R.id.txtBalance);
        etAmount = findViewById(R.id.etAmount);
        Button btnDeposit = findViewById(R.id.btnDeposit);
        Button btnWithdraw = findViewById(R.id.btnWithdraw);

        // Αρχικοποίηση MVP + ViewModel
        viewModel = new ViewModelProvider(this).get(WalletViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this); // Αυτό θα καλέσει αυτόματα και την ενημέρωση του υπολοίπου

        // Listeners - Απλά καλούν τον Presenter
        btnDeposit.setOnClickListener(v ->
                presenter.deposit(etAmount.getText().toString())
        );

        btnWithdraw.setOnClickListener(v ->
                presenter.withdraw(etAmount.getText().toString())
        );
    }

    // --- Υλοποίηση του WalletView ---

    @Override
    public void setBalance(String amount) {
        txtBalance.setText(amount);
    }

    @Override
    public void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}