package gr.softeng.team14.view.booking;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.PC;
import gr.softeng.team14.view.booking.storelist.pclist.PCAdapter;

public class BookingActivity extends AppCompatActivity implements BookingView {

    private BookingViewModel viewModel;
    private BookingPresenter presenter;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        recyclerView = findViewById(R.id.recyclerViewPCs);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // MVP Init
        viewModel = new ViewModelProvider(this).get(BookingViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        // Λήψη δεδομένων από το Intent και κλήση του Presenter
        int storeIndex = getIntent().getIntExtra("STORE_INDEX", 0);
        presenter.loadPCs(storeIndex);
    }

    @Override
    public void showPCList(List<PC> pcList) {
        PCAdapter adapter = new PCAdapter(pcList);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        // Προαιρετικά κλείνουμε το activity αν υπάρχει λάθος
        // finish();
    }
}