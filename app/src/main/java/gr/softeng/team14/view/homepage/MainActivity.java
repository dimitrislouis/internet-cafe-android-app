package gr.softeng.team14.view.homepage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import gr.softeng.team14.R;
import gr.softeng.team14.view.booking.storelist.StoreListActivity;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.memory.MemoryRepository;
import gr.softeng.team14.view.event.EventActivity;
import gr.softeng.team14.view.wallet.WalletActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ανάκτηση του συνδεδεμένου πελάτη από τη μνήμη
        Customer customer = MemoryRepository.getInstance().getCurrentCustomer();

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        TextView txtBalance = findViewById(R.id.txtBalance);

        // Σύνδεση με τα IDs από το activity_main.xml
        Button btnBook = findViewById(R.id.btnBookPC);
        Button btnWallet = findViewById(R.id.btnGoToWallet);
        Button btnEvents = findViewById(R.id.btnViewEvents);

        // Ενημέρωση των στοιχείων του χρήστη στην οθόνη
        if (customer != null) {
            txtWelcome.setText("Γεια σου, " + customer.getFull_name());
            txtBalance.setText(String.format("%.2f €", customer.getDigitalWallet().getBalance()));
        }

        // --- Πλοήγηση στις Activities ---

        // ΔΙΟΡΘΩΣΗ: Στέλνουμε τον χρήστη στη λίστα καταστημάτων πρώτα
        btnBook.setOnClickListener(v -> {
            startActivity(new Intent(this, StoreListActivity.class));
        });

        // Μετάβαση στο πορτοφόλι
        btnWallet.setOnClickListener(v -> {
            startActivity(new Intent(this, WalletActivity.class));
        });

        // Μετάβαση στις εκδηλώσεις
        btnEvents.setOnClickListener(v -> {
            startActivity(new Intent(this, EventActivity.class));
        });
    }

    // Προαιρετικό: Ανανέωση του υπολοίπου όταν επιστρέφει ο χρήστης από το πορτοφόλι
    @Override
    protected void onResume() {
        super.onResume();
        Customer customer = MemoryRepository.getInstance().getCurrentCustomer();
        TextView txtBalance = findViewById(R.id.txtBalance);
        if (customer != null) {
            txtBalance.setText(String.format("%.2f €", customer.getDigitalWallet().getBalance()));
        }
    }
}