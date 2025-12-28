package gr.softeng.team14.view.wallet;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class WalletActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet);

        Customer customer = MemoryRepository.getInstance().getCurrentCustomer();
        TextView txtBalance = findViewById(R.id.txtBalance);
        EditText etAmount = findViewById(R.id.etAmount);
        Button btnDeposit = findViewById(R.id.btnDeposit);
        Button btnWithdraw = findViewById(R.id.btnWithdraw);

        txtBalance.setText(String.format("%.2f €", customer.getDigitalWallet().getBalance()));

        btnDeposit.setOnClickListener(v -> {
            double amount = Double.parseDouble(etAmount.getText().toString());
            customer.getDigitalWallet().deposit(amount);
            txtBalance.setText(String.format("%.2f €", customer.getDigitalWallet().getBalance()));
            Toast.makeText(this, "Η κατάθεση έγινε!", Toast.LENGTH_SHORT).show();
        });

        btnWithdraw.setOnClickListener(v -> {
            try {
                double amount = Double.parseDouble(etAmount.getText().toString());
                customer.getDigitalWallet().withdraw(amount);
                txtBalance.setText(String.format("%.2f €", customer.getDigitalWallet().getBalance()));
            } catch (IllegalStateException e) {
                Toast.makeText(this, "Ανεπαρκές υπόλοιπο!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}