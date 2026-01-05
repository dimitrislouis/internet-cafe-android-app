package gr.softeng.team14.view.admin.stats;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import gr.softeng.team14.R;

public class StatisticsActivity extends AppCompatActivity implements StatisticsView {

    private StatisticsViewModel viewModel;
    private StatisticsPresenter presenter;
    private TextView txtStats;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics); // Θα χρειαστείς το XML

        txtStats = findViewById(R.id.txtStats);

        viewModel = new ViewModelProvider(this).get(StatisticsViewModel.class);
        presenter = viewModel.getPresenter();
        presenter.setView(this);
    }

    @Override
    public void showStats(String stats) {
        txtStats.setText(stats);
    }
}