package gr.softeng.team14.view.register;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import gr.softeng.team14.R;

public class RegisterActivity extends AppCompatActivity implements RegisterView {

    private RegisterViewModel viewModel;
    private RegisterPresenter presenter;

    // Δήλωση όλων των UI elements
    private EditText edtName, edtSurname, edtPhone, edtEmail;
    private EditText edtStreet, edtCity, edtZip;
    private EditText edtUsername, edtPassword, edtConfirmPassword;
    private Button btnSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. MVP Init
        viewModel = new ViewModelProvider(this).get(RegisterViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        // 2. Σύνδεση με το XML (Binding)
        edtName = findViewById(R.id.edtRegisterName);
        edtSurname = findViewById(R.id.edtRegisterSurname);
        edtPhone = findViewById(R.id.edtRegisterPhoneNum);
        edtEmail = findViewById(R.id.edtRegisterEmailAddress);

        edtStreet = findViewById(R.id.edtRegisterAddressStreet);
        edtCity = findViewById(R.id.edtRegisterAddressCity);
        edtZip = findViewById(R.id.edtRegisterAddressPostalCode);

        edtUsername = findViewById(R.id.edtRegisterUsername);
        edtPassword = findViewById(R.id.edtRegisterPassword);
        edtConfirmPassword = findViewById(R.id.edtRegisterConfirmPassword);

        btnSignup = findViewById(R.id.btnRegisterSignup);

        // 3. Listener κουμπιού
        btnSignup.setOnClickListener(v -> {
            presenter.signUp(
                    edtName.getText().toString().trim(),
                    edtSurname.getText().toString().trim(),
                    edtPhone.getText().toString().trim(),
                    edtEmail.getText().toString().trim(),
                    edtStreet.getText().toString().trim(),
                    edtCity.getText().toString().trim(),
                    edtZip.getText().toString().trim(),
                    edtUsername.getText().toString().trim(),
                    edtPassword.getText().toString().trim(),
                    edtConfirmPassword.getText().toString().trim()
            );
        });
    }

    // --- View Implementation ---

    @Override
    public void showSuccessMessage(String message) {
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