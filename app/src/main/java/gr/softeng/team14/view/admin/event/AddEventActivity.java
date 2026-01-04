package gr.softeng.team14.view.admin.event;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import gr.softeng.team14.R;

public class AddEventActivity extends AppCompatActivity implements AddEventView {

    private AddEventViewModel viewModel;
    private AddEventPresenter presenter;

    private EditText etTitle, etDesc, etReq, etHour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event); // Θα χρειαστείς το XML

        viewModel = new ViewModelProvider(this).get(AddEventViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        etTitle = findViewById(R.id.etEventTitle);
        etDesc = findViewById(R.id.etEventDesc);
        etReq = findViewById(R.id.etEventReq);
        etHour = findViewById(R.id.etEventHour);
        Button btnSave = findViewById(R.id.btnSaveEvent);

        btnSave.setOnClickListener(v -> presenter.addEvent(
                etTitle.getText().toString(),
                etDesc.getText().toString(),
                etReq.getText().toString(),
                etHour.getText().toString()
        ));
    }

    @Override
    public void showSuccess(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    @Override
    public void finishActivity() {
        finish();
    }
}