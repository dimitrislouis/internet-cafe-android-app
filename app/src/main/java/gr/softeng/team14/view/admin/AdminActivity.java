package gr.softeng.team14.view.admin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import gr.softeng.team14.R;
import gr.softeng.team14.view.admin.event.AddEventActivity;
import gr.softeng.team14.view.admin.stats.StatisticsActivity;
import gr.softeng.team14.view.login.LoginActivity;

public class AdminActivity extends AppCompatActivity implements AdminView {

    private AdminViewModel viewModel;
    private AdminPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin); // Θα χρειαστείς το XML

        viewModel = new ViewModelProvider(this).get(AdminViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        Button btnAddEvent = findViewById(R.id.btnAddEvent);
        Button btnStats = findViewById(R.id.btnStats);
        Button btnLogout = findViewById(R.id.btnLogout);

        btnAddEvent.setOnClickListener(v -> presenter.onAddEventPressed());
        btnStats.setOnClickListener(v -> presenter.onStatsPressed());
        btnLogout.setOnClickListener(v -> presenter.onLogoutPressed());
    }

    @Override
    public void navigateToAddEvent() {
        startActivity(new Intent(this, AddEventActivity.class));
    }

    @Override
    public void navigateToStats() {
        startActivity(new Intent(this, StatisticsActivity.class));
    }

    @Override
    public void navigateToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}