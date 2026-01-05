package gr.softeng.team14.view.history;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import gr.softeng.team14.R;
import gr.softeng.team14.domain.Reservation;

public class ReservationHistoryActivity extends AppCompatActivity implements ReservationHistoryView {

    private ReservationHistoryViewModel viewModel;
    private ReservationHistoryPresenter presenter;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservation_history);

        recyclerView = findViewById(R.id.recyclerHistory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        viewModel = new ViewModelProvider(this).get(ReservationHistoryViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);
    }

    @Override
    public void showHistory(List<Reservation> history) {
        ReservationHistoryAdapter adapter = new ReservationHistoryAdapter(history);
        recyclerView.setAdapter(adapter);
    }
}