package gr.softeng.team14.view.booking.storelist.pclist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import gr.softeng.team14.R;
import gr.softeng.team14.domain.PC;

public class PCAdapter extends RecyclerView.Adapter<PCAdapter.PCViewHolder> {

    // Interface για να στέλνουμε το κλικ πίσω στο Activity
    public interface OnPCBookingListener {
        void onBookClick(PC pc);
    }

    private List<PC> pcList;
    private OnPCBookingListener listener;

    // Constructor που δέχεται τη λίστα ΚΑΙ τον listener
    public PCAdapter(List<PC> pcList, OnPCBookingListener listener) {
        this.pcList = pcList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PCViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pc, parent, false);
        return new PCViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PCViewHolder holder, int position) {
        PC pc = pcList.get(position);
        holder.pcName.setText("Υπολογιστής #" + pc.getID());

        if (pc.isAvailable()) {
            holder.pcStatus.setText("Διαθέσιμο");
            holder.btnBook.setText("Κράτηση");
            holder.btnBook.setEnabled(true);

            // Όταν πατηθεί, καλούμε τον listener
            holder.btnBook.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onBookClick(pc);
                }
            });
        } else {
            holder.pcStatus.setText("Μη διαθέσιμο");
            holder.btnBook.setText("Sold Out");
            holder.btnBook.setEnabled(false);
            holder.btnBook.setOnClickListener(null);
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