package gr.softeng.team14.view.booking.storelist;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class StoreListActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_store_list); // Θα χρειαστείς αυτό το XML

        RecyclerView rv = findViewById(R.id.recyclerViewStores);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // Εμφάνιση όλων των καταστημάτων από τη μνήμη
        StoreAdapter adapter = new StoreAdapter(MemoryRepository.getInstance().getStores());
        rv.setAdapter(adapter);
    }
}