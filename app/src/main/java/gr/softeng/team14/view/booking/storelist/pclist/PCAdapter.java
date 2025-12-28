package gr.softeng.team14.view.booking.storelist.pclist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.time.LocalDateTime;
import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.Customer;
import gr.softeng.team14.domain.PC;
import gr.softeng.team14.domain.Reservation;
import gr.softeng.team14.domain.memory.MemoryRepository;

/**
 * Adapter για την εμφάνιση των υπολογιστών σε λίστα (RecyclerView).
 */
public class PCAdapter extends RecyclerView.Adapter<PCAdapter.PCViewHolder> {

    private List<PC> pcList; // Η λίστα των PC από την κλάση Store

    public PCAdapter(List<PC> pcList) {
        this.pcList = pcList;
    }

    @NonNull
    @Override
    public PCViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Σύνδεση με το item_pc.xml που έφτιαξες
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pc, parent, false);
        return new PCViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PCViewHolder holder, int position) {
        PC pc = pcList.get(position);
        holder.pcName.setText("Υπολογιστής #" + pc.getID());

        // Έλεγχος διαθεσιμότητας και εμφάνιση "Sold Out"
        if (pc.isAvailable()) {
            holder.pcStatus.setText("Διαθέσιμο");
            holder.btnBook.setText("Κράτηση"); // Επαναφορά κειμένου
            holder.btnBook.setEnabled(true);
        } else {
            holder.pcStatus.setText("Μη διαθέσιμο");
            holder.btnBook.setText("Sold Out"); // Η αλλαγή που ζήτησες
            holder.btnBook.setEnabled(false);
        }

        holder.btnBook.setOnClickListener(v -> {
            makeReservation(pc, v);
        });
    }

    private void makeReservation(PC pc, View v) {
        Customer customer = MemoryRepository.getInstance().getCurrentCustomer();
        // Δημιουργία νέας κράτησης για 2 ώρες
        Reservation res = new Reservation(LocalDateTime.now(), 2, pc);

        // Υπολογισμός τιμής βάσει της μεθόδου getTotalPrice: $1.25 \times duration$
        double cost = res.getTotalPrice();

        try {
            // Προσπάθεια αφαίρεσης χρημάτων από το πορτοφόλι
            customer.getDigitalWallet().withdraw(cost);
            pc.setAvailable(false);

            Toast.makeText(v.getContext(), "Επιτυχής κράτηση! Κόστος: " + cost + "€", Toast.LENGTH_SHORT).show();
            notifyDataSetChanged(); // Ανανέωση της λίστας στην οθόνη
        } catch (IllegalStateException e) {
            // Αν το υπόλοιπο δεν επαρκεί
            Toast.makeText(v.getContext(), "Σφάλμα: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public int getItemCount() {
        return pcList.size();
    }

    public static class PCViewHolder extends RecyclerView.ViewHolder {
        TextView pcName, pcStatus;
        Button btnBook;

        public PCViewHolder(@NonNull View itemView) {
            super(itemView);
            pcName = itemView.findViewById(R.id.pcName);
            pcStatus = itemView.findViewById(R.id.pcStatus);
            btnBook = itemView.findViewById(R.id.btnActionBook);
        }
    }
}