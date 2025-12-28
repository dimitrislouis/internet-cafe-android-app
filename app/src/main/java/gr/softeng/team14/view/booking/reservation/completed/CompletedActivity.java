package gr.softeng.team14.view.booking.reservation.completed;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import gr.softeng.team14.R;

public class CompletedActivity extends AppCompatActivity implements CompletedView {

    private CompletedViewModel viewModel;
    private CompletedPresenter presenter;

    private TextView tvMessage;
    private Button btnReturn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_completed);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. UI Init
        tvMessage = findViewById(R.id.tvCompletedMessage);
        btnReturn = findViewById(R.id.btnReturnHome);

        // 2. MVP Init
        viewModel = new ViewModelProvider(this).get(CompletedViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        // 3. Λήψη μηνύματος από το προηγούμενο Activity
        // Στο προηγούμενο activity θα καλέσεις: intent.putExtra("MESSAGE", "...");
        String message = getIntent().getStringExtra("MESSAGE");
        presenter.loadConfirmation(message);

        // 4. Listeners
        btnReturn.setOnClickListener(v -> presenter.onReturnPressed());
    }

    @Override
    public void showTransactionInfo(String info) {
        tvMessage.setText(info);
    }

    @Override
    public void navigateHome() {
        // Επιστροφή και κλείσιμο του Activity
        finish();
    }
}