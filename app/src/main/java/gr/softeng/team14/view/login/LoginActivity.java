package gr.softeng.team14.view.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import gr.softeng.team14.R;
import gr.softeng.team14.view.admin.AdminActivity;
import gr.softeng.team14.view.homepage.MainActivity;

public class LoginActivity extends AppCompatActivity implements LoginView {

    private LoginViewModel viewModel;
    private LoginPresenter presenter;
    private EditText etUser, etPass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        viewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        etUser = findViewById(R.id.etUsername);
        etPass = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> presenter.login(etUser.getText().toString(), etPass.getText().toString()));
    }

    @Override
    public void navigateToCustomerHome() {
        // Μετάβαση στον κατάλογο (MainActivity) για τους πελάτες
        Intent intent = new Intent(this, MainActivity.class);
        // Καθαρίζουμε το stack για να μην γυρίσει πίσω στο login με back
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void navigateToAdminHome() {
        // Μετάβαση στο Admin Panel
        Intent intent = new Intent(this, AdminActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void showLoginError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}