package gr.softeng.team14.view.start;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import gr.softeng.team14.R;
import gr.softeng.team14.view.login.LoginActivity;
import gr.softeng.team14.view.register.RegisterActivity;

public class StartActivity extends AppCompatActivity implements StartView {

    private StartViewModel viewModel;
    private StartPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        // 1. MVP Initialization
        viewModel = new ViewModelProvider(this).get(StartViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this); // Εδώ καλείται και η αρχικοποίηση δεδομένων

        // 2. UI Setup
        Button btnLogin = findViewById(R.id.btnStartLogin);
        Button btnRegister = findViewById(R.id.btnStartRegister);

        // 3. Listeners
        btnLogin.setOnClickListener(v -> presenter.onLoginPressed());
        btnRegister.setOnClickListener(v -> presenter.onRegisterPressed());
    }

    @Override
    public void navigateToLogin() {
        startActivity(new Intent(this, LoginActivity.class));
    }

    @Override
    public void navigateToRegister() {
        startActivity(new Intent(this, RegisterActivity.class));
    }
}