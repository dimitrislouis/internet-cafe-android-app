package gr.softeng.team14.view.event;

import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.Event;

public class EventActivity extends AppCompatActivity implements EventView {

    private EventViewModel viewModel;
    private EventPresenter presenter;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event);

        recyclerView = findViewById(R.id.recyclerViewEvents);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // MVP Init
        viewModel = new ViewModelProvider(this).get(EventViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);
    }

    @Override
    public void displayEvents(List<Event> events) {
        // Δημιουργούμε τον Adapter περνώντας του τη λίστα ΚΑΙ τι να κάνει στο κλικ (καλεί τον Presenter)
        EventAdapter adapter = new EventAdapter(events, event -> presenter.onEventSelected(event));
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void showEventDetails(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}