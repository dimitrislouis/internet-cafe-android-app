package gr.softeng.team14.view.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import gr.softeng.team14.R;
import gr.softeng.team14.view.homepage.MainActivity;

public class LoginActivity extends AppCompatActivity implements LoginView {

    private LoginViewModel viewModel;
    private LoginPresenter presenter;
    private EditText etUser;
    private EditText etPass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Αρχικοποίηση MVP + ViewModel όπως στο πρότυπο
        viewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        etUser = findViewById(R.id.etUsername);
        etPass = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        // Όταν πατηθεί το κουμπί, καλούμε τον Presenter
        btnLogin.setOnClickListener(v -> {
            presenter.login(
                    etUser.getText().toString(),
                    etPass.getText().toString()
            );
        });
    }

    // Υλοποίηση των μεθόδων του Interface (LoginView)

    @Override
    public void showLoginSuccess() {
        startActivity(new Intent(this, MainActivity.class));
        // Προαιρετικά finish() αν δεν θες ο χρήστης να γυρίσει πίσω στο login
        // finish();
    }

    @Override
    public void showLoginError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}