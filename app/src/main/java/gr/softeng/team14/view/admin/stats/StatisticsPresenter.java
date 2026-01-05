package gr.softeng.team14.view.admin.stats;

import java.util.List;
import gr.softeng.team14.dao.StoreDAO;
import gr.softeng.team14.domain.Store;
import gr.softeng.team14.memorydao.MemoryStoreDAO;

public class StatisticsPresenter {
    private StatisticsView view;
    private StoreDAO storeDAO;

    public StatisticsPresenter() {
        this.storeDAO = new MemoryStoreDAO();
    }

    public void setView(StatisticsView view) {
        this.view = view;
        calculateStats();
    }

    private void calculateStats() {
        List<Store> stores = storeDAO.findAll();
        StringBuilder report = new StringBuilder();

        for (Store store : stores) {
            int totalPCs = store.getPCList().size();
            int availablePCs = store.getAvailable_pcs();
            int bookedPCs = totalPCs - availablePCs;

            double occupancy = 0;
            if (totalPCs > 0) {
                occupancy = ((double) bookedPCs / totalPCs) * 100;
            }

            report.append("Κατάστημα: ").append(store.getAddress().getStreet())
                    .append(" ").append(store.getAddress().getNumber()).append("\n");
            report.append("Σύνολο PC: ").append(totalPCs).append("\n");
            report.append("Κρατημένα: ").append(bookedPCs).append("\n");
            report.append(String.format("Πληρότητα: %.1f%%\n", occupancy));
            report.append("----------------------------\n");
        }

        view.showStats(report.toString());
    }
}