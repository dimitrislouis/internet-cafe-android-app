package gr.softeng.team14.view.admin.stats;

import androidx.lifecycle.ViewModel;

public class StatisticsViewModel extends ViewModel {
    private StatisticsPresenter presenter;

    public StatisticsViewModel() {
        this.presenter = new StatisticsPresenter();
    }

    public StatisticsPresenter getPresenter() {
        return presenter;
    }
}