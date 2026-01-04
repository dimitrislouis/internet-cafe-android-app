package gr.softeng.team14.view.history;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import gr.softeng.team14.R;
import gr.softeng.team14.domain.Reservation;

public class ReservationHistoryAdapter extends RecyclerView.Adapter<ReservationHistoryAdapter.Holder> {

    private List<Reservation> list;

    public ReservationHistoryAdapter(List<Reservation> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reservation, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Reservation res = list.get(position);


        holder.txtDate.setText(res.getDate().toString().replace("T", " ").substring(0, 16));

        holder.txtPC.setText("PC #" + res.getPc().getID() + " (" + res.getDuration() + " ώρες)");

        holder.txtCost.setText("Κόστος: " + String.format("%.2f", res.getTotalPrice()) + "€");
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView txtDate, txtPC, txtCost;
        public Holder(@NonNull View itemView) {
            super(itemView);
            txtDate = itemView.findViewById(R.id.txtResDate);
            txtPC = itemView.findViewById(R.id.txtResPC);
            txtCost = itemView.findViewById(R.id.txtResCost);
        }
    }
}