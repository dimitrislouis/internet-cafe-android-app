package gr.softeng.team14.view.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import gr.softeng.team14.view.homepage.MainActivity;
import gr.softeng.team14.R;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUser = findViewById(R.id.etUsername);
        EditText etPass = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            Customer c = MemoryRepository.getInstance().getCurrentCustomer();
            if (c.getUsername().equals(etUser.getText().toString()) &&
                    c.getPassword().equals(etPass.getText().toString())) {
                startActivity(new Intent(this, MainActivity.class));
            } else {
                Toast.makeText(this, "Λάθος στοιχεία", Toast.LENGTH_SHORT).show();
            }
        });
    }
}