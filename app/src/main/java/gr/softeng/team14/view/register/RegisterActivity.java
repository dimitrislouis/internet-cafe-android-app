package gr.softeng.team14.view.register;

import android.os.Bundle;
import android.view.View;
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        viewModel = new ViewModelProvider(this).get(RegisterViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnSignup = findViewById(R.id.btnRegisterSignup);
        btnSignup.setOnClickListener(v -> SignUp());


    }

    private void SignUp(){

        EditText edtRegisterName = findViewById(R.id.edtRegisterName);
        String nameKeyword = edtRegisterName.getText().toString();


        presenter.SignUp();

        Toast.makeText(this, nameKeyword , Toast.LENGTH_LONG).show();
    }
}