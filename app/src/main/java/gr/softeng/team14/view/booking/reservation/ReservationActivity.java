package gr.softeng.team14.view.booking.reservation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import gr.softeng.team14.R;

public class ReservationActivity extends AppCompatActivity implements ReservationView {

    private ReservationViewModel viewModel;
    private ReservationPresenter presenter;

    // UI Elements
    private TextView tvPCInfo;
    private EditText etDuration;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reservation);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. UI Initialization (Σύνδεση με το XML)
        tvPCInfo = findViewById(R.id.tvPCInfo);
        etDuration = findViewById(R.id.etDuration);
        btnConfirm = findViewById(R.id.btnConfirmReservation);

        // 2. MVP & ViewModel Init
        viewModel = new ViewModelProvider(this).get(ReservationViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        // 3. Λήψη δεδομένων και φόρτωση
        // Το "PC_ID" πρέπει να είναι το ίδιο key που έβαλες στο intent στον Adapter
        int pcId = getIntent().getIntExtra("PC_ID", -1);
        presenter.loadPC(pcId);

        // 4. Listeners
        btnConfirm.setOnClickListener(v -> {
            presenter.confirmReservation(etDuration.getText().toString());
        });
    }

    // --- View Implementation ---

    @Override
    public void showPCInfo(String pcName) {
        tvPCInfo.setText("Κράτηση για: " + pcName);
    }

    @Override
    public void showSuccessMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void finishActivity() {
        finish(); // Κλείνει το Activity
    }
}