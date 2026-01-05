package gr.softeng.team14.view.booking.reservation;

import android.content.Intent;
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
import gr.softeng.team14.view.booking.reservation.completed.CompletedActivity;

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

        tvPCInfo = findViewById(R.id.tvPCInfo);
        etDuration = findViewById(R.id.etDuration);
        btnConfirm = findViewById(R.id.btnConfirmReservation);

        viewModel = new ViewModelProvider(this).get(ReservationViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        int pcId = getIntent().getIntExtra("PC_ID", -1);
        presenter.loadPC(pcId);

        btnConfirm.setOnClickListener(v -> {
            presenter.confirmReservation(etDuration.getText().toString());
        });
    }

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
        finish();
    }

    // Η υλοποίηση που έλειπε
    @Override
    public void navigateToCompleted(String message) {
        Intent intent = new Intent(this, CompletedActivity.class);
        intent.putExtra("MESSAGE", message);
        startActivity(intent);
        finish();
    }
}