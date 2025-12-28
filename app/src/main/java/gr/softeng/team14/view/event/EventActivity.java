package gr.softeng.team14.view.event;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class EventActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event);

        RecyclerView rv = findViewById(R.id.recyclerViewEvents);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // Λήψη του πρώτου καταστήματος
        Store store = MemoryRepository.getInstance().getStores().get(0);

        EventAdapter adapter = new EventAdapter(store.getEventList());
        rv.setAdapter(adapter);
    }
}