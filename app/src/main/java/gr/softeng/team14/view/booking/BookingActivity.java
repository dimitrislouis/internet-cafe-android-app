package gr.softeng.team14.view.booking;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.PC;
import gr.softeng.team14.view.booking.reservation.ReservationActivity;
import gr.softeng.team14.view.booking.storelist.pclist.PCAdapter;

public class BookingActivity extends AppCompatActivity implements BookingView {

    private BookingViewModel viewModel;
    private BookingPresenter presenter;
    private RecyclerView recyclerView;
    private PCAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        recyclerView = findViewById(R.id.recyclerViewPCs);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        viewModel = new ViewModelProvider(this).get(BookingViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);

        int storeIndex = getIntent().getIntExtra("STORE_INDEX", 0);
        presenter.loadPCs(storeIndex);
    }

    @Override
    public void showPCList(List<PC> pcList) {
        // ΔΙΟΡΘΩΣΗ: Καλούμε την onPCSelected αντί για bookPC
        adapter = new PCAdapter(pcList, pc -> {
            presenter.onPCSelected(pc);
        });
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void navigateToReservation(int pcId) {
        Intent intent = new Intent(this, ReservationActivity.class);
        intent.putExtra("PC_ID", pcId);
        startActivity(intent);
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    @Override
    public void showSuccessMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}