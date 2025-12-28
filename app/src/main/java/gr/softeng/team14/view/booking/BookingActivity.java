package gr.softeng.team14.view.booking;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import gr.softeng.team14.view.booking.storelist.pclist.PCAdapter;
import gr.softeng.team14.R;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.domain.memory.MemoryRepository;

public class BookingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking); //

        RecyclerView recyclerView = findViewById(R.id.recyclerViewPCs);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Λήψη του index από το Intent. Αν δεν υπάρχει, παίρνει το 0.
        int storeIndex = getIntent().getIntExtra("STORE_INDEX", 0);
        Store store = MemoryRepository.getInstance().getStores().get(storeIndex); //

        PCAdapter adapter = new PCAdapter(store.getPCList()); //
        recyclerView.setAdapter(adapter);
    }
}