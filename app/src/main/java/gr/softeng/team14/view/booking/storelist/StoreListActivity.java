package gr.softeng.team14.view.booking.storelist;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.view.booking.BookingActivity;

public class StoreListActivity extends AppCompatActivity implements StoreListView {

    private StoreListViewModel viewModel;
    private StoreListPresenter presenter;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_store_list);

        recyclerView = findViewById(R.id.recyclerViewStores);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // MVP Initialization
        viewModel = new ViewModelProvider(this).get(StoreListViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);
    }

    @Override
    public void showStoreList(List<Store> stores) {
        // Δημιουργία Adapter με listener που καλεί τον Presenter
        StoreAdapter adapter = new StoreAdapter(stores, position -> {
            presenter.onStoreSelected(position);
        });
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void navigateToBooking(int storeIndex) {
        Intent intent = new Intent(this, BookingActivity.class);
        intent.putExtra("STORE_INDEX", storeIndex);
        startActivity(intent);
    }
}